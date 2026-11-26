package com.cf.pay.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.pay.domain.request.CfStaffCouponSettingForm;
import com.cf.pay.domain.request.CfStaffCouponSettingQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "员工发放优惠券设置")
public interface CfStaffCouponSettingSwagger {

    @Operation(summary = "添加员工发放优惠券设置")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult employerAddStaffCouponSetting(CfStaffCouponSettingForm cfStaffCouponSettingForm) throws Exception;

    @Operation(summary = "更新员工发放优惠券设置")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult employerUpdateStaffCouponSetting(CfStaffCouponSettingForm cfStaffCouponSettingForm) throws Exception;

    @Operation(summary = "获取员工发放优惠券设置")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    ResponseResult getStaffCouponSettingByQuery(CfStaffCouponSettingQuery cfStaffCouponSettingQuery) throws Exception;

}
