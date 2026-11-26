package com.cf.ucenter.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.ucenter.request.CfWeixinConfigForm;
import com.cf.ucenter.request.CfWeixinConfigQuery;
import com.cf.ucenter.request.UnlimitedForm;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

/**
 * 微信配置相关
 *
 * @ClassName CfWeixinConfigSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "微信配置管理")
public interface CfWeixinConfigSwagger {

    @Operation(summary = "微信配置列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult list(CfWeixinConfigQuery cfWeixinConfigQuery);

    @Operation(summary = "添加微信配置")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult add(CfWeixinConfigForm cfWeixinConfigForm);

    @Operation(summary = "更新微信配置")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfWeixinConfigForm cfWeixinConfigForm);

    @Operation(summary = "删除微信配置")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult delete(String id);

    @Operation(summary = "获取微信小程序二维码")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    Object getUnlimited(UnlimitedForm unlimitedForm) throws Exception;

    @Operation(summary = "获取自定义的二维码")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "path", description = "创建自定义的二维码", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "width", description = "宽度", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "height", description = "高度", required = true, in = ParameterIn.QUERY)
    })
    Object createSelfDefinedQrCode(String path, Integer width, Integer height) throws Exception;

    @Operation(summary = "获取海康的密钥")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult getHKAccessToken() throws Exception;

}
