/**
 * @program server
 * @description: 理财商品
 * @author: zhoubiao
 * @create: 2019/10/04 14:05
 */

package cn.com.scitc.wlt.controller.product;

import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import cn.com.scitc.wlt.model.WltProduct;
import cn.com.scitc.wlt.service.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @RequestMapping(value = "/selectList", method = RequestMethod.POST)
    public ApiResponse selectList(@RequestBody PageVo pageVo) {
      Object result =   productService.tables(pageVo);
      return ApiResponse.ofSuccess(result);
    }

    @RequestMapping(value = "/selectId/{id}")
    public ApiResponse selectId(@PathVariable("id") Integer id) {
        if (id == null) {
            return ApiResponse.ofMessage( HttpStatus.NOT_FOUND.value(), "id不能为空");
        }
        WltProduct result = productService.selectId(id);

        if (result != null) {
            return ApiResponse.ofSuccess(result);
        }
        return null;
    }

    @RequestMapping(value = "/select/TopThree")
    public ApiResponse topThree() {
        List<WltProduct> result = productService.topThree();
        return ApiResponse.ofSuccess(result);
    }
}
