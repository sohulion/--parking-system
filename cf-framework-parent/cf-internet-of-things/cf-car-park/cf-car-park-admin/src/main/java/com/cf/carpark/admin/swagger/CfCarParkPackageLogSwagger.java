package com.cf.carpark.admin.swagger;

import com.cf.carpark.domain.request.CfCarParkPackageLogQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "套餐修改记录管理")
public interface CfCarParkPackageLogSwagger {

    @Operation(summary = "根据条件获取套餐操作记录")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult selectByQuery(CfCarParkPackageLogQuery cfCarParkPackageLogQuery) throws Exception;

}
