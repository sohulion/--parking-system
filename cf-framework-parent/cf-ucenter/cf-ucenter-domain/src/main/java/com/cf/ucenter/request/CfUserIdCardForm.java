package com.cf.ucenter.request;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class CfUserIdCardForm implements Serializable {

    private Long id;
    @Schema(description = "", example = "无需提供，系统会自动维护")
    private String uid;
    @Schema(description = "", example = "用户姓名", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min=2, max=20, message = "用户姓名长度2-20位数")
    private String userName;
    @Schema(description = "", example = "性别0-女/1-男/2-未知", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 0, message = "性别最小值0")
    @Max(value = 2, message = "性别最大值2")
    private Byte sex;
    @Schema(description = "", example = "民族", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nationality;
    @Schema(description = "", example = "出生日期-年，请提供例如 2022的数字", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 1940, message = "年龄最小值1940年")
    @Max(value = 2050, message = "年龄最大值2050年")
    private Short birthdayYear;
    @Schema(description = "", example = "出生日期-月，请提供1-12的数字", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 1, message = "年龄月份最小值1月")
    @Max(value = 12, message = "年龄月份最大值12月")
    private Byte birthdayMonth;
    @Schema(description = "", example = "出生日期-日，请提供1-31的数字", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 1, message = "年龄日份最小值1号")
    @Max(value = 31, message = "年龄日份最大值31号")
    private Byte birthdayDay;
    @Schema(description = "", example = "地址", requiredMode = Schema.RequiredMode.REQUIRED)
    private String address;
    @Schema(description = "", example = "身份证号", requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min=16, max=20, message = "身份证号长度16-20位数")
    private String identityNumber;
    @Schema(description = "", example = "签发机关", requiredMode = Schema.RequiredMode.REQUIRED)
    private String issuingAuthority;
    @Schema(description = "", example = "证件生效时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long startTime;
    @Schema(description = "", example = "证件到期时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long endTime;
    @Schema(description = "", example = "身份证正反面图片，请用英文逗号隔开，例如 111.jpg,222.jpg")
    private String images;
    @Schema(description = "", example = "审核状态(0-待审核/1-已审核)", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 0, message = "性别最小值0")
    @Max(value = 1, message = "性别最大值1")
    private Byte checkStatus;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid == null ? null : uid.trim();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? null : userName.trim();
    }

    public Byte getSex() {
        return sex;
    }

    public void setSex(Byte sex) {
        this.sex = sex;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality == null ? null : nationality.trim();
    }

    public Short getBirthdayYear() {
        return birthdayYear;
    }

    public void setBirthdayYear(Short birthdayYear) {
        this.birthdayYear = birthdayYear;
    }

    public Byte getBirthdayMonth() {
        return birthdayMonth;
    }

    public void setBirthdayMonth(Byte birthdayMonth) {
        this.birthdayMonth = birthdayMonth;
    }

    public Byte getBirthdayDay() {
        return birthdayDay;
    }

    public void setBirthdayDay(Byte birthdayDay) {
        this.birthdayDay = birthdayDay;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public void setIdentityNumber(String identityNumber) {
        this.identityNumber = identityNumber == null ? null : identityNumber.trim();
    }

    public String getIssuingAuthority() {
        return issuingAuthority;
    }

    public void setIssuingAuthority(String issuingAuthority) {
        this.issuingAuthority = issuingAuthority == null ? null : issuingAuthority.trim();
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

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images == null ? null : images.trim();
    }

    public Byte getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Byte checkStatus) {
        this.checkStatus = checkStatus;
    }
}