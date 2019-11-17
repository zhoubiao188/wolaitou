/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/10/04 10:49
 */

package cn.com.scitc.wlt.product;

import cn.com.scitc.wlt.MainApplicationTests;
import cn.com.scitc.wlt.mapper.WltProductMapper;
import cn.com.scitc.wlt.model.WltProduct;
import cn.com.scitc.wlt.service.product.ProductService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ProductTest extends MainApplicationTests {

    @Autowired
    private ProductService productService;

    @Autowired
    private WltProductMapper productMapper;

    @Test
    public void fn1() {
       List<WltProduct> result =  productMapper.findByColumn("status","1");
        System.out.println(result);
    }

}
