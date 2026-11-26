package com.cf.carpark.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

/**
 * 岗亭人员现金收费时需要提交的请求体
 */
public class UpdateLogAndOrderForm implements Serializable {
    @Schema(description = "停车记录id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String carParkUseLogId;
    @Schema(description = "订单金额")
    private String amountOfMoney;
    @Schema(description = "操作类型")
    private String actionType;
    @Schema(description = "车牌号")
    private String numberPlate;
    @Schema(description = "优惠券id")
    private String couponId;

    public String getCarParkUseLogId() {
        return carParkUseLogId;
    }

    public void setCarParkUseLogId(String carParkUseLogId) {
        this.carParkUseLogId = carParkUseLogId;
    }

    public String getAmountOfMoney() {
        return amountOfMoney;
    }

    public void setAmountOfMoney(String amountOfMoney) {
        this.amountOfMoney = amountOfMoney;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    public String getCouponId() {
        return couponId;
    }

    public void setCouponId(String couponId) {
        this.couponId = couponId;
    }
}
