package com.zbc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.zbc.mapper")
public class CenterUserApplication {

	public static void main(String[] args) {
		SpringApplication.run(CenterUserApplication.class, args);
	}

}
