/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/10/01 14:09
 */

package cn.com.scitc.wlt;

import cn.com.scitc.wlt.mapper.WltProductMapper;
import cn.com.scitc.wlt.service.StartMainService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class ServiceTest extends WltProviderKamengApplicationTests {

    @Autowired
    private StartMainService startMainService;

    @Autowired
    private WltProductMapper productMapper;
    @Test
    public void fn1() {
        startMainService.start();
    }

    @Test
    public void fn2() {
        startMainService.start2();
    }

//    @Test
//    public void fn3() {
//       List<WltProduct> list =  productMapper.findListByProductId();
//       list.stream().forEach(e -> {
//           System.out.println(e.getAttention());
//       });
//    }

//    @Test
//    public void fn2() {
//        String t1 = "“永乐 1 号”187 天型 AC2129";
//        Pattern p = Pattern.compile(regEx);
//        Matcher m = p.matcher(t1);
//
//        String a = m.replaceAll("").trim();
//        System.out.println(a);
//    }
}
