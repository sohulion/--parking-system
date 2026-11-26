package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfStaffCouponSetting;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfStaffCouponSettingMapper extends BaseMapper<CfStaffCouponSetting> {

    @Insert(value = """
<script>

    insert into cf_staff_coupon_setting
    (id,same_day_quota,staff_id,coupon_activity_id,coupon_type)
    values
    <foreach collection="list" item="item" index="index" separator=",">
      (#{item.id},#{item.sameDayQuota},#{item.staffId},#{item.couponActivityId},#{item.couponType})
    </foreach>
  
</script>

    """)

    int batchAdd(List<CfStaffCouponSetting> cfStaffCouponSettingList);
}