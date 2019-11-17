package cn.com.scitc.wlt.model;

import java.io.Serializable;
import java.util.*;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.google.gson.Gson;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import javax.validation.constraints.NotEmpty;

@Data
public class WltUser implements UserDetails,  Serializable {

    /**
    * 用户唯一id
    */
    private Integer id;

    /**
    * 用户名
    */
    @NotEmpty(message = "用户名不能为空")
    private String name;

    /**
    * 电子邮箱
    */
    private String email;

    /**
    * 电话号码
    */
    @NotEmpty(message = "电话号码不能为空")
    private String phoneNumber;

    /**
    * 密码
    */
    @NotEmpty(message = "密码不能为空 ")
    private String password;

    /**
    * 用户状态 0-正常 1-封禁
    */
    private Integer status;

    /**
    * 用户账号创建时间
    */
    private Date createTime;

    /**
    * 上次登录时间
    */
    private Date lastLoginTime;

    /**
    * 上次更新记录时间
    */
    private Date lastUpdateTime;

    /**
    * 头像
    */
    private String avatar;



    @Transient
    private String telephone;

    @Transient
    @NotEmpty(message = "验证码不能为空")
    private String code;

    private  WltRole role;

    private List<WltRole> wltRoles;


    public WltUser() {
    }

    public WltUser( String name,  String password, WltRole role) {
        this.name = name;
        this.password = password;
        this.role = role;
    }

    public WltUser(Integer id,  String name,  String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }

    public WltUser(
            Integer id,
            String name,
           WltRole role,
            String password) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.role = role;
    }

    //返回分配给用户的角色列表
    @Override
    @JsonIgnore
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();
        System.out.println(role.getName());
        authorities.add(new SimpleGrantedAuthority(role.getName()));
        return authorities;
    }


    
    @Override
    public String getUsername() {
        return name;
    }

    @Override
    public String getPassword() {
        return password;
    }


    //账户是否未过期
    @JsonIgnore
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    //账户是否未被锁
    @Override
    @JsonIgnore
    public boolean isAccountNonLocked() {
        return true;
    }



    @JsonIgnore
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }


    //是否启用
    @JsonIgnore
    @Override
    public boolean isEnabled() {
        return true;
    }
}