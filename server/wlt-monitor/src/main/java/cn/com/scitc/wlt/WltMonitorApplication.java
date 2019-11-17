package cn.com.scitc.wlt;

import com.ctrip.framework.apollo.spring.annotation.EnableApolloConfig;
import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAdminServer
@EnableApolloConfig
public class WltMonitorApplication {

    public static void main(String[] args) {
        SpringApplication.run( WltMonitorApplication.class, args );
    }

}
