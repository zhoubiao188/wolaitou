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

    void updateRoleName(@Param("userId") Integer userId, @Param("name") String name);

    WltRole findRoleByUserId(@Param("userId") Integer userId);

    WltRole findByUserIdRoleName(@Param("userId") Integer userId);
}