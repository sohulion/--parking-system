package com.cf.charging.admin.swagger;

import com.cf.charging.domain.request.CfChargingStationLinkUserForm;
import com.cf.charging.domain.request.CfChargingStationLinkUserQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "充电站关联人员管理")
public interface CfChargingStationLinkUserSwagger {

    @Operation(summary = "添加充电站关联人员")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult add(CfChargingStationLinkUserForm cfChargingStationLinkUserForm) throws Exception;

    @Operation(summary = "更新充电站关联人员")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfChargingStationLinkUserForm cfChargingStationLinkUserForm);

    @Operation(summary = "根据条件查询充电站关联人员数据列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)

    })
    public ResponseResult getListByQuery(CfChargingStationLinkUserQuery cfChargingStationLinkUserQuery) throws Exception;

    @Operation(summary = "删除充电站关联人员")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "充电站关联人员数据id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult delete(String id) throws Exception;

}
