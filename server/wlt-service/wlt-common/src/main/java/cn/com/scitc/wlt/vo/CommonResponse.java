/**
 * @program server
 * @description: 统一响应对象
 * @author: zhoubiao
 * @create: 2019/08/20 19:53
 */

package cn.com.scitc.wlt.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class CommonResponse <T> implements Serializable {
    private Integer code;
    private String message;
    private T data;
    private String token;


    public CommonResponse(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public CommonResponse(T data) {
        this.data = data;
    }

    public CommonResponse(T data, String token) {
        this.data = data;
        this.token = token;
    }
}
