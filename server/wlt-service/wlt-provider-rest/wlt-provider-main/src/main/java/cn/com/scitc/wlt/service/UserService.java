package cn.com.scitc.wlt.service;

import cn.com.scitc.wlt.model.WltUser;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.CommonResponse;

public interface UserService {

    WltUser findUserByName(String userName);

    WltUser findUserByTelephone(String telephone);

    void addUserByPhone(WltUser user);

    void updateUser(Integer id, String email, String phoneNumber);

    void updatePassword(Integer id,  String password);



}
