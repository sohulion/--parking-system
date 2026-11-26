package com.cf.carpark.device.camera.HuaXia;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 华夏下发白名单数据实体
 */

@Getter
@Setter
@Schema(description = "华夏白名单下发表单实体")
public class HuaXiaWhitelistData implements Serializable {

    @Schema(description = "车牌号")
    private String plateNum;

    @Schema(description = "名单类型(W：表示白名单；B：表示黑名单。)")
    private String type;

    @Schema(description = "开始时间格式：年/月/日 时:分:秒")
    private String startTime;

    @Schema(description = "结束时间格式：年/月/日 时:分:秒")
    private String endTime;

}
