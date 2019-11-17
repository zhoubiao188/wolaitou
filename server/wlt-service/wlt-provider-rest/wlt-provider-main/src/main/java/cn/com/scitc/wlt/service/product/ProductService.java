package cn.com.scitc.wlt.service.product;

import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.DataTable;
import cn.com.scitc.wlt.vo.PageVo;
import cn.com.scitc.wlt.model.WltProduct;

import java.util.List;

public interface ProductService {

    ApiResponse saveOrUpdateProduct(WltProduct wltProduct);

    ApiResponse setSaleStatus(Integer productId, Integer status);

    DataTable<WltProduct> tables(PageVo pageVo);

    WltProduct selectId(Integer id);

    List<WltProduct>topThree();

}
