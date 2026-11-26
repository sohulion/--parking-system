package com.cf.ucenter.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

public class CfStaffForm implements Serializable {
    @Schema(description = "员工记录id")
    private String id;
    @Schema(description = "雇主id")
    private String employerId;
    @Schema(description = "员工id")
    private String staffId;
    @Schema(description = "备注")
    private String note;
    @Schema(description = "创建时间")
    private Long createTime;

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

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }
}