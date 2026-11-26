package com.cf.ucenter.request;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 本实体主要是针对第三方系统想通过微信用户体系来与本系统做用户体系互通
 */
public class CfWxUserForm implements Serializable {

    @Schema(description = "签名类型（请传入 HMACSHA256 或 MD5 ）")
    private String signType;
    @Schema(description = "请求数据校验签名(参考微信签名，特别注意：参与校验的数据 key和value 自己要转为字符串类型再进行签名)")
    private String dataSign;
    @Schema(description = "微信用户unionid", requiredMode = Schema.RequiredMode.REQUIRED)
    private String unionid;
    @Schema(description = "本提系统提供给第三方平台调用的密钥", requiredMode = Schema.RequiredMode.REQUIRED)
    private String token;
    @Schema(description = "用户id(本系统会随机生成)")
    private String id;
    @Schema(description = "用户名(本系统会随机生成)")
    private String userName;
    @Schema(description = "用户密码(提供则录入，否则本系统随机生成)")
    private String password;
    @Schema(description = "用户头像(提供则录入，否则本系统随机生成)")
    private String avatar;
    @Schema(description = "用户类型(默认0)")
    private Integer type;
    @Schema(description = "用户昵称(提供则录入，否则本系统随机生成)")
    private String nickName;
    @Schema(description = "用户真实姓名(提供则录入，否则本系统随机生成)")
    private String trueName;
    @Schema(description = "用户出生日期时间戳(单位毫秒)")
    private Long birthday;
    @Schema(description = "用户性别(默认0，0-保密/1-男/2-女)")
    private Integer sex;
    @Schema(description = "用户个性签名(提供则录入，否则本系统随机生成)")
    private String sign;
    @Schema(description = "创建时间(本系统会自动采用当前时间戳)")
    private Long createTime;
    @Schema(description = "用户手机号(提供则录入，否则本系统默认为空)")
    @Pattern(regexp = "^(1[3-9])[0-9]{9}$", message = "手机号不合法")
    private String phone;
    @Schema(description = "用户邮箱(提供则录入，否则本系统默认为空)")
    private String email;
    @Schema(description = "变动积分值(范围1-10000)")
    @Min(value = 0, message = "积分变动值最小值必须>=0")
    @Max(value = 10000, message = "积分变动值最大值必须小于10000")
    private BigDecimal score;
    @Schema(description = "积分操作类型(-1表示减积分操作,0表示将传入的值将直接为该用户账户积分余额,1表示增加积分操作)")
    @Min(value = -1, message = "操作类型最小值必须>=-1")
    @Max(value = 1, message = "操作类型最大值必须<=1")
    private Byte scoreAction;
    @Schema(description = "积分类型，默认为common_use通用积分")
    private String scoreType;

    @Schema(description = "平台(wx_mp-微信小程序/wx_wb-微信公众号/wx_app-微信app/toutiao-今日头条)", requiredMode = Schema.RequiredMode.REQUIRED)
    @Pattern(regexp = "[wx_mp|wx_wb|wx_app|toutiao]", message = "平台(wx_mp-微信小程序/wx_wb-微信公众号/wx_app-微信app/toutiao-今日头条)")
    private String platform;

    @Schema(description = "优惠券面额")
    @Min(value = 0, message = "优惠券面额最小值为0")
    private BigDecimal couponDenomination;

    @Schema(description = "优惠券类型(1-次数券/2-金额券/3-时长券)")
    @Pattern(regexp = "^[1-3]$", message = "优惠券类型(1-次数券/2-金额券/3-时长券)")
    private Byte couponType;

    @Schema(description = "优惠券使用场景(0-通用/1-停车场/2-传统商城)")
    @Pattern(regexp = "^[0-9]{1}$", message = "优惠券使用场景(0-通用/1-停车场/2-传统商城)")
    private Byte couponScenes;

    @Schema(description = "停车场id串/店铺id串")
    @Pattern(regexp = "^([\\,]{0,1}[a-zA-Z0-9_\\.\\*\\s]{1,}[\\,]{0,1}){0,1}$", message = "提供停车场id串/店铺id串格式不合法")
    private String shopIds;

    @Schema(description = "优惠券生效时间(开始时间,单位毫秒)")
    @Min(value = 0, message = "优惠券生效时间最小值为0")
    private Long effectiveTime;

    @Schema(description = "优惠券失效时间(结束时间,单位毫秒)")
    @Min(value = 0, message = "优惠券失效时间最小值为0")
    private Long expireTime;

    @Schema(description = "账单")
    private OrderForm orderForm;

    @Schema(description = "应用appid（例如小程序appid）", requiredMode = Schema.RequiredMode.REQUIRED)
    private String appId;

    private static final long serialVersionUID = 1L;

    public String getUnionid() {
        return unionid;
    }

    public void setUnionid(String unionid) {
        this.unionid = unionid;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? null : userName.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password == null ? null : password.trim();
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? null : avatar.trim();
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName == null ? null : nickName.trim();
    }

    public String getTrueName() {
        return trueName;
    }

    public void setTrueName(String trueName) {
        this.trueName = trueName == null ? null : trueName.trim();
    }

    public Long getBirthday() {
        return birthday;
    }

    public void setBirthday(Long birthday) {
        this.birthday = birthday;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign == null ? null : sign.trim();
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public Byte getScoreAction() {
        return scoreAction;
    }

    public void setScoreAction(Byte scoreAction) {
        this.scoreAction = scoreAction;
    }

    public String getScoreType() {
        return scoreType;
    }

    public void setScoreType(String scoreType) {
        this.scoreType = scoreType;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public BigDecimal getCouponDenomination() {
        return couponDenomination;
    }

    public void setCouponDenomination(BigDecimal couponDenomination) {
        this.couponDenomination = couponDenomination;
    }

    public Byte getCouponType() {
        return couponType;
    }

    public void setCouponType(Byte couponType) {
        this.couponType = couponType;
    }

    public Byte getCouponScenes() {
        return couponScenes;
    }

    public void setCouponScenes(Byte couponScenes) {
        this.couponScenes = couponScenes;
    }

    public String getShopIds() {
        return shopIds;
    }

    public void setShopIds(String shopIds) {
        this.shopIds = shopIds;
    }

    public Long getEffectiveTime() {
        return effectiveTime;
    }

    public void setEffectiveTime(Long effectiveTime) {
        this.effectiveTime = effectiveTime;
    }

    public Long getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(Long expireTime) {
        this.expireTime = expireTime;
    }

    public OrderForm getOrderForm() {
        return orderForm;
    }

    public void setOrderForm(OrderForm orderForm) {
        this.orderForm = orderForm;
    }

    public String getSignType() {
        return signType;
    }

    public void setSignType(String signType) {
        this.signType = signType;
    }

    public String getDataSign() {
        return dataSign;
    }

    public void setDataSign(String dataSign) {
        this.dataSign = dataSign;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }
}