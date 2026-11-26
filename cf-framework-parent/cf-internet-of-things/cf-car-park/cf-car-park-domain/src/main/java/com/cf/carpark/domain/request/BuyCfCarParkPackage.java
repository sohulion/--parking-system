package com.cf.carpark.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

public class BuyCfCarParkPackage implements Serializable {

    @Schema(description = "套餐产品id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cfCarParkPackagePriceId;
    @Schema(description = "支付账号id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String payTypeId;
    @Schema(description = "车牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String numberPlate;

    public String getCfCarParkPackagePriceId() {
        return cfCarParkPackagePriceId;
    }

    public void setCfCarParkPackagePriceId(String cfCarParkPackagePriceId) {
        this.cfCarParkPackagePriceId = cfCarParkPackagePriceId;
    }

    public String getPayTypeId() {
        return payTypeId;
    }

    public void setPayTypeId(String payTypeId) {
        this.payTypeId = payTypeId;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }
}
