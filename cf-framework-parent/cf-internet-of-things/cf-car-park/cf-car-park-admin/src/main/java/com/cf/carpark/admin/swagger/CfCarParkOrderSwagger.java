package com.cf.carpark.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.pay.domain.CfOrder;
import com.cf.pay.domain.request.CfCountFinanceQuery;
import com.cf.pay.domain.request.CfOrderQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 请在此填写描述
 *
 * @ClassName CfCarParkOrderSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "停车订单管理")
public interface CfCarParkOrderSwagger {

    @Operation(summary = "根据停车记录id查询订单")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "停车记录id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "mode", description = "模式(realTime-实时/static-静态)", required = false, in = ParameterIn.QUERY),
    })
    public ResponseResult queryOrderByUseId(String id, String mode) throws Exception;

    /**
     * 根据停车记录id获取对应的订单数据
     * @param carParkUseLogId
     * @return
     */
    public CfOrder getOrderByCarUseLogId(String carParkUseLogId);

    @Operation(summary = "统计指定日期订单金额")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult countByQuery(CfCountFinanceQuery cfCountFinanceQuery) throws Exception;
}
