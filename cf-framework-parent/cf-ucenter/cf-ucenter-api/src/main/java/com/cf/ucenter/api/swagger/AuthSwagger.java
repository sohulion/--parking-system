package com.cf.ucenter.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.framework.domain.ucenter.request.LoginRequest;
import com.cf.pay.domain.request.CfAccountQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.ModelAndView;

import jakarta.validation.constraints.Pattern;

/**
 * 请在此填写描述
 *
 * @ClassName AuthSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "用户授权与验证模块")
public interface AuthSwagger {
    @Operation(summary = "登录")
    public ResponseResult login(LoginRequest loginRequest) throws Exception;

    @Operation(summary = "手机登录")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult loginByPhone(@RequestBody LoginRequest loginRequest) throws Exception;

    @Operation(summary = "退出登录")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "type", description = "方式(all-当前用户所有客户端都退出登录/current-只退出当前客户端)", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult logout(String type) throws Exception;

    @Operation(summary = "微信登录")
    @Parameters({
    })
    public ModelAndView wxLogin() throws Exception;

    @Operation(summary = "网页根据微信code码获取微信用户基本用户数据信息")
    @Parameters({
            @Parameter(name = "code", description = "微信code码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "appid", description = "微信公众号appid", required = false, in = ParameterIn.QUERY)
    })
    public ModelAndView getWxBaseUserInfoByCode(String code, String appid) throws Exception;

    @Operation(summary = "生成跳转到微信小程序的数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "url", description = "要跳转的地址", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "appid", description = "如果不是系统默认的appid，请在此提供appid，会调取cf_third_party_platform_application数据库表的数据", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult createJumpToWxMinData(String url, String appid) throws Exception;

    @Operation(summary = "网页根据支付宝code码获取微信用户基本用户数据信息")
    @Parameters({
            @Parameter(name = "auth_code", description = "支付宝code码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "appid", description = "如果不是系统默认的appid，请在此提供appid，会调取cf_third_party_platform_application数据库表的数据", required = false, in = ParameterIn.QUERY)
    })
    public ModelAndView getAliBaseUserInfoByCode(String auth_code, String appid) throws Exception;

    @Operation(summary = "小程序根据支付宝code码获取用户基本用户数据信息")
    @Parameters({
            @Parameter(name = "auth_code", description = "支付宝code码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "appid", description = "如果不是系统默认的appid，请在此提供appid，会调取cf_third_party_platform_application数据库表的数据", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult getAliMinBaseUserInfoByCode(String auth_code, String appid) throws Exception;

    @Operation(summary = "根据微信code码获取微信用户基本用户数据信息")
    @Parameters({
            @Parameter(name = "code", description = "微信code码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "loginType", description = "登录方式(mp-小程序|app-手机应用)\")", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "encryptedData", description = "为小程序登录时请提供", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "iv", description = "为小程序登录时请提供", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "url", description = "回调地址，如果不给使用系统配置", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "appid", description = "如果不是系统默认的appid，请在此提供appid，会调取cf_third_party_platform_application数据库表的数据", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult getWxBaseUserInfoByCodeAndLoginType(String code,@Pattern(regexp = "^[mp|app]$", message = "请提供登录方式(mp-小程序|app-手机应用)") String loginType, String encryptedData, String iv, String url, String appid) throws Exception;

    @Operation(summary = "获取用户手机号，成功获取后会更新用户手机号")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "code", description = "code码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "loginType", description = "登录方式(wx_mp-小程序|ali_mp-支付宝小程序))", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "encryptedData", description = "通过解密获取手机号时请提供", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "iv", description = "通过解密获取手机号时请提供", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "appid", description = "非系统默认小程序时需要传入appid", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult getUserPhonenumberByCodeAndLoginType(
            String code,
            @Pattern(regexp = "^[wx_mp|ali_mp]$", message = "请提供登录方式(wx_mp-小程序|ali_mp-支付宝小程序)") String loginType,
            String encryptedData, String iv, String appid
    ) throws Exception;

    @Operation(summary = "获取指定用户的账户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult getUserAccount(CfAccountQuery cfAccountQuery) throws Exception;
}
