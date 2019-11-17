package cn.com.scitc.wlt.controller;

import cn.com.scitc.wlt.service.FeignUploadService;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wlt-provider-main/manger/order")
public class FeignOrderMangerController {
    private Logger log = LoggerFactory.getLogger(this.getClass());

    private final FeignUploadService orderServer;

    public FeignOrderMangerController(FeignUploadService orderServer) {
        this.orderServer = orderServer;
    }

    @RequestMapping(value = "/list",method = RequestMethod.POST)
    public ApiResponse orderList(@RequestBody PageVo pageVo) {
        return orderServer.orderList(pageVo);
    }

    @DeleteMapping(value = "/deleteOrderId/{id}")
    public ApiResponse deleteOrderId(@PathVariable("id") Integer id) {
        return orderServer.deleteOrderId(id);
    }
}
