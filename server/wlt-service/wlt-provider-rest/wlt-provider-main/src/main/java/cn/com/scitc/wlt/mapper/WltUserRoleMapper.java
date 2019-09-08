package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.WltUserRole;
import org.apache.ibatis.annotations.Param;

public interface WltUserRoleMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(WltUserRole record);

    int insertSelective(WltUserRole record);

    WltUserRole selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(WltUserRole record);

    int updateByPrimaryKey(WltUserRole record);

    int insertRole(@Param("userId") long userId, @Param("roleId") long roleId);

}