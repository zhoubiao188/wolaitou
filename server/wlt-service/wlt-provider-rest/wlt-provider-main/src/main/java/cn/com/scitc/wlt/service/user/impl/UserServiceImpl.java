/**
 * @program server
 * @description: 用户接口
 * @author: zhoubiao
 * @create: 2019/08/23 11:22
 */

package cn.com.scitc.wlt.service.user.impl;

import cn.com.scitc.wlt.auth.TypeConverter;
import cn.com.scitc.wlt.service.user.UserService;
import cn.com.scitc.wlt.util.JwtUtils;
import cn.com.scitc.wlt.mapper.WltRoleMapper;
import cn.com.scitc.wlt.mapper.WltUserMapper;
import cn.com.scitc.wlt.mapper.WltUserRoleMapper;
import cn.com.scitc.wlt.model.WltRole;
import cn.com.scitc.wlt.model.WltUser;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.DataTable;
import cn.com.scitc.wlt.vo.PageVo;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Slf4j
@SuppressWarnings("all")
public class UserServiceImpl implements UserService {


    public final WltUserMapper wltUserMapper;
    public final WltRoleMapper wltRoleMapper;
    public final PasswordEncoder passwordEncoder;
    public final WltUserRoleMapper wltUserRoleMapper;

    public UserServiceImpl(WltUserMapper wltUserMapper,
                           WltRoleMapper wltRoleMapper,
                           PasswordEncoder passwordEncoder,
                           WltUserRoleMapper wltUserRoleMapper,
                           JwtUtils jwtTokenUtil) {
        this.wltUserMapper = wltUserMapper;
        this.wltRoleMapper = wltRoleMapper;
        this.passwordEncoder = passwordEncoder;
        this.wltUserRoleMapper = wltUserRoleMapper;
    }



    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public WltUser findUserByName(String userName) {
        WltUser user = wltUserMapper.findByName(userName);
        if (user == null) {
            return null;
        }
       WltRole roles = wltRoleMapper.findRoleByUserId(user.getId());
        if (roles == null) {
            throw new DisabledException("权限非法");
        }
        return user;
    }

    @Override
    public WltUser findUserByTelephone(String telephone) {
        WltUser user = wltUserMapper.findUserByPhoneNumber(telephone);
        if (user == null) {
            return null;
        }
       WltRole roles = wltRoleMapper.findRoleByUserId(user.getId());

        if (roles == null) {

            throw new DisabledException("权限非法");
        }

        return user;
    }

    @Override
    @Transactional
    public void addUserByPhone(WltUser user) {
        user.setPhoneNumber(user.getPhoneNumber());
        user.setName(user.getName());
        Date now = new Date();
        user.setCreateTime(now);
        user.setLastLoginTime(now);
        user.setLastUpdateTime(now);
        user.setPassword(passwordEncoder.encode(user.getPassword()));//md5加密
        user.setStatus(0);
        //注册用户
        wltUserMapper.insert(user);
        WltRole role = new WltRole();
        role.setUserId(user.getId());
        role.setName("ROLE_USER");
        //注册角色
        wltRoleMapper.insert(role);
        //插入用户id和角色id
        wltUserRoleMapper.insertRole(user.getId(), user.getId());

    }


    @Override
    @Transactional
    public void updateUser(WltUser user) {
        int rows = wltUserMapper.updateByPrimaryKeySelective(user);
    }


    @Override
    @Transactional
    public void updatePassword(Integer id, String password) {
        wltUserMapper.updatePassword(id, password);

    }

    @Override
    public ApiResponse usersList(PageVo pageVo) {
        DataTable<WltUser> tables = new DataTable<WltUser>();
        PageHelper.startPage(pageVo.getPageNum(), pageVo.getPageSize());
        List<WltUser> userList = wltUserMapper.getUserList();
        boolean b = TypeConverter.fieldsIsNull(userList);
        userList.stream().forEach(u -> {
            u.setPassword(null);
        });
        PageInfo pageResult = new PageInfo(userList);
        tables.setRecordsTotal(((Page)userList).getTotal());
        int size = pageResult.getSize();
        tables.setSize(size);
        tables.setRecordsFiltered(tables.getRecordsTotal());
        tables.setData(pageResult.getList());
        return ApiResponse.ofSuccess(tables);
    }

    @Override
    public WltRole findByRoleNameId(Integer userId) {
        return wltRoleMapper.findByUserIdRoleName(userId);
    }

    @Override
    @Transactional
    public void updateStatus(Integer id, Integer status) {
        wltUserMapper.updateStatus(id, status);
    }

    @Override
    @Transactional
    public void updateRoleName(Integer userId, String  name) {
        wltRoleMapper.updateRoleName(userId, name);
    }
}
