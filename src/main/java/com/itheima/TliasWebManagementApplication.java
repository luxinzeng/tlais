package com.itheima;

import com.github.pagehelper.PageInterceptor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.context.annotation.Bean;
//开启了Spring boot对于Servlet组件的支持
@ServletComponentScan
@SpringBootApplication
public class TliasWebManagementApplication {

	@Bean
	public PageInterceptor pageInterceptor() {
		return new PageInterceptor();
	}

    public static void main(String[] args) {
        SpringApplication.run(TliasWebManagementApplication.class, args);
    }

}
