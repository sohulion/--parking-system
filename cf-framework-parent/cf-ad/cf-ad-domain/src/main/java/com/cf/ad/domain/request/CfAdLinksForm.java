package com.cf.ad.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.List;

public class CfAdLinksForm implements Serializable {
    private String id;
    @Schema(description = "广告id")
    private String adId;
    @Schema(description = "场景(carpark-bind-car 车牌绑定页面/carpark-order 停车账单结算页面/pay-success 支付成功页面)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String scenes;
    @Schema(description = "平台(web-网页/wxmp-微信小程序/app-手机应用)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String platform;
    @Schema(description = "载体id")
    private String carrierId;
    @Schema(description = "排序")
    private Short sortIndex;
    @Schema(description = "开始投放时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long startTime;
    @Schema(description = "结束投放时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long endTime;
    @Schema(description = "展示次数")
    private Integer showCounts;
    @Schema(description = "点击次数")
    private Integer clickCounts;
    @Schema(description = "创建时间")
    private Long createTime;
    @Schema(description = "载体id串(例如商店或者停车场 多个id请用英文逗号隔开)")
    private List<String> carrierIds;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getAdId() {
        return adId;
    }

    public void setAdId(String adId) {
        this.adId = adId == null ? null : adId.trim();
    }

    public String getScenes() {
        return scenes;
    }

    public void setScenes(String scenes) {
        this.scenes = scenes == null ? null : scenes.trim();
    }

    public Short getSortIndex() {
        return sortIndex;
    }

    public void setSortIndex(Short sortIndex) {
        this.sortIndex = sortIndex;
    }

    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }

    public Integer getShowCounts() {
        return showCounts;
    }

    public void setShowCounts(Integer showCounts) {
        this.showCounts = showCounts;
    }

    public Integer getClickCounts() {
        return clickCounts;
    }

    public void setClickCounts(Integer clickCounts) {
        this.clickCounts = clickCounts;
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public List<String> getCarrierIds() {
        return carrierIds;
    }

    public void setCarrierIds(List<String> carrierIds) {
        this.carrierIds = carrierIds;
    }
}