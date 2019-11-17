package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.WltOrderItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WltOrderItemMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(WltOrderItem record);

    int insertSelective(WltOrderItem record);

    WltOrderItem selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(WltOrderItem record);

    int updateByPrimaryKey(WltOrderItem record);

    List<WltOrderItem> getByOrderNoUserId(@Param("orderNo")Long orderNo, @Param("userId")Integer userId);

    List<WltOrderItem> getByOrderNo(@Param("orderNo")Long orderNo);

    void batchInsert(@Param("orderItemList") List<WltOrderItem> orderItemList);


}