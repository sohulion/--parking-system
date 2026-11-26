package com.cf.pay.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.pay.domain.request.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;

@Tag(name = "优惠券活动相关")
public interface CfCouponActivitySwagger {

    @Operation(summary = "获取我的优惠券活动列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult getMyCouponActivityList(CfCouponActivityQuery cfCouponActivityQuery) throws Exception;

    @Operation(summary = "获取优惠券活动详情")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "activityId", description = "活动id", required = true, in = ParameterIn.QUERY)
    })
    ResponseResult activityDetail(String activityId) throws Exception;

    @Operation(summary = "店主添加优惠券活动优惠券类型(设置发券时的 金额,有效期)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult shopkeeperAddCouponActivityCouponType(CfCouponActivityCouponTypeForm cfCouponActivityCouponTypeForm) throws Exception;

    @Operation(summary = "店主更新优惠券活动优惠券类型(设置发券时的 金额,有效期)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult shopkeeperUpdateCouponActivityCouponType(CfCouponActivityCouponTypeForm cfCouponActivityCouponTypeForm) throws Exception;

    @Operation(summary = "店主删除优惠券活动优惠券类型")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "couponActivityCouponTypeId", description = "优惠券活动优惠券类型数据id", required = true, in = ParameterIn.QUERY)
    })
    ResponseResult shopkeeperDeleteCouponActivityCouponType(String couponActivityCouponTypeId) throws Exception;

    @Operation(summary = "获取优惠券活动优惠券类型")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult getCouponActivityCouponTypeListByQuery(CfCouponActivityCouponTypeQuery cfCouponActivityQuery) throws Exception;

    @Operation(summary = "获取发券记录")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult getCouponActivityCouponLogList(CfStaffCouponLogQuery cfStaffCouponLogQuery) throws Exception;

    @Operation(summary = "员工生成领券二维码")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    ResponseResult staffCreateCouponQrCode(CfQrCodeForm cfQrCodeForm) throws Exception;

    @Operation(summary = "员工或者店主直接给车辆赠送优惠券")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult staffOrShopkeeperGiveCouponToCar(StaffOrShopkeeperGiveCouponToCar staffOrShopkeeperGiveCouponToCar) throws Exception;

    @Operation(summary = "通过二维码领取优惠券")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult getCouponByQrCode(GetCouponByQrCode getCouponByQrCode) throws Exception;

    @Operation(summary = "给优惠活动充值")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult rechargeToCouponActivity(HttpServletRequest httpServletRequest, RechargeToCouponActivity rechargeToCouponActivity) throws Exception;



}
