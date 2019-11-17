package cn.com.scitc.wlt.exception;

import cn.com.scitc.wlt.vo.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class MyControllerAdvice {
    /**
     * 系统异常 拦截器
     * @param ex
     * @return
     */
    @ResponseBody
    @ExceptionHandler(value = Exception.class)
    public ApiResponse errorHandler(Exception ex) {
        if (ex.getMessage().contains("com.netflix.client.ClientException")) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "服务实例未启动");
        }
        return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "未知错误");
    }

}
