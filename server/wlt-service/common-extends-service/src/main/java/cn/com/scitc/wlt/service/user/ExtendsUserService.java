package cn.com.scitc.wlt.service.user;
import cn.com.scitc.wlt.vo.ApiResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.Map;

public interface ExtendsUserService {
    /**
     * 远程登陆调用接口
     * @param map
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/api/user/login", method = RequestMethod.POST)
    ApiResponse login(@RequestBody Map<String,String> map);

    /**
     * 远程短信发送调用接口
     * @param map
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/api/user/sms/code", method = RequestMethod.POST)
    ApiResponse smsCode(@RequestBody Map<String,String> map);

    /**
     * 远程短信注册调用接口
     * @param map
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/api/user/register", method = RequestMethod.POST)
    ApiResponse register(@RequestBody Map<String,String> map);


    /**
     * 远程短信找回密码
     * @param map
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/api/user/updatePasswordByPhone", method = RequestMethod.PUT)
    ApiResponse updatePasswordByPhone(@RequestBody Map<String,String> map);
}
