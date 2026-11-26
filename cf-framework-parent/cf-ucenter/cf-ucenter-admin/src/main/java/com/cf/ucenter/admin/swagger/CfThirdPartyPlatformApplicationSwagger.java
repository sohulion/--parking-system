package com.cf.ucenter.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.ucenter.request.CfThirdPartyPlatformApplicationForm;
import com.cf.ucenter.request.CfThirdPartyPlatformApplicationQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

/**
 * 第三方相关
 *
 * @ClassName DepartmentSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "第三方应用管理")
public interface CfThirdPartyPlatformApplicationSwagger {

    @Operation(summary = "第三方应用列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult getListByQuery(CfThirdPartyPlatformApplicationQuery cfThirdPartyPlatformApplicationQuery);

    @Operation(summary = "添加第三方应用")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult add(CfThirdPartyPlatformApplicationForm cfThirdPartyPlatformApplicationForm);

    @Operation(summary = "更新第三方应用")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfThirdPartyPlatformApplicationForm cfThirdPartyPlatformApplicationForm);

    @Operation(summary = "删除第三方应用")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "appid", description = "数据id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult delete(String appid);

}
