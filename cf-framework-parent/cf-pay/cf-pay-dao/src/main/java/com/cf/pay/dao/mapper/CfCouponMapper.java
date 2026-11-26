package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfCoupon;
import com.cf.pay.domain.request.CfCouponQuery;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface CfCouponMapper extends BaseMapper<CfCoupon> {

    /**
     * 根据条件查询优惠券数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfCouponMapper.BaseResultMap")
    List<CfCoupon> selectListByCondition(String conditions);

    /**
     * 根据条件查询优惠券数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 获取指定店铺指定类型的可用优惠券数据列表
     * @param nowTime
     * @param shopId
     * @param scenes
     * @return
     */
    @Select(value = """
    select cp.id,cp.to_uid,cp.from_uid,cp.scenes,cls.shop_id,cp.goods_id,cp.denomination,cp.threshold_price,cp.effective_time,
       cp.expire_time,cp.status,cp.create_time,cp.use_time,cp.amount_used,cp.coupon_type from cf_coupon cp left join cf_coupon_link_shop cls on(cp.id=cls.coupon_id)
    where cp.status = 1 and cp.goods_id = #{goodsId,jdbcType=VARCHAR} and cp.scenes = #{scenes,jdbcType=TINYINT} and cp.effective_time <![CDATA[ <= ]]> #{nowTime,jdbcType=BIGINT} and cp.expire_time <![CDATA[ > ]]> #{nowTime,jdbcType=BIGINT}
    and cls.shop_id = #{shopId,jdbcType=VARCHAR} order by cp.coupon_type ASC,cp.denomination DESC,cp.create_time ASC
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfCouponMapper.BaseResultMap")
    List<CfCoupon> getAvailableByShopIdAndScenes(@Param("nowTime") Long nowTime, @Param("shopId") String shopId, @Param("scenes") Byte scenes,@Param("goodsId") String goodsId);

    /**
     * 获取指定店铺指定用户的可用优惠券数据列表
     * @param nowTime
     * @param shopId
     * @param scenes
     * @return
     */
    @Select(value = """
    select cp.id,cp.to_uid,cp.from_uid,cp.scenes,cls.shop_id,cp.goods_id,cp.denomination,cp.threshold_price,cp.effective_time,
       cp.expire_time,cp.status,cp.create_time,cp.use_time,cp.amount_used,cp.coupon_type from cf_coupon cp left join cf_coupon_link_shop cls on(cp.id=cls.coupon_id)
    where cp.status = 1and cp.to_uid = #{uid,jdbcType=VARCHAR} and cp.scenes = #{scenes,jdbcType=TINYINT} and cp.effective_time <![CDATA[ <= ]]> #{nowTime,jdbcType=BIGINT} and cp.expire_time <![CDATA[ > ]]> #{nowTime,jdbcType=BIGINT}
    and cls.shop_id = #{shopId,jdbcType=VARCHAR} order by cp.coupon_type ASC,cp.denomination DESC,cp.create_time ASC
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfCouponMapper.BaseResultMap")
    List<CfCoupon> getAvailableByShopIdAndScenesAndUid(@Param("nowTime") Long nowTime, @Param("shopId") String shopId, @Param("scenes") Byte scenes,@Param("uid") String uid);

    /**
     * 获取指定店铺指定用户或车牌号的可用优惠券数据列表
     * @param nowTime
     * @param shopId
     * @param scenes
     * @param uid
     * @param goodsId
     * @return
     */
    @Select(value = """
<script>

    select cp.id,cp.to_uid,cp.from_uid,cp.scenes,cls.shop_id,cp.goods_id,cp.denomination,cp.threshold_price,cp.effective_time,
    cp.expire_time,cp.status,cp.create_time,cp.use_time,cp.amount_used,cp.coupon_type from cf_coupon cp left join cf_coupon_link_shop cls on(cp.id=cls.coupon_id)
    where cp.status = 1
    <if test="uid != null">
      and cp.to_uid = #{uid,jdbcType=VARCHAR}
    </if>
    <if test="goodsId != null">
      and cp.goods_id = #{goodsId,jdbcType=VARCHAR}
    </if>
    and cp.scenes = #{scenes,jdbcType=TINYINT} and cp.effective_time <![CDATA[ <= ]]> #{nowTime,jdbcType=BIGINT} and cp.expire_time <![CDATA[ > ]]> #{nowTime,jdbcType=BIGINT}
    and cls.shop_id = #{shopId,jdbcType=VARCHAR} order by cp.coupon_type ASC,cp.denomination DESC,cp.create_time ASC
  
</script>
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfCouponMapper.BaseResultMap")
    List<CfCoupon> getAvailableByShopIdAndScenesAndUidOrGoodsId(@Param("nowTime") Long nowTime, @Param("shopId") String shopId, @Param("scenes") Byte scenes,@Param("uid") String uid,@Param("goodsId") String goodsId);

    /**
     * 获取指定店铺和绑定车辆人，车牌号的可用优惠券数据列表
     * @param nowTime
     * @param shopId
     * @param scenes
     * @return
     */
    @Select(value = """
    select cp.id,cp.to_uid,cp.from_uid,cp.scenes,cls.shop_id,cp.goods_id,cp.denomination,cp.threshold_price,cp.effective_time,
       cp.expire_time,cp.status,cp.create_time,cp.use_time,cp.amount_used,cp.coupon_type from cf_coupon cp left join cf_coupon_link_shop cls on(cp.id=cls.coupon_id)
    where cp.status = 1 and cp.to_uid in
     (select uid from cf_car_park_car where number_plate = #{goodsId,jdbcType=VARCHAR})
     and cp.scenes = #{scenes,jdbcType=TINYINT} and cp.effective_time <![CDATA[ <= ]]> #{nowTime,jdbcType=BIGINT} and cp.expire_time <![CDATA[ > ]]> #{nowTime,jdbcType=BIGINT}
    and cls.shop_id = #{shopId,jdbcType=VARCHAR} order by cp.coupon_type ASC,cp.denomination DESC,cp.create_time ASC
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfCouponMapper.BaseResultMap")
    List<CfCoupon> getAvailableByShopIdAndScenesAndLinkUids(@Param("nowTime") Long nowTime, @Param("shopId") String shopId, @Param("scenes") Byte scenes,@Param("goodsId") String goodsId);

    /**
     * 根据条件统计对应字段数目
     * @param cfCouponQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT sum(${countField}) FROM `cf_coupon`
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="toUid!=null">
        and to_uid = #{toUid,jdbcType=VARCHAR}
      </if>
      <if test="fromUid!=null">
        and from_uid = #{fromUid,jdbcType=VARCHAR}
      </if>
      <if test="scenes!=null">
        and scenes = #{scenes,jdbcType=TINYINT}
      </if>
      <if test="shopId!=null">
        and shop_id = #{shopId,jdbcType=VARCHAR}
      </if>
      <if test="goodsId!=null">
        and goods_id = #{goodsId,jdbcType=VARCHAR}
      </if>
      <if test="minEffectiveTime!=null">
        and effective_time <![CDATA[ >= ]]> #{minEffectiveTime,jdbcType=BIGINT}
      </if>
      <if test="maxEffectiveTime!=null">
        and effective_time <![CDATA[ <= ]]> #{maxEffectiveTime,jdbcType=BIGINT}
      </if>

      <if test="minExpireTime!=null">
        and expire_time <![CDATA[ >= ]]> #{minExpireTime,jdbcType=BIGINT}
      </if>
      <if test="maxExpireTime!=null">
        and expire_time <![CDATA[ <= ]]> #{maxExpireTime,jdbcType=BIGINT}
      </if>
      <if test="status!=null">
        and status = #{status,jdbcType=TINYINT}
      </if>
      <if test="couponType!=null">
        and coupon_type = #{couponType,jdbcType=TINYINT}
      </if>
    </trim>
    <if test="page!=null and size !=null">
      limit #{page,jdbcType=INTEGER},#{size,jdbcType=INTEGER}
    </if>
  
</script>
    """)
    BigDecimal sumByFieldAndQuery(CfCouponQuery cfCouponQuery);
}