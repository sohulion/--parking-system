package com.cf.carpark.api.swagger;

import com.cf.carpark.domain.request.CfCarParkUseLogQuery;
import com.cf.carpark.domain.request.PayForCarUseLog;
import com.cf.framework.domain.response.ResponseResult;
import com.cf.pay.domain.CfOrder;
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
@Tag(name = "停车订单")
public interface CfCarParkOrderSwagger {

    @Operation(summary = "根据停车记录id查询订单")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "停车记录id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "couponId", description = "优惠券id", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "useCoupon", description = "是否使用优惠券(默认：是-yes)", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult queryOrderByUseId(String id, String couponId, String useCoupon) throws Exception;

    @Operation(summary = "支付停车费(date部分为null表示无须支付且已支付成功)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult payForCarUseLog(HttpServletRequest httpServletRequest, PayForCarUseLog payForCarUseLog) throws Exception;

    /**
     * 根据停车记录id获取对应的订单数据
     * @param carParkUseLogId
     * @return
     */
    public CfOrder getOrderByCarUseLogId(String carParkUseLogId);

    /**
     * 根据车牌号查询追缴数据
     * @param numberPlate
     * @return
     */
    ResponseResult getRecoveryOrderByNumberPlate(String numberPlate) throws Exception;
}
