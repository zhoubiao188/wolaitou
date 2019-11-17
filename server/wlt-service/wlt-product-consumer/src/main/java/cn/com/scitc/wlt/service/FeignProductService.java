package cn.com.scitc.wlt.service;

import cn.com.scitc.wlt.service.product.ExtendsProductService;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient("eureka-client-wlt-provider-main")
public interface FeignProductService extends ExtendsProductService {
}
