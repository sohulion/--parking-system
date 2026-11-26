package com.cf.carpark.device.camera.ZhenShi;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 *
 * @ClassName Result
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
public class Result {
    PlateResult PlateResult;

    @JsonProperty("PlateResult")
    public com.cf.carpark.device.camera.ZhenShi.PlateResult getPlateResult() {
        return PlateResult;
    }

    public void setPlateResult(com.cf.carpark.device.camera.ZhenShi.PlateResult plateResult) {
        PlateResult = plateResult;
    }
}
