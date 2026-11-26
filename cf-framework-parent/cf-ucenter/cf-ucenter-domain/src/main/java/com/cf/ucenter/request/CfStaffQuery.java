package com.cf.ucenter.request;

import com.cf.framework.utils.DateUtil;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

public class CfStaffQuery implements Serializable {

    @Schema(description = "员工记录id")
    private String id;
    @Schema(description = "雇主id")
    private String employerId;
    @Schema(description = "员工id")
    private String staffId;
    @Schema(description = "创建时间>=")
    private Long minCreateTime;
    @Schema(description = "创建时间<=")
    private Long maxCreateTime;
    @Schema(description = "页码", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer page;
    @Schema(description = "每页请求数", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer size;
    @Schema(description = "排序字段")
    private String orderBy;
    @Schema(description = "统计发券量开始时间(默认当天凌晨开始)")
    private Long countStartTime;
    @Schema(description = "统计发券量结束时间(默认当天晚上24点)")
    private Long countEndTime;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getEmployerId() {
        return employerId;
    }

    public void setEmployerId(String employerId) {
        this.employerId = employerId == null ? null : employerId.trim();
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId == null ? null : staffId.trim();
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public Long getMinCreateTime() {
        return minCreateTime;
    }

    public void setMinCreateTime(Long minCreateTime) {
        this.minCreateTime = minCreateTime;
    }

    public Long getMaxCreateTime() {
        return maxCreateTime;
    }

    public void setMaxCreateTime(Long maxCreateTime) {
        this.maxCreateTime = maxCreateTime;
    }

    public Long getCountStartTime() {
        return countStartTime;
    }

    public void setCountStartTime(Long countStartTime) {
        this.countStartTime = countStartTime;
    }

    public Long getCountEndTime() {
        return countEndTime;
    }

    public void setCountEndTime(Long countEndTime) {
        this.countEndTime = countEndTime;
    }
}