/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/09/04 09:14
 */

package cn.com.scitc.wlt.jwt;

import cn.com.scitc.wlt.MainApplicationTests;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Value;

public class JwtConfigTests extends MainApplicationTests {
    @Value("${wlt.jwt.header}")
    private String header;
    @Test
    public void fn1() {
        System.out.println("header:" + header);
    }

}
