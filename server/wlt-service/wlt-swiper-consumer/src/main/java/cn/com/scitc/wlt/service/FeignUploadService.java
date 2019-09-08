package cn.com.scitc.wlt.service;

import cn.com.scitc.wlt.config.UploadConfig;
import cn.com.scitc.wlt.service.admin.ExtendsUploadService;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "eureka-client-wlt-provider-main",configuration = UploadConfig.class)
public interface FeignUploadService extends ExtendsUploadService {
}
