/**
 * @program server
 * @description: 阿里支付
 * @author: zhoubiao
 * @create: 2019/10/15 09:16
 */

package cn.com.scitc.wlt.controller.order;

import cn.com.scitc.wlt.util.LoginUserUtil;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import cn.com.scitc.wlt.service.order.OrderService;
import com.alipay.api.AlipayApiException;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.demo.trade.config.Configs;
import com.google.common.collect.Maps;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Iterator;
import java.util.Map;


@RestController
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;
    private static Logger log = LoggerFactory.getLogger(OrderController.class);

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @RequestMapping("/create")
    public ApiResponse create(Integer productId){
        log.info("调用了create");
        Integer userId = LoginUserUtil.getLoginUserId();
        return  orderService.createOrder(userId, productId);
    }

    @RequestMapping("/cancel")
    public ApiResponse cancel(Long orderNo) {
        Integer userId = LoginUserUtil.getLoginUserId();
        return orderService.cancel(userId, orderNo);
    }

    @RequestMapping("/detail")
    public ApiResponse detail(Long orderNo) {
        Integer userId = LoginUserUtil.getLoginUserId();
        return orderService.getOrderDetail(userId, orderNo);
    }

    @RequestMapping(value = "/list",method = RequestMethod.POST)
    public ApiResponse list(@RequestBody PageVo pageVo) {
        Integer userId = LoginUserUtil.getLoginUserId();
        return orderService.getOrderList(userId, pageVo);
    }

    @RequestMapping(value = "/pay")
    public ApiResponse pay(Long orderNo) {

        if (LoginUserUtil.getLoginUserId() == null) {
            return ApiResponse.ofMessage(500, "您还没有登陆");
        }
        return orderService.pay(orderNo, LoginUserUtil.getLoginUserId());
    }

    @RequestMapping("/alipay_callback")
    public Object alipayCallback(HttpServletRequest request){
        log.error("start.............");
        Map<String,String> params = Maps.newHashMap();

        Map requestParams = request.getParameterMap();
        for(Iterator iter = requestParams.keySet().iterator();iter.hasNext();){
            String name = (String)iter.next();
            String[] values = (String[]) requestParams.get(name);
            String valueStr = "";
            for(int i = 0 ; i <values.length;i++){

                valueStr = (i == values.length -1)?valueStr + values[i]:valueStr + values[i]+",";
            }
            params.put(name,valueStr);
        }
        log.info("支付宝回调,sign:{},trade_status:{},参数:{}",params.get("sign"),params.get("trade_status"),params.toString());

        //非常重要,验证回调的正确性,是不是支付宝发的.并且呢还要避免重复通知.

        params.remove("sign_type");
        try {
            boolean alipayRSACheckedV2 = AlipaySignature.rsaCheckV2(params, Configs.getAlipayPublicKey(),"utf-8",Configs.getSignType());

            if(!alipayRSACheckedV2){
                return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(),"非法请求,验证不通过,再恶意请求我就报警找网警了");
            }
        } catch (AlipayApiException e) {
            log.error("支付宝验证回调异常",e);
        }

        //todo 验证各种数据
        ApiResponse serverResponse = orderService.alicallback(params);
        if(serverResponse.isSuccess()){
            return ApiResponse.AlipayCallBack.RESPONSE_SUCCESS;
        }
        return ApiResponse.AlipayCallBack.RESPONSE_FAILED;
    }

    @RequestMapping(value = "/query_order_pay_status")
    public ApiResponse queryOrderPayStatus(Long orderNo) {
        if (LoginUserUtil.getLoginUserId() == null) {
            return ApiResponse.ofMessage(500, "您还没有登陆");
        }
        ApiResponse result = orderService.queryOrderPayStatus(LoginUserUtil.load().getId(), orderNo);
        if (result.isSuccess()) {
            return ApiResponse.ofSuccess(true);
        }
        return ApiResponse.ofSuccess(false);

    }

    @RequestMapping(value = "/userToken/money")
    public ApiResponse countMoney() {
     Integer userId = LoginUserUtil.getLoginUserId();
     ApiResponse result = orderService.sumCountTotalPrice(userId);
     return ApiResponse.ofSuccess(result);
    }

}
