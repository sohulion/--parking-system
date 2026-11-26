package com.cf.carpark.api.swagger;

import com.cf.carpark.domain.request.CfCarParkCarForm;
import com.cf.carpark.domain.request.CfCarParkCarQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "车辆管理")
public interface CfCarParkCarSwagger {

    @Operation(summary = "添加车辆")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult add(CfCarParkCarForm cfCarParkCarForm) throws Exception;

    @Operation(summary = "删除车辆")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult delete(String id) throws Exception;

    @Operation(summary = "我的车辆")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    public ResponseResult getMyCarsByCondition(CfCarParkCarQuery cfCarParkCarQuery) throws Exception;
}
