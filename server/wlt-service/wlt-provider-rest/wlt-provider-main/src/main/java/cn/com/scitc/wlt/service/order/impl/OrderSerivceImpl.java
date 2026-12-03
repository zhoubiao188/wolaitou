/**
 * @program server
 * @description: 支付宝业务实现层
 * @author: zhoubiao
 * @create: 2019/10/15 09:21
 */

package cn.com.scitc.wlt.service.order.impl;

import cn.com.scitc.wlt.service.order.OrderService;
import cn.com.scitc.wlt.service.qiniu.QiNiuService;
import cn.com.scitc.wlt.utils.BigDecimalUtil;
import cn.com.scitc.wlt.utils.DateTimeUtil;
import cn.com.scitc.wlt.mapper.WltOrderItemMapper;
import cn.com.scitc.wlt.mapper.WltOrderMapper;
import cn.com.scitc.wlt.mapper.WltPayInfoMapper;
import cn.com.scitc.wlt.mapper.WltProductMapper;
import cn.com.scitc.wlt.model.WltOrder;
import cn.com.scitc.wlt.model.WltOrderItem;
import cn.com.scitc.wlt.model.WltPayInfo;
import cn.com.scitc.wlt.model.WltProduct;
import cn.com.scitc.wlt.vo.*;
import cn.com.scitc.wlt.vo.*;
import com.alipay.api.AlipayResponse;
import com.alipay.api.response.AlipayTradePrecreateResponse;
import com.alipay.demo.trade.config.Configs;
import com.alipay.demo.trade.model.ExtendParams;
import com.alipay.demo.trade.model.GoodsDetail;
import com.alipay.demo.trade.model.builder.AlipayTradePrecreateRequestBuilder;
import com.alipay.demo.trade.model.result.AlipayF2FPrecreateResult;
import com.alipay.demo.trade.service.AlipayTradeService;
import com.alipay.demo.trade.service.impl.AlipayTradeServiceImpl;
import com.alipay.demo.trade.utils.ZxingUtils;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.qiniu.http.Response;
import com.qiniu.storage.model.DefaultPutRet;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

@Service
@SuppressWarnings("all")
public class OrderSerivceImpl implements OrderService {
    private static Logger log = LoggerFactory.getLogger(OrderSerivceImpl.class);
    public final WltOrderMapper orderMapper;
    public final WltOrderItemMapper itemMapper;
    public final QiNiuService qiNiuService;
    public final WltPayInfoMapper payInfoMapper;
    public final WltProductMapper productMapper;

    public OrderSerivceImpl(WltOrderMapper orderMapper, WltOrderItemMapper itemMapper, QiNiuService qiNiuService, WltPayInfoMapper payInfoMapper, WltProductMapper productMapper) {
        this.orderMapper = orderMapper;
        this.itemMapper = itemMapper;
        this.qiNiuService = qiNiuService;
        this.payInfoMapper = payInfoMapper;
        this.productMapper = productMapper;
    }

