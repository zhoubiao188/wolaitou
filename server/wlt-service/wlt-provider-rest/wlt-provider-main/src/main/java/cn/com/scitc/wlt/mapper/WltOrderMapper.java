package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.WltOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WltOrderMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(WltOrder record);

    int insertSelective(WltOrder record);

    WltOrder selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(WltOrder record);

    int updateByPrimaryKey(WltOrder record);

    WltOrder selectByUserIdAndOrderNo(@Param("userId") Integer userId, @Param("orderNo") Long orderNo);

    WltOrder selectByOrderNo(@Param("orderNo") Long orderNo);

    List<WltOrder> selectByUserId(@Param("userId") Integer userId);

    List<WltOrder> selectAll();

    List<WltOrder> selectOrderStatusByCreateTime(@Param("status") Integer status,@Param("date") String date);

    int closeOrderByOrderId(Integer id);

    Integer SelectSumTotalPrice(@Param("userId") Integer userId);

}