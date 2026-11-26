package com.cf.logistics.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;

@TableName("cf_logistics_queuing_area_platform")
public class CfLogisticsQueuingAreaPlatform implements Serializable {
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @TableId(value = "id", type = IdType.INPUT)
    private Long id;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long queuingAreaId;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long logisticsStorehouseId;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long logisticsStorehousePlatformId;

    @TableField(exist = false)
    private CfLogisticsStorehouse cfLogisticsStorehouse;

    @TableField(exist = false)
    private CfLogisticsStorehousePlatform cfLogisticsStorehousePlatform;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getQueuingAreaId() {
        return queuingAreaId;
    }

    public void setQueuingAreaId(Long queuingAreaId) {
        this.queuingAreaId = queuingAreaId;
    }

    public Long getLogisticsStorehouseId() {
        return logisticsStorehouseId;
    }

    public void setLogisticsStorehouseId(Long logisticsStorehouseId) {
        this.logisticsStorehouseId = logisticsStorehouseId;
    }

    public Long getLogisticsStorehousePlatformId() {
        return logisticsStorehousePlatformId;
    }

    public void setLogisticsStorehousePlatformId(Long logisticsStorehousePlatformId) {
        this.logisticsStorehousePlatformId = logisticsStorehousePlatformId;
    }

    public CfLogisticsStorehouse getCfLogisticsStorehouse() {
        return cfLogisticsStorehouse;
    }

    public void setCfLogisticsStorehouse(CfLogisticsStorehouse cfLogisticsStorehouse) {
        this.cfLogisticsStorehouse = cfLogisticsStorehouse;
    }

    public CfLogisticsStorehousePlatform getCfLogisticsStorehousePlatform() {
        return cfLogisticsStorehousePlatform;
    }

    public void setCfLogisticsStorehousePlatform(CfLogisticsStorehousePlatform cfLogisticsStorehousePlatform) {
        this.cfLogisticsStorehousePlatform = cfLogisticsStorehousePlatform;
    }
}