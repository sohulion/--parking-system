package com.cf.ucenter.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.ucenter.request.CfStaffForm;
import com.cf.ucenter.request.CfStaffQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "员工管理")
public interface CfStaffSwagger {

    @Operation(summary = "雇主删除员工")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "员工记录id", required = true, in = ParameterIn.QUERY)
    })
    ResponseResult employerDeleteStaff(String id) throws Exception;

    @Operation(summary = "雇主更新员工数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    ResponseResult employerUpdateStaff(CfStaffForm cfStaffForm) throws Exception;

    @Operation(summary = "雇主添加员工")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    ResponseResult employerAddStaff(CfStaffForm cfStaffForm) throws Exception;

    @Operation(summary = "获取我的员工")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER)
    })
    ResponseResult getMyStaffList(CfStaffQuery cfStaffQuery) throws Exception;

}
