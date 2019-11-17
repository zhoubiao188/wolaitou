/**
 * @program server
 * @description: 登陆实现
 * @author: zhoubiao
 * @create: 2019/08/24 00:33
 */

package cn.com.scitc.wlt.auth;

import cn.com.scitc.wlt.mapper.WltRoleMapper;
import cn.com.scitc.wlt.model.WltRole;
import cn.com.scitc.wlt.model.WltUser;
import cn.com.scitc.wlt.service.user.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Slf4j
@Component("CustomUserDetailsService")
public class CustomUserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Autowired
    private WltRoleMapper roleMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        WltUser user = userService.findUserByName( username );
        if (user == null) {
            throw new UsernameNotFoundException( String.format( "'%s'.这个用户不存在", username ) );
        }
        WltRole roles = roleMapper.findRoleByUserId( user.getId() );
        user.setRole(roles);
        return user;
    }

}
