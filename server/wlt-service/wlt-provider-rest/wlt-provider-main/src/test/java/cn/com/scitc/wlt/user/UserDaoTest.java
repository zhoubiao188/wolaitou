/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/09/24 08:51
 */

package cn.com.scitc.wlt.user;

import cn.com.scitc.wlt.MainApplicationTests;
import cn.com.scitc.wlt.model.WltRole;
import cn.com.scitc.wlt.model.WltUser;
import cn.com.scitc.wlt.service.user.UserService;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserDaoTest extends MainApplicationTests {

    @Autowired
    private UserService userService;

    @Test
    public void fn1() {
        PageVo pageVo = new PageVo();
        ApiResponse apiResponse = userService.usersList(pageVo);
        System.out.println(apiResponse.getData());
    }

    @Test
    public void fn2() {
      List<Integer> result = new ArrayList<>();
      for (int i = 0; i < 10000000; i ++) {
          result.add(i);
      }

        for (Integer integer : result) {
            System.out.println(integer);
        }
    }

    @Test
    public void fn3() {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < 10000000; i ++) {
            result.add(i);
        }

        result.forEach(f -> {
            System.out.println(f);
        });
    }


    @Test
    public void fn4() {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < 10000000; i ++) {
            result.add(i);
        }
        result.stream().collect(Collectors.toList()).forEach(f -> {
            System.out.println(f);
        });
    }

    @Test
    public void fn5() {
        WltRole role = userService.findByRoleNameId(26);
        System.out.println(role);
    }
}
