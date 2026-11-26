package com.cf.pay.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.pay.domain.request.CfPaymentAgencyQuery;
import com.cf.pay.domain.request.CfUserPaymentAgencyQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

/**
 * 支付方式
 *
 * @ClassName CfUserPaymentAgencySwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "支付方式(机构)")
public interface CfPaymentAgencySwagger {
    @Operation(summary = "获取停车场的支付方式(机构)")
    @Parameters({
//            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "carParkId", description = "停车场id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "useScenes", description = "使用场景(wx_web微信网页/wx_mp微信网页/app/ali_web阿里网页/web-网页通用)", required = true, in = ParameterIn.QUERY),
    })
    public ResponseResult getPaymentAgencyListByCarParkId(String carParkId, String useScenes);

    @Operation(summary = "根据条件获取支付机构列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getPaymentAgencyListByQuery(CfPaymentAgencyQuery cfPaymentAgencyQuery);

    @Operation(summary = "根据条件获取支付账号基础数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getUserPaymentAgencyListByQuery(CfUserPaymentAgencyQuery cfUserPaymentAgencyQuery);
}
