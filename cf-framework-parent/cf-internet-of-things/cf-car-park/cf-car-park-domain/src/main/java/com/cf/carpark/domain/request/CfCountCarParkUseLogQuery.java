package com.cf.carpark.domain.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.List;

public class CfCountCarParkUseLogQuery implements Serializable {
    @Schema(description = "字符串日期")
    private String date;
    @Schema(description = "字符串结束日期")
    private String endDate;
    @Schema(description = "年份")
    private Integer year;
    @Schema(description = "月份")
    private Integer month;
    @Schema(description = "前N天")
    private Integer day;
    @Schema(description = "停车场id")
    private String carparkId;
    @Schema(description = "车牌号")
    private String numberPlate;
    @Schema(description = "国家id")
    private String countryId;
    @Schema(description = "省份id")
    private String provinceId;
    @Schema(description = "州或市id")
    private String stateOrCityId;
    @Schema(description = "区县id")
    private String zoneOrCountyId;
    @Schema(description = "乡镇id")
    private String townshipId;
    @Schema(description = "统计方式(before_day_count_by_day-前N天每天停车数,month_count_by_day-某年月每天停车数,year_count_by_month-某年每月的停车数)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String countType;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public String getCarparkId() {
        return carparkId;
    }

    public void setCarparkId(String carparkId) {
        this.carparkId = carparkId;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }

    public String getCountryId() {
        return countryId;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public String getProvinceId() {
        return provinceId;
    }

    public void setProvinceId(String provinceId) {
        this.provinceId = provinceId;
    }

    public String getStateOrCityId() {
        return stateOrCityId;
    }

    public void setStateOrCityId(String stateOrCityId) {
        this.stateOrCityId = stateOrCityId;
    }

    public String getZoneOrCountyId() {
        return zoneOrCountyId;
    }

    public void setZoneOrCountyId(String zoneOrCountyId) {
        this.zoneOrCountyId = zoneOrCountyId;
    }

    public String getTownshipId() {
        return townshipId;
    }

    public void setTownshipId(String townshipId) {
        this.townshipId = townshipId;
    }

    public String getCountType() {
        return countType;
    }

    public void setCountType(String countType) {
        this.countType = countType;
    }
}