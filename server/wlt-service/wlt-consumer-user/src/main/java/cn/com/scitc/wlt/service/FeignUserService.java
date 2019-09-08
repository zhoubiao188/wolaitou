/**
 * @program server
 * @description: 远程调用用户服务
 * @author: zhoubiao
 * @create: 2019/08/28 15:54
 */

package cn.com.scitc.wlt.service;

import cn.com.scitc.wlt.service.user.ExtendsUserService;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "eureka-client-wlt-provider-main")
public interface FeignUserService  extends ExtendsUserService {
}
