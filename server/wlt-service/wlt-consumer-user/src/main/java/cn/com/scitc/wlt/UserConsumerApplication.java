/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/08/28 14:18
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
public class UserConsumerApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserConsumerApplication.class, args);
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
