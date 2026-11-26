package com.cf.pay.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.math.BigDecimal;

public class RechargeToCouponActivity implements Serializable {

    @Schema(description = "活动id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String couponActivityId;
    @Schema(description = "充值金额", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal amountOfMoney;
    @Schema(description = "使用场景(wx_web微信网页/wx_mp微信小程序/app/ali_web阿里网页/web-网页通用)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String useScenes;
    @Schema(description = "优惠券类型(1-次数券/2-金额券/3-时长券)")
    private Byte couponType;

    public String getCouponActivityId() {
        return couponActivityId;
    }

    public void setCouponActivityId(String couponActivityId) {
        this.couponActivityId = couponActivityId;
    }

    public BigDecimal getAmountOfMoney() {
        return amountOfMoney;
    }

    public void setAmountOfMoney(BigDecimal amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    public String getUseScenes() {
        return useScenes;
    }

    public void setUseScenes(String useScenes) {
        this.useScenes = useScenes;
    }

    public Byte getCouponType() {
        return couponType;
    }

    public void setCouponType(Byte couponType) {
        this.couponType = couponType;
    }
}
