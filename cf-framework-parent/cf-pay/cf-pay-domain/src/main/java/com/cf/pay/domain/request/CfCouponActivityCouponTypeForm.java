package com.cf.pay.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.io.Serializable;
import java.math.BigDecimal;

public class CfCouponActivityCouponTypeForm implements Serializable {
    @Schema(description = "数据id")
    private String id;
    @Schema(description = "优惠券活动id")
    private String couponActivityId;
    @Schema(description = "有效时长(单位:毫秒)")
    @Min(message = "有效时长>=600000", value = 600000)
    private Long fixedExtensionTime;
    @Schema(description = "优惠券面额")
    private BigDecimal denomination;

    private Byte couponType;
    @Schema(description = "是否要求在服务中领取(0-否/1-是)")
    private Byte requireUsing;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getCouponActivityId() {
        return couponActivityId;
    }

    public void setCouponActivityId(String couponActivityId) {
        this.couponActivityId = couponActivityId == null ? null : couponActivityId.trim();
    }

    public Long getFixedExtensionTime() {
        return fixedExtensionTime;
    }

    public void setFixedExtensionTime(Long fixedExtensionTime) {
        this.fixedExtensionTime = fixedExtensionTime;
    }

    public BigDecimal getDenomination() {
        return denomination;
    }

    public void setDenomination(BigDecimal denomination) {
        this.denomination = denomination;
    }

    public Byte getCouponType() {
        return couponType;
    }

    public void setCouponType(Byte couponType) {
        this.couponType = couponType;
    }

    public Byte getRequireUsing() {
        return requireUsing;
    }

    public void setRequireUsing(Byte requireUsing) {
        this.requireUsing = requireUsing;
    }
}