package cn.com.scitc.wlt.exception;

import cn.com.scitc.wlt.vo.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class MyControllerAdvice {
    private Logger log = LoggerFactory.getLogger(this.getClass());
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
        log.error("Exception ->" + ex.getMessage());
        return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "未知错误");
    }

}
