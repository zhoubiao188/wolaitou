package cn.com.scitc.wlt.service.user;

import cn.com.scitc.wlt.model.WltRole;
import cn.com.scitc.wlt.model.WltUser;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;

public interface UserService {

    WltUser findUserByName(String userName);

    WltUser findUserByTelephone(String telephone);

    void addUserByPhone(WltUser user);

    void updateUser(WltUser user);

    void updatePassword(Integer id,  String password);

    ApiResponse usersList(PageVo pageVo);

    WltRole findByRoleNameId(Integer userId);

    void updateStatus(Integer id, Integer status);

    void updateRoleName(Integer userId, String name);


}
