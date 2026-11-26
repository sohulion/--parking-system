package com.cf.position.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "地区管理")
public interface CfAreasSwagger {
    @Operation(summary = "获取所有地区")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult selectAll();

    @Operation(summary = "根据等级和父级id")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "level", description = "级别", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "parentId", description = "父级id", in = ParameterIn.QUERY),
    })
    public ResponseResult selectByLevelAndParentId(Integer level, String parentId);
}
