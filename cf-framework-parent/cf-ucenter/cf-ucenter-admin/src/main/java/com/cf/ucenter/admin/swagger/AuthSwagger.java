package com.cf.ucenter.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.framework.domain.ucenter.request.LoginRequest;
import com.cf.ucenter.request.CfAuthForm;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.constraints.Pattern;

/**
 * 请在此填写描述
 *
 * @ClassName AuthSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "用户权限")
public interface AuthSwagger {
    @Operation(summary = "登录")
    @Parameters({
            @Parameter(name = "content-type", description = "请求方式", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult login(LoginRequest loginRequest) throws Exception;

    @Operation(summary = "退出登录")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "type", description = "方式(all-当前用户所有客户端都退出登录/current-只退出当前客户端)", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult logout(String type) throws Exception;

    @Operation(summary = "获取权限列表")
    @Parameters({
        @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
        @Parameter(name = "type", description = "类型(user-将标识用户所拥有的权限/role-将标识角色所拥有的权限)", required = false, in = ParameterIn.QUERY),
        @Parameter(name = "value", description = "值(若type参数为user则该值表示用户id，否则表示为角色id)", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult getAuths(
        @RequestParam(value = "type", required = false)
        @Pattern(regexp = "^(user|role){1}$", message = "暂时只支持user|role两种类型")String type, String value);

    @Operation(summary = "添加权限")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult addAuth(@Validated CfAuthForm cfAuthForm);

    @Operation(summary = "更新权限")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult updateAuth(@Validated CfAuthForm cfAuthForm);

    @Operation(summary = "删除权限")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult deleteAuth(String id);

    @Operation(summary = "根据角色id获取获取角色权限路径")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "roleId", description = "角色id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult getAuthPathByRoleId(String roleId);

    @Operation(summary = "根据角色id获取获取完整的父子权限-带前端路由")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "roleId", description = "角色id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult getFullAuthsByRoleId(String roleId);
}
