/**
 * @program server
 * @description: 理财产品接口
 * @author: zhoubiao
 * @create: 2019/10/04 10:23
 */

package cn.com.scitc.wlt.service.product.impl;

import cn.com.scitc.wlt.service.product.ProductService;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.DataTable;
import cn.com.scitc.wlt.vo.PageVo;
import cn.com.scitc.wlt.mapper.WltProductMapper;
import cn.com.scitc.wlt.model.WltProduct;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@SuppressWarnings("all")
public class ProductServiceImpl implements ProductService {
    private Logger log = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private WltProductMapper productMapper;
    @Override
    public ApiResponse saveOrUpdateProduct(WltProduct wltProduct) {
        return null;
    }

    @Override
    public ApiResponse setSaleStatus(Integer productId, Integer status) {
        if (productId == null || status == null) {
            return ApiResponse.ofMessage( HttpStatus.NOT_FOUND.value(), "理财产品id，状态参数不能为空");
        }
        WltProduct product = new WltProduct();
        product.setProductId(productId);
        product.setStatus(status);
        int rowCount = productMapper.updateByPrimaryKeySelective(product);
        if (rowCount > 0) {
            return ApiResponse.ofMessage(HttpStatus.OK.value(), "修改理财产品状态成功");
        }
        return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "修改理财产品状态失败");
    }


    @Override
    public DataTable<WltProduct> tables(PageVo pageVo) {
        PageHelper.startPage(pageVo.getPageNum(), pageVo.getPageSize());
        if (pageVo.getColumns().equals("byListAll")) {
            List<WltProduct> products = productMapper.findAll();
            PageInfo pageResult = new PageInfo(products);
            DataTable<WltProduct> tables = new DataTable<>();
            tables.setRecordsTotal(pageResult.getTotal());
            int size = pageResult.getSize();
            tables.setSize(size);
            tables.setRecordsFiltered(tables.getRecordsTotal());
            tables.setData(products);
            return tables;
        }

        if (pageVo.getColumns().equals("byBetween") && !pageVo.getKeywords().equals("") &&
                !pageVo.getValue1().equals("") && !pageVo.getValue2().equals("")) {
            List<WltProduct> products = productMapper.findByColumnBetweenParam1AndParam2(pageVo.getKeywords(), pageVo.getValue1(), pageVo.getValue2());
            PageInfo pageResult = new PageInfo(products);
            int size = pageResult.getSize();
            DataTable<WltProduct> tables = new DataTable<>();
            tables.setRecordsTotal(((Page)products).getTotal());
            tables.setRecordsFiltered(tables.getRecordsTotal());
            tables.setSize(size);
            tables.setData(products);
            return tables;
        }
       if (pageVo.getColumns().equals("byLike")) {
           List<WltProduct> products = productMapper.findByColumn( pageVo.getKeywords(),"%" + pageVo.getValue1() + "%");
           PageInfo pageResult = new PageInfo(products);
           int size = pageResult.getSize();
           DataTable<WltProduct> tables = new DataTable<>();
           tables.setRecordsTotal(pageResult.getTotal());
           tables.setRecordsFiltered(tables.getRecordsTotal());
           tables.setSize(size);
           tables.setData(products);
           return tables;
       }

       return null;
    }

    @Override
    public WltProduct selectId(Integer id) {
        return productMapper.findByProductId(id);
    }

    @Override
    public List<WltProduct> topThree() {
        return productMapper.topThree();
    }
}
