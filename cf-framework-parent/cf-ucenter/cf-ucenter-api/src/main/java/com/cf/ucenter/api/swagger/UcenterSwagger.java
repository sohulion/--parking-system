package com.cf.ucenter.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.ucenter.domain.CfUser;
import com.cf.ucenter.domain.WxUser;
import com.cf.ucenter.request.CfUserCustomerForm;
import com.cf.ucenter.request.CfWxUserForm;
import com.cf.ucenter.request.CheckSms;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.*;

/**
 * 请在此填写描述
 *
 * @ClassName UcenterSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "用户常规业务模块")
public interface UcenterSwagger {
    @Operation(summary = "注册用户")
    @Parameters({
            @Parameter(name = "phone", description = "手机号", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "sms_code", description = "短信验证码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "username", description = "用户名", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "password", description = "密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "nick_name", description = "昵称", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult register(
            @Pattern(regexp = "^(1[3-9])[0-9]{9}$",message = "手机号不合法") String phone,
            @NotEmpty String smsCode,
            @Pattern(regexp = "^[a-zA-Z0-9_]{5,32}$",message = "用户名长度5-32位") String userName,
            @Size(min = 10, max = 32, message = "密码长度10-32位") String password,
            @Size(min = 1, max = 20, message = "昵称长度1-20位") String nickName);

    @Operation(summary = "根据手机号/用户id/用户名查询用户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "key", description = "搜索关键字", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult findByKey(
            @Pattern(regexp = "^[a-zA-Z0-9_]{1,64}$", message = "关键字长度1-64位") String key);

    @Operation(summary = "根据用户id获取用户信息")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "uid", description = "用户id", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "simpleQuery", description = "是否为简单查询(传yes则只返回用户基本信息)", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult findById(String uid, String simpleQuery) throws Exception;

    @Operation(summary = "修改密码")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "password", description = "新密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "smsCode", description = "当前用户绑定手机收到的验证码", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult modifyPasswordByPhoneAndCode(String password, String smsCode) throws Exception;

    @Operation(summary = "找回密码")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "password", description = "新密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "phone", description = "手机号", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "smsCode", description = "短信验证码", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult recoverPasswordByPhoneAndCode(String phone, String password, String smsCode);

    @Operation(summary = "用户基本资料更新(昵称/头像/性别等)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult customerBaseUpdate(CfUserCustomerForm cfUserCustomerForm) throws Exception;

    @Operation(summary = "根据传入的微信unionid和相关用户信息进行用户(创建/更新)等操作")
    ResponseResult updateCustomerByWxUser(CfWxUserForm cfWxUserForm) throws Exception;

    @Operation(summary = "根据unionid和apiToekn获取用户信息(不存在则新增)")
    ResponseResult getUserInfoByUnionIdAndApiToken(CfWxUserForm cfWxUserForm);

    @Operation(summary = "绑定手机号")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult bindPhone(CheckSms checkSms) throws Exception;

    @Operation(summary = "获取用户客户端ip")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getClientIp(HttpServletRequest request) throws Exception;

}
