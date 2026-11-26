package com.cf.carpark.admin.swagger;

import com.cf.carpark.domain.request.CfCarParkVisitForm;
import com.cf.carpark.domain.request.CfCarParkVisitQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "车辆预约到访管理")
public interface CfCarParkVisitSwagger {

    @Operation(summary = "添加")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult add(CfCarParkVisitForm cfCarParkVisitForm);

    @Operation(summary = "更新")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfCarParkVisitForm cfCarParkVisitForm);

    @Operation(summary = "删除")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "数据id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult delete(Long id);

    @Operation(summary = "根据Query条件查询")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getListByQuery(CfCarParkVisitQuery cfCarParkVisitQuery) throws Exception;

    @Operation(summary = "根据Query条件查询,包含停车场信息")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult selectContinByQuery(CfCarParkVisitQuery cfCarParkVisitQuery) throws Exception;

}
