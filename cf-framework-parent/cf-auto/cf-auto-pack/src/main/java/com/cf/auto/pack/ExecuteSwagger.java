package com.cf.auto.pack;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.NotEmpty;

@Tag(name = "在线云打包")
public interface ExecuteSwagger {

    @Operation(summary = "在线打包(如果地址你提供的是域名请不要带http://或者https://)")
    @Parameters({
            @Parameter(name = "ip", description = "服务器ip", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "dbIp", description = "数据库地址", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "dbUserName", description = "数据库用户名", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "dbPassword", description = "数据库密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "redisIp", description = "redis地址", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "redisPassword", description = "redis密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "mgIp", description = "mongodb地址", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "mgUserName", description = "mongodb用户名", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "mgPassword", description = "mongodb密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "packCode", description = "打包码1000元/3次(请加微信Dove981011512购买)", required = true, in = ParameterIn.QUERY)
    })
    public String start(
            @NotEmpty(message = "请提供您的网址或者域名ip") String ip,
            @NotEmpty(message = "请提供您的数据库ip地址") String dbIp,
            @NotEmpty(message = "请提供您的数据库用户名") String dbUserName,
            @NotEmpty(message = "请提供您的数据库密码") String dbPassword,
            @NotEmpty(message = "请提供您的redis地址") String redisIp,
            @NotEmpty(message = "请提供您的rdis密码") String redisPassword,
            @NotEmpty(message = "请提供您的mongodb地址") String mgIp,
            @NotEmpty(message = "请提供您的mongodb用户名") String mgUserName,
            @NotEmpty(message = "请提供您的mongodb密码") String mgPassword,
            @NotEmpty(message = "打包码1000元/3次(请加微信Dove981011512购买)") String packCode);
}
