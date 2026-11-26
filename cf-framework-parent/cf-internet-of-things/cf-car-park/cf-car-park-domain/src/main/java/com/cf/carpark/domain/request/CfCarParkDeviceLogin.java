package com.cf.carpark.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

public class CfCarParkDeviceLogin implements Serializable {

    @Schema(description = "用户名", requiredMode = Schema.RequiredMode.REQUIRED)
    private String username;
    @Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
    @Schema(description = "设备序列号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String sn;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }
}
