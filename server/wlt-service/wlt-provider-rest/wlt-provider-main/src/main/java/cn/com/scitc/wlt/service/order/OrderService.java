package cn.com.scitc.wlt.service.order;

import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;

import java.util.List;
import java.util.Map;

public interface OrderService {
    ApiResponse pay(Long orderNo, Integer userId);

    ApiResponse alicallback(Map<String,String> params);

    ApiResponse createOrder(Integer userId, Integer productId);

    ApiResponse cancel(Integer userId, Long orderNo);

    ApiResponse getOrderDetail(Integer userId, Long orderNo);

    ApiResponse mangeList(PageVo pageVo);

    ApiResponse mangerDetail(Long orderNo);

    ApiResponse mangerSearch(Long orderNo,PageVo pageVo);

    ApiResponse getOrderList(Integer userId, PageVo pageVo);

    ApiResponse queryOrderPayStatus(Integer userId, Long orderNo);

    ApiResponse deleteByOrderID(Integer id);

    ApiResponse sumCountTotalPrice(Integer userId);
}
