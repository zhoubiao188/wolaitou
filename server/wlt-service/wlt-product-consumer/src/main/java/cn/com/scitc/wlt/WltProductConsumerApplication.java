package cn.com.scitc.wlt;

import com.ctrip.framework.apollo.spring.annotation.EnableApolloConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = "cn.com.scitc.wlt")
@EnableFeignClients
@EnableApolloConfig
public class WltProductConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run( WltProductConsumerApplication.class, args );
    }

}
