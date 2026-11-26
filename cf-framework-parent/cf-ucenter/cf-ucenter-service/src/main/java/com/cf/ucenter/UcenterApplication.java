package com.cf.ucenter;


import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

/**
 * 请在此填写描述
 *
 * @ClassName UcenterApplication
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@EnableDubbo(scanBasePackages = "com.cf.ucenter.service.impl")
@EnableAutoConfiguration()
@ComponentScan(basePackages = {"com.cf.ucenter.service","com.cf.ucenter.dao","com.cf.framework"})
@MapperScan("com.cf.ucenter.dao.mapper")
public class UcenterApplication {
    public static void main(String[] args) {
        SpringApplication.run(UcenterApplication.class, args);
    }
}
