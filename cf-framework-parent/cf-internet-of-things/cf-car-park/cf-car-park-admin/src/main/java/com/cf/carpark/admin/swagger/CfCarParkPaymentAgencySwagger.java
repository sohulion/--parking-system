package com.cf.carpark.admin.swagger;

import com.cf.carpark.domain.CfCarParkPaymentAgency;
import com.cf.carpark.domain.request.CfCarParkPaymentAgencyForm;
import com.cf.carpark.domain.request.CfCarParkPaymentAgencyQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

/**
 * 停车场关联支付账户管理
 *
 * @ClassName CfCarParkPackageSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "停车场收款账户")
public interface CfCarParkPaymentAgencySwagger {

    @Operation(summary = "新增停车场收款账户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult add(CfCarParkPaymentAgencyForm cfCarParkPaymentAgencyForm) throws Exception;

    @Operation(summary = "更新停车场收款账户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult update(CfCarParkPaymentAgencyForm cfCarParkPaymentAgencyForm) throws Exception;

    @Operation(summary = "解除停车场收款账户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult delete(String id) throws Exception;

    @Operation(summary = "根据条件搜索停车场收款账户")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult selectByQuery(CfCarParkPaymentAgencyQuery cfCarParkPaymentAgencyQuery) throws Exception;

}
