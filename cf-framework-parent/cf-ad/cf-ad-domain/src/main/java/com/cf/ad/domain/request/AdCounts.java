package com.cf.ad.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

/**
 * 广告统计
 */
public class AdCounts implements Serializable {
    @Schema(description = "广告关联id/广告id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String id;
    @Schema(description = "统计字段", requiredMode = Schema.RequiredMode.REQUIRED)
    private String field;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }
}
