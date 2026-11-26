package com.cf.pay.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

public class CfStaffCouponSettingQuery implements Serializable {
    @Schema(description = "数据id")
    private String id;
    @Schema(description = "员工id")
    private String staffId;
    @Schema(description = "优惠券活动id")
    private String couponActivityId;
    @Schema(description = "优惠券活动id串")
    private List<String> couponActivityIds;

    private Byte couponType;
    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId == null ? null : staffId.trim();
    }

    public String getCouponActivityId() {
        return couponActivityId;
    }

    public void setCouponActivityId(String couponActivityId) {
        this.couponActivityId = couponActivityId == null ? null : couponActivityId.trim();
    }

    public List<String> getCouponActivityIds() {
        return couponActivityIds;
    }

    public void setCouponActivityIds(List<String> couponActivityIds) {
        this.couponActivityIds = couponActivityIds;
    }

    public Byte getCouponType() {
        return couponType;
    }

    public void setCouponType(Byte couponType) {
        this.couponType = couponType;
    }
}