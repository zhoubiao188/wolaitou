package cn.com.scitc.wlt;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.com.scitc.wlt.mapper")
public class WltProviderKamengApplication {

	public static void main(String[] args) {
		SpringApplication.run(WltProviderKamengApplication.class, args);
	}

}
