package com.cf.ucenter.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.math.BigDecimal;

public class OrderForm implements Serializable {

    @Schema(description = "账单id")
    private String id;
    @Schema(description = "用户id")
    private String uid;
    @Schema(description = "商品名称")
    private String goodsName;
    @Schema(description = "商品id")
    private String goodsId;
    @Schema(description = "商品图片")
    private String goodsImage;
    @Schema(description = "商品类型(1-停车/2-充值或提现/3-商城/4-转账或收款/5-停车套餐/6-车位预订/7-优惠券活动充值/8-新能源充电)")
    private Byte goodsType;
    @Schema(description = "店铺id")
    private String shopId;
    @Schema(description = "应付金额")
    private BigDecimal amountsPayable;
    @Schema(description = "实付金额")
    private BigDecimal amountActuallyPaid;
    @Schema(description = "退款金额")
    private BigDecimal refundAmount;
    @Schema(description = "优惠券id")
    private String couponId;
    @Schema(description = "状态(0-待支付/1-已支付/2-已发货/3-已取消/4-一退款中/5-已退款/6-退货中/7-已退货/8-交易成功/9-售后中/10-售后已结束)")
    private Byte status;
    @Schema(description = "创建时间")
    private Long createTime;
    @Schema(description = "更新时间")
    private Long updateTime;
    @Schema(description = "支付时间")
    private Long payTime;
    @Schema(description = "退款时间")
    private Long refundTime;
    @Schema(description = "取消时间")
    private Long cancelTime;
    @Schema(description = "支付机构")
    private String paymentAgencyShortName;
    @Schema(description = "支付账号id")
    private String userPaymentAgencyId;
    @Schema(description = "第三方账单id")
    private String thirdPartyOrderId;
    @Schema(description = "作用对象(例如给手机1888**充值花费，改字段为1888**)")
    private String effectObject;
    @Schema(description = "积分抵扣额度")
    private BigDecimal scorePaid;
    @Schema(description = "积分标识符")
    private String scoreKeyFlag;
    @Schema(description = "优惠券抵扣金额")
    private BigDecimal couponPaid;
    @Schema(description = "积分抵扣金额")
    private BigDecimal scoreMoney;
    @Schema(description = "退款原因")
    private String RefundReason;
    @Schema(description = "手动设置的优惠金额")
    private BigDecimal manualOffer;
    @Schema(description = "手动设置优惠金额时间")
    private Long manualOfferSetTime;
    @Schema(description = "购买数量")
    private Integer purchaseQuantity;
    @Schema(description = "操作员")
    private String handleUid;
    @Schema(description = "代收店铺id")
    private String collectionShopId;
    @Schema(description = "代收账单id")
    private String collectionOrderId;
    @Schema(description = "收到金额")
    private BigDecimal collectionAmount;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public String getGoodsImage() {
        return goodsImage;
    }

    public void setGoodsImage(String goodsImage) {
        this.goodsImage = goodsImage;
    }

    public Byte getGoodsType() {
        return goodsType;
    }

    public void setGoodsType(Byte goodsType) {
        this.goodsType = goodsType;
    }

    public String getShopId() {
        return shopId;
    }

    public void setShopId(String shopId) {
        this.shopId = shopId;
    }

    public BigDecimal getAmountsPayable() {
        return amountsPayable;
    }

    public void setAmountsPayable(BigDecimal amountsPayable) {
        this.amountsPayable = amountsPayable;
    }

    public BigDecimal getAmountActuallyPaid() {
        return amountActuallyPaid;
    }

    public void setAmountActuallyPaid(BigDecimal amountActuallyPaid) {
        this.amountActuallyPaid = amountActuallyPaid;
    }

    public BigDecimal getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(BigDecimal refundAmount) {
        this.refundAmount = refundAmount;
    }

    public String getCouponId() {
        return couponId;
    }

    public void setCouponId(String couponId) {
        this.couponId = couponId;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public Long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
    }

    public Long getPayTime() {
        return payTime;
    }

    public void setPayTime(Long payTime) {
        this.payTime = payTime;
    }

    public Long getRefundTime() {
        return refundTime;
    }

    public void setRefundTime(Long refundTime) {
        this.refundTime = refundTime;
    }

    public Long getCancelTime() {
        return cancelTime;
    }

    public void setCancelTime(Long cancelTime) {
        this.cancelTime = cancelTime;
    }

    public String getPaymentAgencyShortName() {
        return paymentAgencyShortName;
    }

    public void setPaymentAgencyShortName(String paymentAgencyShortName) {
        this.paymentAgencyShortName = paymentAgencyShortName;
    }

    public String getUserPaymentAgencyId() {
        return userPaymentAgencyId;
    }

    public void setUserPaymentAgencyId(String userPaymentAgencyId) {
        this.userPaymentAgencyId = userPaymentAgencyId;
    }

    public String getThirdPartyOrderId() {
        return thirdPartyOrderId;
    }

    public void setThirdPartyOrderId(String thirdPartyOrderId) {
        this.thirdPartyOrderId = thirdPartyOrderId;
    }

    public String getEffectObject() {
        return effectObject;
    }

    public void setEffectObject(String effectObject) {
        this.effectObject = effectObject;
    }

    public BigDecimal getScorePaid() {
        return scorePaid;
    }

    public void setScorePaid(BigDecimal scorePaid) {
        this.scorePaid = scorePaid;
    }

    public String getScoreKeyFlag() {
        return scoreKeyFlag;
    }

    public void setScoreKeyFlag(String scoreKeyFlag) {
        this.scoreKeyFlag = scoreKeyFlag;
    }

    public BigDecimal getCouponPaid() {
        return couponPaid;
    }

    public void setCouponPaid(BigDecimal couponPaid) {
        this.couponPaid = couponPaid;
    }

    public BigDecimal getScoreMoney() {
        return scoreMoney;
    }

    public void setScoreMoney(BigDecimal scoreMoney) {
        this.scoreMoney = scoreMoney;
    }

    public String getRefundReason() {
        return RefundReason;
    }

    public void setRefundReason(String refundReason) {
        RefundReason = refundReason;
    }

    public BigDecimal getManualOffer() {
        return manualOffer;
    }

    public void setManualOffer(BigDecimal manualOffer) {
        this.manualOffer = manualOffer;
    }

    public Long getManualOfferSetTime() {
        return manualOfferSetTime;
    }

    public void setManualOfferSetTime(Long manualOfferSetTime) {
        this.manualOfferSetTime = manualOfferSetTime;
    }

    public Integer getPurchaseQuantity() {
        return purchaseQuantity;
    }

    public void setPurchaseQuantity(Integer purchaseQuantity) {
        this.purchaseQuantity = purchaseQuantity;
    }

    public String getHandleUid() {
        return handleUid;
    }

    public void setHandleUid(String handleUid) {
        this.handleUid = handleUid;
    }

    public String getCollectionShopId() {
        return collectionShopId;
    }

    public void setCollectionShopId(String collectionShopId) {
        this.collectionShopId = collectionShopId;
    }

    public String getCollectionOrderId() {
        return collectionOrderId;
    }

    public void setCollectionOrderId(String collectionOrderId) {
        this.collectionOrderId = collectionOrderId;
    }

    public BigDecimal getCollectionAmount() {
        return collectionAmount;
    }

    public void setCollectionAmount(BigDecimal collectionAmount) {
        this.collectionAmount = collectionAmount;
    }
}
