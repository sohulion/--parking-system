package com.cf.carpark.admin.swagger;

import com.cf.carpark.domain.request.CfCarParkCarLimitForm;
import com.cf.carpark.domain.request.CfCarParkCarLimitQuery;
import com.cf.carpark.domain.request.CfCarParkSpecialCarForm;
import com.cf.carpark.domain.request.CfCarParkSpecialCarQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "特殊车辆管理")
public interface CfCarParkSpecialCarSwagger {

    @Operation(summary = "添加")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult add(CfCarParkSpecialCarForm cfCarParkSpecialCarForm);

    @Operation(summary = "更新")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfCarParkSpecialCarForm cfCarParkSpecialCarForm);

    @Operation(summary = "删除")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult delete(String id);

    @Operation(summary = "根据Query条件查询")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getListByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery) throws Exception;

    @Operation(summary = "根据Query条件查询,包含停车场信息")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult selectContinCarParkByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery) throws Exception;

    @Operation(summary = "批量导入特殊车辆数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult importExcelParkSpecialCar(@RequestParam(value = "file", required = true) MultipartFile file) throws Exception;
}
