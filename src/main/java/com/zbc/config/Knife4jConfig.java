package com.zbc.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    @Bean
    public GroupedOpenApi adminApi() {
        return GroupedOpenApi.builder()
                // 分组名称
                .group("自定义分组")
                // 接口请求路径规则
                .pathsToMatch("com.zbc.CenterUserApplication")
                .packagesToScan("com.zbc.CenterUserApplication")
                .build();
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("用户中心项目接口文档")
                        .description("用户中心项目 + 伙伴匹配系统")
                        .version("v1.0.0")
                        .contact(new Contact().name("ZhangBC").email("2754254408@163.com"))
                        .license(new License().name("gitee").url("https://gitee.com/xiao-jinglong/user-center"))
                );
    }


}
