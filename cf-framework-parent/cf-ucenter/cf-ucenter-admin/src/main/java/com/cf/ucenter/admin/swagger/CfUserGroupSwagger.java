package com.cf.ucenter.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

@Tag(name = "用户群组管理")
public interface CfUserGroupSwagger {
    @Operation(summary = "创建群")
    @Parameters({
        @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
        @Parameter(name = "name", description = "群名", required = true, in = ParameterIn.QUERY),
        @Parameter(name = "people_cap", description = "群人数上限", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult createGroup(
            @NotEmpty String name,
            @Pattern(regexp = "^(200|500|1000|2000){1}$", message = "暂时只支持200|500|1000|2000人群") String peopleCap
    ) throws Exception ;
}
