package com.cf.carpark.domain.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.io.Serializable;

/**
 * 开闸请求实体
 */
public class OpenDoor implements Serializable {
    @Schema(description = "备注", requiredMode = Schema.RequiredMode.REQUIRED)
    private String remarks;
    @Schema(description = "停车记录")
    private String carParkUseLogId;
    @Schema(description = "通道id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String checkPointId;
    @Schema(description = "开闸原因", requiredMode = Schema.RequiredMode.REQUIRED)
    private String applicationReason;
    @Schema(description = "开闸前缀", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("RedisPreFix")
    private String RedisPreFix;
    @Schema(description = "类型 1-正常放行/2-异常放行", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 1)
    @Max(value = 2)
    private byte type;

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getCarParkUseLogId() {
        return carParkUseLogId;
    }

    public void setCarParkUseLogId(String carParkUseLogId) {
        this.carParkUseLogId = carParkUseLogId;
    }

    public String getCheckPointId() {
        return checkPointId;
    }

    public void setCheckPointId(String checkPointId) {
        this.checkPointId = checkPointId;
    }

    public String getApplicationReason() {
        return applicationReason;
    }

    public void setApplicationReason(String applicationReason) {
        this.applicationReason = applicationReason;
    }

    public String getRedisPreFix() {
        return RedisPreFix;
    }

    public void setRedisPreFix(String redisPreFix) {
        RedisPreFix = redisPreFix;
    }

    public byte getType() {
        return type;
    }

    public void setType(byte type) {
        this.type = type;
    }
}
