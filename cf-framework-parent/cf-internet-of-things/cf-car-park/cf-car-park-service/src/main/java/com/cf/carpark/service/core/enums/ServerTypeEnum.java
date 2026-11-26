package com.cf.carpark.service.core.enums;


/**
 * 协议类型
 *
 * @author gebilaowang
 * @date 2026/11/23 17:34
 */
public enum ServerTypeEnum {
    MQTT("MQTT"),
    WS("WS"),
    ;
    public String TYPE;

    ServerTypeEnum(String type) {
        this.TYPE = type;
    }

}
