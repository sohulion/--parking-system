package com.cf.ad.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

public class CfAdForm implements Serializable {

    @Schema(description = "广告id")
    private String id;
    @Schema(description = "标题", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;
    @Schema(description = "广告副标题")
    private String subtitle;
    @Schema(description = "封面", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cover;
    @Schema(description = "平台(web-网页/wxmp-微信小程序/app-手机应用)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String platform;
    @Schema(description = "素材类型(image-图片/video-视频)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String materialType;
    @Schema(description = "排序序号", requiredMode = Schema.RequiredMode.REQUIRED)
    private Short sortIndex;
    @Schema(description = "资源地址", requiredMode = Schema.RequiredMode.REQUIRED)
    private String sourceAddress;
    @Schema(description = "应用id(例如跳转到某个小程序给其appid)")
    private String appid;
    @Schema(description = "展现次数")
    private Integer showCounts;
    @Schema(description = "点击次数")
    private Integer clickCounts;
    @Schema(description = "开始投放时间")
    private Long startTime;
    @Schema(description = "结束投放日期")
    private Long endTime;
    @Schema(description = "创建时间")
    private Long createTime;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle == null ? null : subtitle.trim();
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType == null ? null : materialType.trim();
    }

    public Short getSortIndex() {
        return sortIndex;
    }

    public void setSortIndex(Short sortIndex) {
        this.sortIndex = sortIndex;
    }

    public String getSourceAddress() {
        return sourceAddress;
    }

    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress == null ? null : sourceAddress.trim();
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid == null ? null : appid.trim();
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

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}