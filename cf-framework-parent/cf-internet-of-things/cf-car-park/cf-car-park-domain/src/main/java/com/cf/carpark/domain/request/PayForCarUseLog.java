package com.cf.carpark.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.List;

/**
 * 为指定停车记录缴纳停车费
 */
public class PayForCarUseLog implements Serializable {

    @Schema(description = "停车记录id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String id;

    @Schema(description = "支付账号id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String payTypeId;

    @Schema(description = "优惠券id")
    private String couponId;

    @Schema(description = "第三方追缴订单号")
    private List<String> recoveryOrderIds;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPayTypeId() {
        return payTypeId;
    }

    public void setPayTypeId(String payTypeId) {
        this.payTypeId = payTypeId;
    }

    public String getCouponId() {
        return couponId;
    }

    public void setCouponId(String couponId) {
        this.couponId = couponId;
    }

    public List<String> getRecoveryOrderIds() {
        return recoveryOrderIds;
    }

    public void setRecoveryOrderIds(List<String> recoveryOrderIds) {
        this.recoveryOrderIds = recoveryOrderIds;
    }
}
