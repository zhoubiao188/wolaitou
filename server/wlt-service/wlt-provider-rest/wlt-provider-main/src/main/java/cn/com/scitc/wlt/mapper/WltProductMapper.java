package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.WltProduct;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WltProductMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(WltProduct record);

    int insertSelective(WltProduct record);

    WltProduct selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(WltProduct record);

    int updateByPrimaryKey(WltProduct record);

    List<WltProduct> findByColumn(@Param( "column" ) String column, @Param( "value" ) String value);

    List<WltProduct> findByColumnBetweenParam1AndParam2(@Param( "column" ) String column, @Param("param1") String param1, @Param("param2") String  param2);

    List<WltProduct> findAll();

    WltProduct findByProductId(@Param("productId") Integer productId);

    List<WltProduct> topThree();

    List<WltProduct> findByProductNameAndProductId(@Param("productName") String productName, @Param("productId") Integer productId);

}