    @Override
    public ApiResponse pay(Long orderNo, Integer userId) {
        Map<String,String> resultMap = Maps.newHashMap();
        WltOrder order = orderMapper.selectByUserIdAndOrderNo(userId, orderNo);
        if (order == null) {
            return ApiResponse.ofMessage( HttpStatus.NOT_FOUND.value(), "用户没有该订单");
        }
        resultMap.put("orderNo", String.valueOf(order.getOrderNo()));
        //组装生成支付宝订单参数
        // (必填) 商户网站订单系统中唯一订单号，64个字符以内，只能包含字母、数字、下划线，
        // 需保证商户系统端不能重复，建议通过数据库sequence生成，
        String outTradeNo = String.valueOf( order.getOrderNo() );

        // (必填) 订单标题，粗略描述用户的支付目的。如“xxx品牌xxx门店消费”
        String subject = new StringBuilder().append("我来投理财扫码支付,订单号:").append(orderNo).toString();

        // (必填) 订单总金额，单位为元，不能超过1亿元
        // 如果同时传入了【打折金额】,【不可打折金额】,【订单总金额】三者,则必须满足如下条件:【订单总金额】=【打折金额】+【不可打折金额】
        String totalAmount = order.getPayment().toString();

        // (必填) 付款条码，用户支付宝钱包手机app点击“付款”产生的付款条码
        String authCode = "用户自己的支付宝付款码"; // 条码示例，286648048691290423
        // (可选，根据需要决定是否使用) 订单可打折金额，可以配合商家平台配置折扣活动，如果订单部分商品参与打折，可以将部分商品总价填写至此字段，默认全部商品可打折
        // 如果该值未传入,但传入了【订单总金额】,【不可打折金额】 则该值默认为【订单总金额】- 【不可打折金额】
        //        String discountableAmount = "1.00"; //

        // (可选) 订单不可打折金额，可以配合商家平台配置折扣活动，如果酒水不参与打折，则将对应金额填写至此字段
        // 如果该值未传入,但传入了【订单总金额】,【打折金额】,则该值默认为【订单总金额】-【打折金额】
        String undiscountableAmount = "0.0";

        // 卖家支付宝账号ID，用于支持一个签约账号下支持打款到不同的收款账号，(打款到sellerId对应的支付宝账号)
        // 如果该字段为空，则默认为与支付宝签约的商户的PID，也就是appid对应的PID
        String sellerId = "";

        // 订单描述，可以对交易或商品进行一个详细地描述，比如填写"购买商品3件共20.00元"
        String body = new StringBuilder().append("订单").append(outTradeNo).append("购买理财产品共").
                append(totalAmount).append("元").toString();

        // 商户操作员编号，添加此参数可以为商户操作员做销售统计
        String operatorId = "test_operator_id";

        // (必填) 商户门店编号，通过门店号和商家后台可以配置精准到门店的折扣信息，详询支付宝技术支持
        String storeId = "test_store_id";

        // 业务扩展参数，目前可添加由支付宝分配的系统商编号(通过setSysServiceProviderId方法)，详情请咨询支付宝技术支持
        String providerId = "2088100200300400500";
        ExtendParams extendParams = new ExtendParams();
        extendParams.setSysServiceProviderId(providerId);

        // 支付超时，线下扫码交易定义为5分钟
        String timeoutExpress = "5m";

        // 商品明细列表，需填写购买商品详细信息，
        List<GoodsDetail> goodsDetailList = new ArrayList<GoodsDetail>();

        List<WltOrderItem> orderItemList = itemMapper.getByOrderNoUserId(orderNo, userId);
        for (WltOrderItem orderItem : orderItemList) {
            GoodsDetail goods = GoodsDetail.newInstance(orderItem.getProductId().toString(), orderItem.getProductName(),
                    BigDecimalUtil.mul(orderItem.getCurrentUnitPrice().doubleValue(),
                            new Double(100).doubleValue()).longValue(), ApiResponse.QuanTiTyEnum.QUANTITY.getValue());

            goodsDetailList.add(goods);
        }


        // 创建扫码支付请求builder，设置请求参数
        AlipayTradePrecreateRequestBuilder builder = new AlipayTradePrecreateRequestBuilder()
                .setSubject(subject).setTotalAmount(totalAmount).setOutTradeNo(outTradeNo)
                .setUndiscountableAmount(undiscountableAmount).setSellerId(sellerId).setBody(body)
                .setOperatorId(operatorId).setStoreId(storeId).setExtendParams(extendParams)
                .setTimeoutExpress(timeoutExpress)
                .setNotifyUrl("http://zhoubiao.natapp1.cc/wlt-provider-main/order/alipay_callback")//支付宝服务器主动通知商户服务器里指定的页面http路径,根据需要设置
                .setGoodsDetailList(goodsDetailList);



        /** 一定要在创建AlipayTradeService之前调用Configs.init()设置默认参数
         *  Configs会读取classpath下的zfbinfo.properties文件配置信息，如果找不到该文件则确认该文件是否在classpath目录
         */
        Configs.init("3.yml");

        /** 使用Configs提供的默认参数
         *  AlipayTradeService可以使用单例或者为静态成员对象，不需要反复new
         */
        AlipayTradeService tradeService = new AlipayTradeServiceImpl.ClientBuilder().build();

        AlipayF2FPrecreateResult result = tradeService.tradePrecreate(builder);

        // 调用tradePay方法获取当面付应答
        switch (result.getTradeStatus()) {
            case SUCCESS:
                log.info("支付宝预下单成功: )");

                AlipayTradePrecreateResponse response = result.getResponse();
                dumpResponse(response);
                String path = "/Users/biao/alipay/";
                File folder = new File(path);
                if(!folder.exists()){
                    folder.setWritable(true);
                    folder.mkdirs();
                }

                // 需要修改为运行机器上的路径
                //细节细节细节
                String qrPath = String.format(path+"/qr-%s.png",response.getOutTradeNo());
                String qrFileName = String.format("qr-%s.png",response.getOutTradeNo());
                ZxingUtils.getQRCodeImge(response.getQrCode(), 256, qrPath);
                File targetFile = new File(path,qrFileName);
                try {
                    Response qiniuResult = qiNiuService.uploadFile(targetFile);
                    DefaultPutRet putRet = new Gson().fromJson(qiniuResult.bodyString(), DefaultPutRet.class);
                    String alipayImg = "ityoudream.com/" + putRet.key;
                    resultMap.put("alipayImg", alipayImg);
                } catch (IOException e) {
                    log.error("上传二维码异常",e);
                }
                return ApiResponse.ofSuccess(resultMap);
            case FAILED:
                log.error("支付宝预下单失败!!!");
                return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "支付宝预下单失败!!!");

            case UNKNOWN:
                log.error("系统异常，预下单状态未知!!!");
                return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "系统异常，预下单状态未知!!!");

