package com.mall.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class SwaggerConfig {
    /*
    * 1. 配置生成文档信息
    * 2. 配置生成规则
    * */

    @Bean
    public Docket getDocket() {
        // 指定生成的文档封面信息
        ApiInfoBuilder apiInfoBuilder = new ApiInfoBuilder();
        apiInfoBuilder.title("mall接口说明文档")
                .description("此文档为mall第一版接口说明规范")
                .version("1.0.0")
                .contact(new Contact("xiaoming", "www.xxx.com", "a@qq.com"));
        /*
         * 如何获取一个接口/抽象类对象
         * 1. new接口，需要在构造器后的{}中实现接口中的所有抽象方法
         * 2. new子类/实现类
         * 3. 工厂模式
         * */
        ApiInfo apiInfo = apiInfoBuilder.build();

        Docket docket = new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo)
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.mall.controller"))
                .paths(PathSelectors.any())
                .build();
        return docket;
    }
}
