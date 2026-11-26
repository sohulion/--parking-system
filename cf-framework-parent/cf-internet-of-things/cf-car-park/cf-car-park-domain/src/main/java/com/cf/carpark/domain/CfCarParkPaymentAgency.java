package com.cf.carpark.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cf.pay.domain.CfUserPaymentAgency;

import java.io.Serializable;

@TableName("cf_car_park_payment_agency")
public class CfCarParkPaymentAgency implements Serializable {
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

    private String carParkId;

    private String userPaymentAgency;

    private Integer sortIndex;

    @TableField(exist = false)
    private CfUserPaymentAgency cfUserPaymentAgency;

    @TableField(exist = false)
    private CfCarPark cfCarPark;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getCarParkId() {
        return carParkId;
    }

    public void setCarParkId(String carParkId) {
        this.carParkId = carParkId == null ? null : carParkId.trim();
    }

    public String getUserPaymentAgency() {
        return userPaymentAgency;
    }

    public void setUserPaymentAgency(String userPaymentAgency) {
        this.userPaymentAgency = userPaymentAgency == null ? null : userPaymentAgency.trim();
    }

    public Integer getSortIndex() {
        return sortIndex;
    }

    public void setSortIndex(Integer sortIndex) {
        this.sortIndex = sortIndex;
    }

    public CfUserPaymentAgency getCfUserPaymentAgency() {
        return cfUserPaymentAgency;
    }

    public void setCfUserPaymentAgency(CfUserPaymentAgency cfUserPaymentAgency) {
        this.cfUserPaymentAgency = cfUserPaymentAgency;
    }

    public CfCarPark getCfCarPark() {
        return cfCarPark;
    }

    public void setCfCarPark(CfCarPark cfCarPark) {
        this.cfCarPark = cfCarPark;
    }
}