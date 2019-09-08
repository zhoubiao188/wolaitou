/**
 * @program server
 * @description: 我来投网关组件
 * @author: zhoubiao
 * @create: 2019/08/20 17:32
 */

package cn.com.scitc.wlt.wlt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class GateWayApplication {
    public static void main(String[] args) {
        SpringApplication.run(GateWayApplication.class, args);
    }
}
