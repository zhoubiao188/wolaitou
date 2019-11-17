package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.WltUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WltUserMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(WltUser record);

    int insertSelective(WltUser record);

    WltUser selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(WltUser record);

    int updateByPrimaryKey(WltUser record);

    WltUser findByName(String userName);

    WltUser findUserByPhoneNumber(String telephone);

    String selectPasswordByUsername(String username);

    void updateUser(@Param("id") Integer id,@Param("email") String email, @Param("phoneNumber") String phoneNumber);

    void updatePassword(@Param("id") Integer id, @Param("password") String password);

    List<WltUser> getUserList();

    void updateStatus(@Param("id") Integer id, @Param("status") Integer status);

}