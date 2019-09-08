/**
 * @program server
 * @description: 远程调用用户服务接口
 * @author: zhoubiao
 * @create: 2019/08/28 16:16
 */

package cn.com.scitc.wlt.controller;

import cn.com.scitc.wlt.service.FeignUserService;
import cn.com.scitc.wlt.vo.ApiResponse;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/wlt-provider-main/api/user")
@Slf4j
public class FeignUserController {
    public final FeignUserService userService;

    public final CircuitBreakerRegistry circuitBreakerRegistry;


    public FeignUserController(FeignUserService userService, CircuitBreakerRegistry circuitBreakerRegistry) {
        this.circuitBreakerRegistry = circuitBreakerRegistry;
        this.userService = userService;
    }


    @RequestMapping(value = "/login",method = RequestMethod.POST)
    public ApiResponse login (@RequestBody Map<String,String> map) {
      Object result = userService.login(map);
      return ApiResponse.ofSuccess( result );
    }


    @RequestMapping(value = "/sms/code", method = RequestMethod.POST)
    public ApiResponse smsCode (@RequestBody Map<String,String> map) {
      Object result = userService.smsCode(map);
      return ApiResponse.ofSuccess(result);
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public ApiResponse register (@RequestBody Map<String,String> map) {
        Object result = userService.register(map);
        return ApiResponse.ofSuccess(result);
    }

    @RequestMapping(value = "/updatePasswordByPhone", method = RequestMethod.PUT)
    public ApiResponse updatePasswordByPhone(@RequestBody Map<String,String> map) {
        Object result = userService.updatePasswordByPhone(map);
        return ApiResponse.ofSuccess(result);
    }
}
