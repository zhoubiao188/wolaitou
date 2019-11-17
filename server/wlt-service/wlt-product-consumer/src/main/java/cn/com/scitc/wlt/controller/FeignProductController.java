/**
 * @program server
 * @description: 远端调用理财产品
 * @author: zhoubiao
 * @create: 2019/10/04 14:26
 */

package cn.com.scitc.wlt.controller;

import cn.com.scitc.wlt.service.FeignProductService;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wlt-provider-main/api/product")
public class FeignProductController {
    @Autowired
    private FeignProductService productService;

    @RequestMapping(value = "/selectList",method = RequestMethod.POST)
    public ApiResponse selectList(@RequestBody PageVo pageVo) {
       Object result =  productService.selectList(pageVo);
       return ApiResponse.ofSuccess(result);
    }
    @RequestMapping(value = "/selectId/{id}")
    public ApiResponse selectId(@PathVariable("id") Integer id) {
     Object result = productService.selectId(id);
     return ApiResponse.ofSuccess(result);
    }

    @RequestMapping(value = "/select/TopThree")
    public ApiResponse topThree() {
        Object result = productService.topThree();
        return ApiResponse.ofSuccess(result);
    }
}
