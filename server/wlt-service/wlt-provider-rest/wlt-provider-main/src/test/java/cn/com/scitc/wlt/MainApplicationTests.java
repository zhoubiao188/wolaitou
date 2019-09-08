/**
 * @program server
 * @description: 主测试入口
 * @author: zhoubiao
 * @create: 2019/09/03 14:25
 */

package cn.com.scitc.wlt;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;


@RunWith(SpringRunner.class)
@SpringBootTest
@Configuration
@ActiveProfiles("test")
public class MainApplicationTests {
    @Test
    public void test() {
        System.out.println(1);
    }
}
