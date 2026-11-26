package com.cf.logistics.admin;


import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
/**
 * 请在此填写描述
 *
 * @ClassName LogisticsAdminApplication
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@EnableAutoConfiguration
@ComponentScan(basePackages = {"com.cf.logistics.admin"})
@ComponentScan(basePackages = {"com.cf.framework"})   //扫描common包,因为我们需要在Common中统一捕获异常和其它处理
@EnableDubbo
public class LogisticsAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(LogisticsAdminApplication.class,args);
    }

}
