package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfStaff;
import com.cf.ucenter.request.CfStaffQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfStaffMapper extends BaseMapper<CfStaff> {

    @Select(value = """
<script>

    select stf.*,u.user_name staff_name,u.avatar staff_avatar from cf_staff stf 
    left join cf_user u on(stf.staff_id=u.id)
    <trim prefix="where " prefixOverrides="and" >
      <if test="id != null and id != ''" >
        and stf.id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="employerId != null and employerId != ''" >
        and stf.employer_id=#{employerId,jdbcType=VARCHAR}
      </if>
      <if test="staffId != null and staffId != ''" >
        and stf.staff_id=#{staffId,jdbcType=VARCHAR}
      </if>
      <if test="minCreateTime != null" >
        and stf.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null" >
        and stf.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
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

    @ResultMap("com.cf.ucenter.dao.mapper.CfStaffMapper.ContainNameResultMap")

    List<CfStaff> selectByQuery(CfStaffQuery cfStaffQuery);

    @Select(value = """
<script>

    select stf.*,u.user_name staff_name,u.avatar staff_avatar,case when scl.same_day_coupon_count then scl.same_day_coupon_count else 0.00 end same_day_coupon_count from cf_staff stf
    left join (
     select id,staff_id,sum(denomination) same_day_coupon_count from cf_staff_coupon_log
     where
     create_time <![CDATA[ >= ]]> #{countStartTime,jdbcType=BIGINT} and create_time <![CDATA[ <= ]]> #{countEndTime,jdbcType=BIGINT}
    <if test="employerId != null and employerId != ''" >
     and staff_id in(select id from cf_staff where employer_id = #{employerId,jdbcType=VARCHAR})
    </if>
    group by id
    ) scl on(stf.staff_id=scl.staff_id)
    left join cf_user u on(stf.staff_id=u.id)
    <trim prefix="where " prefixOverrides="and">
      <if test="id != null and id != ''" >
        and stf.id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="employerId != null and employerId != ''" >
        and stf.employer_id=#{employerId,jdbcType=VARCHAR}
      </if>
      <if test="staffId != null and staffId != ''" >
        and stf.staff_id=#{staffId,jdbcType=VARCHAR}
      </if>
      <if test="minCreateTime != null" >
        and stf.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null" >
        and stf.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
    </trim>
    group by stf.id
    <if test="orderBy != null and orderBy != ''" >
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfStaffMapper.ContainNameResultMap")

    List<CfStaff> selectByQueryContainCouponCount(CfStaffQuery cfStaffQuery);
}