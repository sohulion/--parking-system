package com.cf.ucenter.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

@TableName("cf_subscribe_message_template")
public class CfSubscribeMessageTemplate implements Serializable {
    @TableId(value = "id", type = IdType.INPUT)
    private Long id;

    private String appid;

    private String messageScenes;

    private String templateId;

    private String templateContents;

    private String templateNotes;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid == null ? null : appid.trim();
    }

    public String getMessageScenes() {
        return messageScenes;
    }

    public void setMessageScenes(String messageScenes) {
        this.messageScenes = messageScenes == null ? null : messageScenes.trim();
    }

    public String getTemplateId() {
        return templateId;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId == null ? null : templateId.trim();
    }

    public String getTemplateContents() {
        return templateContents;
    }

    public void setTemplateContents(String templateContents) {
        this.templateContents = templateContents == null ? null : templateContents.trim();
    }

    public String getTemplateNotes() {
        return templateNotes;
    }

    public void setTemplateNotes(String templateNotes) {
        this.templateNotes = templateNotes == null ? null : templateNotes.trim();
    }
}