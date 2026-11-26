package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfCouponActivity;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface CfCouponActivityMapper extends BaseMapper<CfCouponActivity> {


    /**
     * 根据条件查询优惠券活动数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfCouponActivityMapper.BaseResultMap")
    List<CfCouponActivity> selectListByCondition(String conditions);

    /**
     * 根据条件查询优惠券活动数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 更显优惠券活动的已发行量
     * @param id
     * @param changeValue
     * @return
     */
    @Update(value = """
    update cf_coupon_activity set issued_quota = issued_quota+(#{changeValue,jdbcType=DECIMAL}) where id = #{id,jdbcType=VARCHAR}
  
    """)
    Integer updateIssuedQuotaById(@Param("id") String id, @Param("changeValue") BigDecimal changeValue);

    /**
     * 更新自动发送余额
     * @param id
     * @param changeValue
     * @return
     */
    @Update(value = """
    update cf_coupon_activity set auto_give_away_overage_quota = auto_give_away_overage_quota+(#{changeValue,jdbcType=DECIMAL}) where id = #{id,jdbcType=VARCHAR}
  
    """)
    Integer updateAutoGiveAwayOverageQuotaById(@Param("id") String id, @Param("changeValue") BigDecimal changeValue);

    /**
     * 更新次数券余额
     * @param id
     * @param changeValue
     * @return
     */
    @Update(value = """
    update cf_coupon_activity set remaining_times = remaining_times+(#{changeValue,jdbcType=DECIMAL}) where id = #{id,jdbcType=VARCHAR}
  
    """)
    Integer updateRemainingTimesById(@Param("id") String id, @Param("changeValue") BigDecimal changeValue);

    /**
     * 更新时长券余额
     * @param id
     * @param changeValue
     * @return
     */
    @Update(value = """
    update cf_coupon_activity set remaining_time = remaining_time+(#{changeValue,jdbcType=DECIMAL}) where id = #{id,jdbcType=VARCHAR}
  
    """)
    Integer updateRemainingTimeById(@Param("id") String id, @Param("changeValue") BigDecimal changeValue);

    /**
     * 检查车辆是否还在停车场中
     * @param numberPlate
     * @return
     */
    @Select(value = """
    select count(*) from cf_car_park_use_log where pay_time = 0 and number_plate = #{numberPlate,jdbcType=VARCHAR}
  
    """)
    Integer checkCarIsInPark(String numberPlate);
}