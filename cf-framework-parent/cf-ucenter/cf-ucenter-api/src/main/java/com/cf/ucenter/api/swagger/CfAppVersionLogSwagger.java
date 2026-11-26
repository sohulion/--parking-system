package com.cf.ucenter.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

/**
 * @ClassName CfAppVersionLogSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "APP版本发行管理")
public interface CfAppVersionLogSwagger {

    @Operation(summary = "app新版本检测")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "platform", description = "操作系统平台", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "versionNumber", description = "自己当前应用版本号", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult checkVersion(String platform, String versionNumber);

}
