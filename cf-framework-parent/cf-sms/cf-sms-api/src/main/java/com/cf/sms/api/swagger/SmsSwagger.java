package com.cf.sms.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.sms.domain.SendSms;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

@Tag(name = "短信模块")
public interface SmsSwagger {
    @Operation(summary = "发送短信")
    public ResponseResult sendSms(HttpServletRequest httpServletRequest, SendSms sendSms)throws Exception;
}
