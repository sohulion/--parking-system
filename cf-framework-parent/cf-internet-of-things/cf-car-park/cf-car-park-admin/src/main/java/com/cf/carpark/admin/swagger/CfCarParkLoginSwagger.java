package com.cf.carpark.admin.swagger;

import com.cf.carpark.domain.request.CfCarParkCarTypeForm;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 请在此填写描述
 *
 * @ClassName CfCarParkLoginSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "停车场登录")
public interface CfCarParkLoginSwagger {

    @Operation(summary = "登录")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "username", description = "用户名", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "password", description = "密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "code", description = "验证码", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult login(String username, String password, String code) throws Exception;

    @Operation(summary = "退出")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "type", description = "方式(all-当前用户所有客户端都退出登录/current-只退出当前客户端)", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult logout(String type) throws Exception;
}
