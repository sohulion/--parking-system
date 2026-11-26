package com.cf.sms.domain;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import java.io.Serializable;

/**
 * 发送短信请求实体
 */
public class SendSms implements Serializable {

    @Schema(description = "图片", requiredMode = Schema.RequiredMode.REQUIRED)
    @Pattern(regexp = "^(1[3-9])[0-9]{9}$", message = "手机号不合法")
    private String phone;
    @Schema(description = "短信类型(1-注册/2-身份验证/3-通知)", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 1, message = "最小值1")
    @Max(value = 3, message = "最大值3")
    private Integer type;
    @Schema(description = "腾讯滑动验证票据", requiredMode = Schema.RequiredMode.REQUIRED)
    private String ticket;
    @Pattern(regexp = "^(web|wxmin){1}$", message = "web-网页或app/wxmin-微信小程序")
    private String platform;
    @Schema(description = "随机字符串")
    private String randstr;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getRandstr() {
        return randstr;
    }

    public void setRandstr(String randstr) {
        this.randstr = randstr;
    }
}
