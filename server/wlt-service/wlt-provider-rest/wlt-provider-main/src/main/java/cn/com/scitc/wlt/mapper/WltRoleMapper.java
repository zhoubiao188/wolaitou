package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.WltRole;
import org.apache.ibatis.annotations.Param;


public interface WltRoleMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(WltRole record);

    int insertSelective(WltRole record);

    WltRole selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(WltRole record);

    int updateByPrimaryKey(WltRole record);

   WltRole findRoleById( Integer userId);

    WltRole findRoleByUserId(@Param("userId") Integer userId);



}