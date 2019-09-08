/**
 * @program server
 * @description: 全局异常处理
 * @author: zhoubiao
 * @create: 2019/08/20 23:13
 */

package cn.com.scitc.wlt.wlt.advice;

import cn.com.scitc.wlt.wlt.exception.HandleException;
import cn.com.scitc.wlt.wlt.vo.CommonResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class HandleExceptionAdvice  {
    @ExceptionHandler(value = HandleException.class)
    public CommonResponse<String> handlerException(HttpServletRequest request,
                                                   HandleException ex) {
        CommonResponse<String> response = new CommonResponse<>(-1, "business error");

        response.setData(ex.getMessage());
        return  response;
    }
}
