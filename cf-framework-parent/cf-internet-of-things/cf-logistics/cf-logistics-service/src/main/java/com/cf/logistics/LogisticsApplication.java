package com.cf.logistics;


import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

/**
 * 请在此填写描述
 *
 * @ClassName LogisticsApplication
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@EnableDubbo(scanBasePackages = "com.cf.logistics.service.impl")
@EnableAutoConfiguration()
@ComponentScan(basePackages = {"com.cf.logistics.service","com.cf.logistics.dao","com.cf.framework"})
@MapperScan("com.cf.logistics.dao.mapper")
public class LogisticsApplication{

    public static void main(String[] args) {
        SpringApplication.run(LogisticsApplication.class, args);
    }
}
