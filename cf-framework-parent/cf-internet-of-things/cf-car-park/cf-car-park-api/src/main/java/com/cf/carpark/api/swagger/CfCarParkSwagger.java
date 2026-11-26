package com.cf.carpark.api.swagger;

import com.cf.carpark.domain.request.CfCarParkForm;
import com.cf.carpark.domain.request.CfCarParkQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import java.math.BigDecimal;

@Tag(name = "停车场相关")
public interface CfCarParkSwagger {

    @Operation(summary = "查询附近停车场")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "positionX", description = "位置经度", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "positionY", description = "位置纬度", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "page", description = "页码", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "limit", description = "每页数据条数", required = false, in = ParameterIn.QUERY),
    })
    public ResponseResult selectNearbyDatas(BigDecimal positionX, BigDecimal positionY, Integer page, Integer limit) throws Exception;

    @Operation(summary = "根据条件查询停车场列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getListByQuery(CfCarParkQuery cfCarParkQuery) throws Exception;

    @Operation(summary = "获取指定停车场的收费规则")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "carParkId", description = "停车场id", required = true, in = ParameterIn.QUERY),
    })
    public ResponseResult getCarParkChargingRules(String carParkId) throws Exception;

    @Operation(summary = "根据传入的经纬度(计算距离)和优惠券id查询该优惠券可用的停车场列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "positionX", description = "位置经度", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "positionY", description = "位置纬度", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "couponId", description = "优惠券id(必须是停车场优惠id，其他类型优惠券可能无法返回数据)", required = true, in = ParameterIn.QUERY)
    })
    ResponseResult selectContalDistanceListByCouponId(BigDecimal positionX, BigDecimal positionY, String couponId) throws Exception;

    @Operation(summary = "获取mqtt协议连接数最少的服务器ip")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public String getMqttLinkIp() throws Exception;

    @Operation(summary = "测试")
    public Object test() throws Exception;
}
