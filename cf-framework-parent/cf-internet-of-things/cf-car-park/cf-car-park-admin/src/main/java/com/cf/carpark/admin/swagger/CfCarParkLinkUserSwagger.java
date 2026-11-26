package com.cf.carpark.admin.swagger;

import com.cf.carpark.domain.request.CfCarParkLinkUserForm;
import com.cf.carpark.domain.request.CfCarParkLinkUserQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 请在此填写描述
 *
 * @ClassName CfCarParkPackageSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "停车场员工管理")
public interface CfCarParkLinkUserSwagger {

    @Operation(summary = "新增停车场员工")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult add(@Validated @RequestBody CfCarParkLinkUserForm cfCarParkLinkUserForm) throws Exception;

    @Operation(summary = "更新停车场员工")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult update(@Validated @RequestBody CfCarParkLinkUserForm cfCarParkLinkUserForm) throws Exception;

    @Operation(summary = "删除停车场员工")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult delete(String id) throws Exception;

    @Operation(summary = "根据条件获取停车场员工列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult getCarParkLinkUserListByQuery(@Validated CfCarParkLinkUserQuery cfCarParkLinkUserQuery) throws Exception;



}
