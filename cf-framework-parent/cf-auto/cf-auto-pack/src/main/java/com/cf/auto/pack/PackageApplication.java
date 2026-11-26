package com.cf.auto.pack;


import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.web.servlet.MultipartAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
/**
 * 请在此填写描述
 *
 * @ClassName SmsApiApplication
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@EnableDubbo
@EnableAutoConfiguration(exclude = {MultipartAutoConfiguration.class})
@ComponentScan(basePackages = {"com.cf.auto.pack"})
public class PackageApplication {
    public static void main(String[] args) {
        SpringApplication.run(PackageApplication.class,args);
    }
}
