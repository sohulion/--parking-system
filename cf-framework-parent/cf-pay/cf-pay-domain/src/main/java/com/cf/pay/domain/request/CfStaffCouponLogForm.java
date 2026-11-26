package com.cf.pay.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.math.BigDecimal;

public class CfStaffCouponLogForm implements Serializable {
    @Schema(description = "数据id")
    private String id;
    @Schema(description = "优惠券id")
    private String couponId;
    @Schema(description = "优惠券活动id")
    private String couponActivityId;
    @Schema(description = "员工id")
    private String staffId;
    @Schema(description = "受赠人id")
    private String toUid;
    @Schema(description = "优惠券面额")
    private BigDecimal denomination;
    @Schema(description = "创建时间")
    private Long createTime;
    @Schema(description = "受赠体(商品id/车牌号等)")
    private String recipientBody;
    @Schema(description = "优惠券类型(1-次数券/2-金额券/3-时长券)")
    private Byte couponType;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getCouponId() {
        return couponId;
    }

    public void setCouponId(String couponId) {
        this.couponId = couponId == null ? null : couponId.trim();
    }

    public String getCouponActivityId() {
        return couponActivityId;
    }

    public void setCouponActivityId(String couponActivityId) {
        this.couponActivityId = couponActivityId == null ? null : couponActivityId.trim();
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId == null ? null : staffId.trim();
    }

    public String getToUid() {
        return toUid;
    }

    public void setToUid(String toUid) {
        this.toUid = toUid == null ? null : toUid.trim();
    }

    public BigDecimal getDenomination() {
        return denomination;
    }

    public void setDenomination(BigDecimal denomination) {
        this.denomination = denomination;
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public String getRecipientBody() {
        return recipientBody;
    }

    public void setRecipientBody(String recipientBody) {
        this.recipientBody = recipientBody;
    }

    public Byte getCouponType() {
        return couponType;
    }

    public void setCouponType(Byte couponType) {
        this.couponType = couponType;
    }
}