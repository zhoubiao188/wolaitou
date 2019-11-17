package cn.com.scitc.wlt.service;

import cn.com.scitc.wlt.service.admin.ExtendsHelpService;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient("eureka-client-wlt-provider-main")
public interface FeignHelpService  extends ExtendsHelpService {
}
