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

    List<WltProduct> findListByProductId();
    int batchUpdate(@Param("list")List<WltProduct> list);//批量更新

    WltProduct findByProductId(@Param("productId") Integer productId);

    WltProduct findByPublishCity(@Param("publishCity") String publishCity);

}