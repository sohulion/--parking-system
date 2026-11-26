package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfCouponActivityLinkShop;
import com.cf.pay.domain.request.CfCouponActivityLinkShopQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCouponActivityLinkShopMapper extends BaseMapper<CfCouponActivityLinkShop> {

    @Select(value = """
<script>

    select cals.*,sc.${shopNameField} shop_name from cf_coupon_activity_link_shop cals
    left join ${tableName} sc on(sc.id=cals.shop_id)
    <trim prefix="where " prefixOverrides="and" >
      <if test="id != null" >
        and cals.id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="couponActivityId != null" >
        and cals.coupon_activity_id=#{couponActivityId,jdbcType=VARCHAR}
      </if>
      <if test="shopId != null" >
        and cals.shop_id=#{shopId,jdbcType=VARCHAR}
      </if>
      <if test="scene != null" >
        and cals.scene=#{scene,jdbcType=VARCHAR}
      </if>
      <if test="mainShop != null" >
        and cals.main_shop=#{mainShop,jdbcType=TINYINT}
      </if>
      <if test="requireUsing != null" >
        and cals.require_using=#{requireUsing,jdbcType=TINYINT}
      </if>
    </trim>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.pay.dao.mapper.CfCouponActivityLinkShopMapper.ContainNameResultMap")

    List<CfCouponActivityLinkShop> selectByQuery(CfCouponActivityLinkShopQuery cfCouponActivityLinkShopQuery);
}