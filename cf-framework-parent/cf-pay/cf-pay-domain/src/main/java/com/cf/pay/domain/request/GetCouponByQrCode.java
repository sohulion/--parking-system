package com.cf.pay.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

public class GetCouponByQrCode implements Serializable {

    @Schema(description = "优惠券类型id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String couponActivityCouponTypeId;
    @Schema(description = "二维码id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String qrCodeId;
    @Schema(description = "车牌号")
    private String numberPlate;
    @Schema(description = "二维码创建者id")
    private String qrCodeCreateId;
    @Schema(description = "优惠券类型(1-次数券/2-金额券/3-时长券)")
    private Byte couponType;
    @Schema(description = "数量，发送时长表示小时数，次数券表示次数")
    private Integer quantity;

    public String getCouponActivityCouponTypeId() {
        return couponActivityCouponTypeId;
    }

    public void setCouponActivityCouponTypeId(String couponActivityCouponTypeId) {
        this.couponActivityCouponTypeId = couponActivityCouponTypeId;
    }

    public String getQrCodeId() {
        return qrCodeId;
    }

    public void setQrCodeId(String qrCodeId) {
        this.qrCodeId = qrCodeId;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    public String getQrCodeCreateId() {
        return qrCodeCreateId;
    }

    public void setQrCodeCreateId(String qrCodeCreateId) {
        this.qrCodeCreateId = qrCodeCreateId;
    }

    public Byte getCouponType() {
        return couponType;
    }

    public void setCouponType(Byte couponType) {
        this.couponType = couponType;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
