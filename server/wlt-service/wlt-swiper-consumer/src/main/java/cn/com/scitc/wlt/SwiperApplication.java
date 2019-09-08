/**
 * @program server
 * @description: 轮播图服务
 * @author: zhoubiao
 * @create: 2019/09/03 20:52
 */

package cn.com.scitc.wlt;

import feign.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
@EnableEurekaClient
@EnableDiscoveryClient
public class SwiperApplication {
    public static void main(String[] args) {
        SpringApplication.run(SwiperApplication.class, args);
    }

    /**
     * 启用日志
     * @return
     */
    @Bean
    Logger.Level loggerLeavel() {
        return Logger.Level.FULL;
    }
}
