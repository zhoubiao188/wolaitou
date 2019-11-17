package cn.com.scitc.wlt.help;

import cn.com.scitc.wlt.MainApplicationTests;
import cn.com.scitc.wlt.model.Help;
import cn.com.scitc.wlt.service.help.HelpService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class HelpTest extends MainApplicationTests {

    @Autowired
    private HelpService helpService;
    @Test
    public void fn1() {
        List<Help> arr = helpService.findAll("常见问题");
        System.out.println("arr:" + arr);
    }
}
