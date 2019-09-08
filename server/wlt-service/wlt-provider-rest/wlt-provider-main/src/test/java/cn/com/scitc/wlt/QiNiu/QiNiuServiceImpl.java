/**
 * @program server
 * @description: 七牛云上传测试
 * @author: zhoubiao
 * @create: 2019/09/03 17:02
 */

package cn.com.scitc.wlt.QiNiu;

import cn.com.scitc.wlt.MainApplicationTests;
import cn.com.scitc.wlt.service.qiniu.QiNiuService;
import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import org.junit.Assert;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.File;

public class QiNiuServiceImpl extends MainApplicationTests {

    @Autowired
    private QiNiuService qiNiuService;

    @Test
    public void fn1() {
        String fileName = "/Users/zhoubiao/Desktop/333.png";
        File file = new File(fileName);

        Assert.assertTrue(file.exists());

        try {
            Response response = qiNiuService.uploadFile(file);
            Assert.assertTrue(response.isOK());
        } catch (QiniuException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testDelete() {
        String key = "Fkvqx5jTBImXjp4yxmfFWdR7NzGg";
        try {
            Response response = qiNiuService.delete(key);
            Assert.assertTrue(response.isOK());
        } catch (QiniuException e) {
            e.printStackTrace();
        }
    }

}
