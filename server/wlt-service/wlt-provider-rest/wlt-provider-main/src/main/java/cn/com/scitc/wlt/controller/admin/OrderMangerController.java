/**
 * @program server
 * @description: 管理员后台查看订单相关信息
 * @author: zhoubiao
 * @create: 2019/10/17 18:00
 */

package cn.com.scitc.wlt.controller.admin;

import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import cn.com.scitc.wlt.service.order.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/manger/order")
public class OrderMangerController {

    public final OrderService orderService;

    public OrderMangerController(OrderService orderService) {
        this.orderService = orderService;
    }
    @RequestMapping(value = "/list",method = RequestMethod.POST)
    public ApiResponse orderList(@RequestBody PageVo pageVo) {
        return orderService.mangeList(pageVo);
    }

    @RequestMapping(value = "/detail")
    public ApiResponse detail(Long orderNo) {
        return orderService.mangerDetail(orderNo);
    }

    @RequestMapping(value = "/search")
    public ApiResponse mangerSearch(Long orderNo,PageVo pageVo) {
        return orderService.mangerSearch(orderNo, pageVo);
    }


    @RequestMapping(value = "/deleteOrderId/{id}",method = RequestMethod.DELETE)
    public ApiResponse deleteOrderId(@PathVariable("id") Integer id) {
        return orderService.deleteByOrderID(id);
    }
}
