package com.cf.position.service;


import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

/**
 * 位置服务启动类
 *
 * @ClassName SmsApplication
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@EnableDubbo(scanBasePackages = "com.cf.position.service.impl")
@EnableAutoConfiguration()
@ComponentScan(basePackages = {"com.cf.position.service","com.cf.position.dao","com.cf.framework"})
@MapperScan("com.cf.position.dao.mapper")
public class PositionApplication {
    public static void main(String[] args) {
        SpringApplication.run(PositionApplication.class, args);
    }
}