            default:
                log.error("不支持的交易状态，交易返回异常!!!");
                return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "不支持的交易状态，交易返回异常!!!");
        }

    }
    // 简单打印应答
    private void dumpResponse(AlipayResponse response) {
        if (response != null) {
            log.info(String.format("code:%s, msg:%s", response.getCode(), response.getMsg()));
            if (StringUtils.isNotEmpty(response.getSubCode())) {
                log.info(String.format("subCode:%s, subMsg:%s", response.getSubCode(),
                        response.getSubMsg()));
            }
            log.info("body:" + response.getBody());
        }
    }
    public ApiResponse alicallback(Map<String,String> params){

        Long orderNo = Long.parseLong(params.get("out_trade_no"));
        String tradeNo = params.get("trade_no");
        String tradeStatus = params.get("trade_status");
        WltOrder order = orderMapper.selectByOrderNo(orderNo);
        if(order == null){
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "回调忽略");
        }
        if(order.getStatus() >= ApiResponse.OrderStatusEnum.PAID.getCode()){
            return ApiResponse.ofMessage(HttpStatus.OK.value(), "支付宝重复调用");
        }
        if(ApiResponse.AlipayCallBack.TRADE_STATUS_TRADE_SUCCESS.equals(tradeStatus)){
            order.setPaymentTime(DateTimeUtil.strToDate(params.get("gmt_payment")));
            order.setStatus(ApiResponse.OrderStatusEnum.PAID.getCode());
            orderMapper.updateByPrimaryKeySelective(order);
        }

        WltPayInfo payInfo = new WltPayInfo();
        payInfo.setUserId(order.getUserId());
        payInfo.setOrderNo(order.getOrderNo());
        payInfo.setPayPlatform(ApiResponse.PayPlatformEnum.ALIPAY.getCode());
        payInfo.setPlatformNumber(tradeNo);
        payInfo.setPlatformStatus(tradeStatus);

        payInfoMapper.insert(payInfo);

        return ApiResponse.ofMessage(HttpStatus.OK.value(), "ok");
    }


    public ApiResponse queryOrderPayStatus(Integer userId,Long orderNo){
        WltOrder order = orderMapper.selectByUserIdAndOrderNo(userId,orderNo);
        if(order == null){
            return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "用户没有该订单");
        }
        if(order.getStatus() >= ApiResponse.OrderStatusEnum.PAID.getCode()){
            return ApiResponse.ofMessage(HttpStatus.OK.value(), "ok");
        }
        return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "error");
    }


    public ApiResponse createOrder(Integer userId, Integer productId) {
        ApiResponse result = this.getOrderItem(userId, productId);

        if (!result.isSuccess()) {
            return result;
        }

        List<WltOrderItem> orderItemList =(List<WltOrderItem>) result.getData();

        BigDecimal payment = this.getOrderTotalPrice(orderItemList);

        //生成订单
        WltOrder order =  this.assembleOrder(userId, productId,payment);
        if (order == null) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "生成订单错误");
        }

        if (CollectionUtils.isEmpty(orderItemList)) {
            return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "null");
        }

        for (WltOrderItem orderItem : orderItemList) {
            orderItem.setOrderNo(order.getOrderNo());
        }

        itemMapper.batchInsert(orderItemList);

        OrderVo orderVo = this.assembleOrderVo(order, orderItemList);

        return ApiResponse.ofSuccess(orderVo);
    }

    public ApiResponse getOrderDetail(Integer userId, Long orderNo) {
        WltOrder order = orderMapper.selectByUserIdAndOrderNo(userId, orderNo);
        if (order != null) {
            List<WltOrderItem> orderItemList = itemMapper.getByOrderNoUserId(orderNo, userId);
            OrderVo orderVo = this.assembleOrderVo(order,orderItemList);
            return ApiResponse.ofSuccess(orderVo);
        }
        return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "没有该订单");
    }

    public ApiResponse getOrderList(Integer userId, PageVo pageVo) {
        DataTable<OrderVo> tables = new DataTable<OrderVo>();
        PageHelper.startPage(pageVo.getPageNum(), pageVo.getPageSize());
        List<WltOrder> orderList = orderMapper.selectByUserId(userId);
        List<OrderVo> orderVoList = this.assembleOrderVoList(orderList, userId);
        PageInfo pageResult = new PageInfo(orderVoList);
        tables.setRecordsTotal(((Page)orderList).getTotal());
        int size = pageResult.getSize();
        tables.setSize(size);
        tables.setRecordsFiltered(tables.getRecordsTotal());
        tables.setData(orderVoList);
        return ApiResponse.ofSuccess(tables);
    }

    private List<OrderVo> assembleOrderVoList(List<WltOrder> orderList, Integer userId) {
        List<OrderVo> orderVoList = Lists.newArrayList();
        for (WltOrder order : orderList) {
            List<WltOrderItem> orderItemList = Lists.newArrayList();
            if (userId == null) {
                orderItemList = itemMapper.getByOrderNo(order.getOrderNo());
            }else {
              orderItemList = itemMapper.getByOrderNoUserId(order.getOrderNo(), userId);
            }
            OrderVo orderVo = this.assembleOrderVo(order, orderItemList);
            orderVoList.add(orderVo);
        }
        return orderVoList;
    }
    public ApiResponse cancel(Integer userId, Long orderNo) {
        WltOrder order = orderMapper.selectByUserIdAndOrderNo(userId, orderNo);
        if (order == null) {
            return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "该用户此订单不存在");
        }

        if (order.getStatus() != ApiResponse.OrderStatusEnum.NO_PAY.getCode()) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "用户已付款,无法取消");
        }

        WltOrder updateOrder = new WltOrder();
        updateOrder.setId(order.getId());
        updateOrder.setStatus(ApiResponse.OrderStatusEnum.CANCELED.getCode());

        int rowCont = orderMapper.updateByPrimaryKeySelective(updateOrder);

        if (rowCont > 0) {
            return ApiResponse.ofMessage(HttpStatus.OK.value(), "取消订单成功");
        }

        return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "取消订单失败");
    }

    private OrderVo assembleOrderVo(WltOrder order, List<WltOrderItem> orderItemList) {

        OrderVo orderVo = new OrderVo();
        orderVo.setId(order.getId());
        orderVo.setOrderNo(order.getOrderNo());
        orderVo.setPayment(order.getPayment());
        orderVo.setPaymentType(order.getPaymentType());
        orderVo.setPaymentTypeDesc(ApiResponse.PaymentTypeEnum.codeOf(order.getPaymentType()).getValue());
        orderVo.setStatus(order.getStatus());
        orderVo.setStatusDesc(ApiResponse.OrderStatusEnum.codeOf(order.getStatus()).getValue());
        orderVo.setPaymentTime(DateTimeUtil.dateToStr(order.getPaymentTime()));
        orderVo.setEndTime(DateTimeUtil.dateToStr(order.getEndTime()));
        orderVo.setCloseTime(DateTimeUtil.dateToStr(order.getCloseTime()));
        orderVo.setEarnTime(DateTimeUtil.dateToStr(order.getEarnTime()));
        orderVo.setCreateTime(DateTimeUtil.dateToStr(order.getCreateTime()));

        List<OrderItemVo> orderItemVoList = Lists.newArrayList();


        for (WltOrderItem orderItem : orderItemList) {
            OrderItemVo orderItemVo = this.assembleOrderItemVo(orderItem);
            orderItemVoList.add(orderItemVo);
        }

        orderVo.setOrderItemVoList(orderItemVoList);

        return orderVo;

    }

    private OrderItemVo assembleOrderItemVo(WltOrderItem orderItem) {
        OrderItemVo orderItemVo = new OrderItemVo();
        orderItemVo.setOrderNo(orderItem.getOrderNo());
        orderItemVo.setProductId(orderItem.getProductId());
        orderItemVo.setProductName(orderItem.getProductName());
        orderItemVo.setProductImage(orderItem.getProductImage());
        orderItemVo.setCurrentUnitPrice(orderItem.getCurrentUnitPrice());
        orderItemVo.setTotalPrice(orderItem.getTotalPrice());
        orderItemVo.setCreateTime(DateTimeUtil.dateToStr(orderItem.getCreateTime()));
        return orderItemVo;
    }
    private WltOrder assembleOrder(Integer userId, Integer productId,BigDecimal payment) {
        WltOrder order = new WltOrder();
        long orderNo = this.generateOrderNo();
        order.setOrderNo(orderNo);
        order.setStatus(ApiResponse.OrderStatusEnum.NO_PAY.getCode());
        order.setPaymentType(ApiResponse.PaymentTypeEnum.ONLINE_PAY.getCode());
        order.setPayment(payment);
        order.setUserId(userId);
        order.setProductId(productId);
       int rowCount =  orderMapper.insert(order);
       if (rowCount > 0) {
           return order;
       }

       return null;
    }

    private ApiResponse getOrderItem(Integer userId, Integer productId) {
        List<WltOrderItem>orderItemList = Lists.newArrayList();

        WltOrderItem orderItem = new WltOrderItem();
        WltProduct wltProduct = productMapper.findByProductId(productId);

        if (ApiResponse.ProductStatusEnum.ON_SALE.getCode() != wltProduct.getStatus()) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "产品" + wltProduct.getProductName() + "不能购买");
        }
        orderItem.setUserId(userId);
        orderItem.setProductId(wltProduct.getProductId());
        orderItem.setProductName(wltProduct.getProductName());
        orderItem.setProductImage(wltProduct.getProductImage());
        orderItem.setCurrentUnitPrice(wltProduct.getPrice());
        orderItem.setTotalPrice(BigDecimalUtil.mul(wltProduct.getPrice().doubleValue(),ApiResponse.QuanTiTyEnum.QUANTITY.getValue()));
        orderItemList.add(orderItem);

        return ApiResponse.ofSuccess(orderItemList);
    }

    public ApiResponse mangeList(PageVo pageVo) {
        DataTable<OrderVo> result = new DataTable<OrderVo>();
        PageHelper.startPage(pageVo.getPageNum(), pageVo.getPageSize());
        List<WltOrder> orderList = orderMapper.selectAll();
        List<OrderVo> orderVoList = this.assembleOrderVoList(orderList, null);
        PageInfo pageResult = new PageInfo(orderVoList);
        result.setRecordsTotal(((Page)orderList).getTotal());
        int size = pageResult.getSize();
        result.setSize(size);
        result.setRecordsFiltered(result.getRecordsTotal());
        result.setData(pageResult.getList());
        log.info("list --->" + pageResult.getList());
        return ApiResponse.ofSuccess(result);
    }

    public ApiResponse mangerDetail(Long orderNo) {
        WltOrder order = orderMapper.selectByOrderNo(orderNo);
        if (order != null) {
            List<WltOrderItem> orderItemList = itemMapper.getByOrderNo(orderNo);
            OrderVo orderVo = this.assembleOrderVo(order, orderItemList);
            return ApiResponse.ofSuccess(orderVo);
        }

        return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "订单不存在");
    }

    public ApiResponse mangerSearch(Long orderNo,PageVo pageVo) {
        DataTable<OrderVo> result = new DataTable<OrderVo>();
        PageHelper.startPage(pageVo.getPageNum(), pageVo.getPageSize());
        WltOrder order = orderMapper.selectByOrderNo(orderNo);
        if (order != null) {
            List<WltOrderItem> orderItemList = itemMapper.getByOrderNo(orderNo);
            OrderVo orderVo = this.assembleOrderVo(order, orderItemList);

            PageInfo pageResult = new PageInfo(Lists.newArrayList(order));
            result.setRecordsTotal(pageResult.getTotal());
            int size = pageResult.getSize();
            result.setSize(size);
            result.setRecordsFiltered(result.getRecordsTotal());
            result.setData(Lists.newArrayList(orderVo));
            return ApiResponse.ofSuccess(result);
        }
        return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "订单不存在");

    }

    public void closeOrder(int hour) {
        Date closeDateTime = DateUtils.addHours(new Date(),-hour);
        List<WltOrder> orderList = orderMapper.selectOrderStatusByCreateTime(ApiResponse.OrderStatusEnum.NO_PAY.getCode(),DateTimeUtil.dateToStr(closeDateTime));
        for(WltOrder order : orderList){
            orderMapper.closeOrderByOrderId(order.getId());
            log.info("关闭订单OrderNo：{}",order.getOrderNo());
        }
    }

    private long generateOrderNo() {
        long currentTime = System.currentTimeMillis();
        return currentTime + new Random().nextInt(100);
    }

    private BigDecimal getOrderTotalPrice( List<WltOrderItem> orderItemList) {
        BigDecimal payment = new BigDecimal("0");
        for (WltOrderItem orderItem : orderItemList) {
            payment =  BigDecimalUtil.add(payment.doubleValue(), orderItem.getTotalPrice().doubleValue());
        }
        return payment;
    }

    public ApiResponse sumCountTotalPrice(Integer userId) {
        Integer totalPrice = orderMapper.SelectSumTotalPrice(userId);

        if (totalPrice == null) {
            return ApiResponse.ofSuccess(0);
        }

        return ApiResponse.ofSuccess(totalPrice);

    }

    @Override
    public ApiResponse deleteByOrderID(Integer id) {
      int rows =   orderMapper.deleteByPrimaryKey(id);
      if (rows > 0) {
          return ApiResponse.ofMessage(HttpStatus.OK.value(), "删除成功");
      } else  {
          return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "删除失败");
      }
    }
}
