package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfStaffCouponLog;
import com.cf.pay.domain.request.CfStaffCouponLogQuery;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface CfStaffCouponLogMapper extends BaseMapper<CfStaffCouponLog> {

    @Select(value = """
<script>

    select scl.*,u1.user_name staff_name,u1.avatar staff_avatar,u2.user_name to_uid_name,u2.avatar to_uid_avatar from cf_staff_coupon_log scl
    left join cf_user u1 on(scl.staff_id=u1.id)
    left join cf_user u2 on(scl.to_uid=u2.id)
    <trim prefix="where " prefixOverrides="and" >
      <if test="id != null and id != ''" >
        and scl.id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="couponId != null and couponId != ''" >
        and scl.coupon_id=#{couponId,jdbcType=VARCHAR}
      </if>
      <if test="couponActivityId != null and couponActivityId != ''" >
        and scl.coupon_activity_id=#{couponActivityId,jdbcType=VARCHAR}
      </if>
      <if test="staffId != null and staffId != ''" >
        and scl.staff_id=#{staffId,jdbcType=VARCHAR}
      </if>
      <if test="toUid != null and toUid != ''" >
        and scl.to_uid=#{toUid,jdbcType=VARCHAR}
      </if>
      <if test="couponType != null" >
        and scl.coupon_type=#{couponType,jdbcType=TINYINT}
      </if>
      <if test="minCreateTime != null" >
        and scl.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null" >
        and scl.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
    </trim>
    <if test="orderBy != null and orderBy != ''" >
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.pay.dao.mapper.CfStaffCouponLogMapper.ContainNameResultMap")

    List<CfStaffCouponLog> selectByQuery(CfStaffCouponLogQuery cfStaffCouponLogQuery);

    /**
     * 统计某个用户在指定活动，时间中的发券额度
     * @param cfStaffCouponLogQuery
     * @return
     */
    @Select(value = """
<script>

    select sum(denomination) from cf_staff_coupon_log scl
    <trim prefix="where " prefixOverrides="and" >
      <if test="id != null and id != ''" >
        and scl.id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="couponId != null and couponId != ''" >
        and scl.coupon_id=#{couponId,jdbcType=VARCHAR}
      </if>
      <if test="couponActivityId != null and couponActivityId != ''" >
        and scl.coupon_activity_id=#{couponActivityId,jdbcType=VARCHAR}
      </if>
      <if test="staffId != null and staffId != ''" >
        and scl.staff_id=#{staffId,jdbcType=VARCHAR}
      </if>
      <if test="toUid != null and toUid != ''" >
        and scl.to_uid=#{toUid,jdbcType=VARCHAR}
      </if>
      <if test="couponType != null" >
        and scl.coupon_type=#{couponType,jdbcType=TINYINT}
      </if>
      <if test="minCreateTime != null" >
        and scl.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null" >
        and scl.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
    </trim>
  
</script>
    """)
    BigDecimal countDenominationByQuery(CfStaffCouponLogQuery cfStaffCouponLogQuery);
}