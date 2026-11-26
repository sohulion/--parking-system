package com.cf.ucenter.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.ucenter.domain.CfUser;
import com.cf.ucenter.request.CfCountUserQuery;
import com.cf.ucenter.request.CfUserForm;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestBody;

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
    @Operation(summary = "创建用户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "phone", description = "手机号", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "sms_code", description = "短信验证码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "username", description = "用户名", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "password", description = "密码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "nick_name", description = "昵称", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult create(
            @Pattern(regexp = "^(1[3-9])[0-9]{9}$", message = "手机号不合法") String phone,
            @NotEmpty String smsCode,
            @Pattern(regexp = "^[a-zA-Z0-9_]{5,32}$", message = "用户名长度5-32位") String userName,
            @Size(min = 10, max = 32, message = "密码长度10-32位") String password,
            @Size(min = 1, max = 20, message = "昵称长度1-20位") String nickName);

    @Operation(summary = "根据手机号/用户id/用户名查询用户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "key", description = "搜索关键字", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult findByKey(String key);

    @Operation(summary = "根据用户id获取用户信息")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "uid", description = "用户id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult findById(String uid);

    @Operation(summary = "获取我的信息")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult getMyInfo() throws Exception ;

    @Operation(summary = "根据条件查询用户数据列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "conditions", description = "条件,例子{\"id\":{\"operator\":\"=\",\"value\":200},\"province_id\":{\"operator\":\"between\",\"min\":200,\"max\":300},\"order\":" +
                            "{\"operator\":\"order\",\"list\":{\"id\":{\"type\":\"DESC\",\"alias\":\"cp\"},\"country_id\":{\"type\":\"ASC\",\"alias\":\"cp\"}}}," +
                            "\"limit\":{\"operator\":\"limit\",\"page\":1,\"limit\":10},\"like\":{\"operator\":\"like\",\"list\":{\"name\":{\"0\":{\"value\":\"绿地国博\"," +
                            "\"alias\":\"cp\"},\"1\":{\"value\":\"财富中心\",\"alias\":\"cp\"}},\"country_id\":{\"0\":{\"value\":\"1111\",\"alias\":\"cp\"},\"1\":{\"value\":\"2222\"," +
                            "\"alias\":\"cp\"}}}}}解析出的sql为：SELECT cp.* FROM cf_car_park cp WHERE cp.id=200 AND cp.province_id>=200 AND cp.province_id<=300 AND (cp.name LIKE '%绿地国博%'" +
                            " OR cp.name LIKE '%财富中心%')  AND (cp.country_id LIKE '%1111%' OR cp.country_id LIKE '%2222%') ORDER BY cp.id DESC,cp.country_id ASC LIMIT 0,10", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult selectListByCondition(String conditions);

    @Operation(summary = "更新用户信息")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfUserForm cfUserForm);

    @Operation(summary = "创建用户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult add(@RequestBody CfUserForm cfUserForm);

    @Operation(summary = "统计用户新增记录数")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult countAddLogs(CfCountUserQuery cfCountUserQuery);

}
