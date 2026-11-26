package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkUseLog;
import com.cf.carpark.domain.request.CfCarParkUseLogQuery;
import com.cf.carpark.domain.request.CfCountCarParkUseLogQuery;
import com.cf.carpark.domain.request.CountPayAmountByDutyQuery;
import com.cf.framework.domain.report.CountByDay;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface CfCarParkUseLogMapper extends BaseMapper<CfCarParkUseLog> {

    @Select(value = """
<script>

    select
      cpul.*,cp.name cp_name,cp.free_time cp_free_time
    from cf_car_park_use_log cpul left join cf_car_park cp on(cpul.car_park_id=cp.id)
    <trim prefix="where" prefixOverrides="and|or">
      <if test="numberPlate != null and numberPlates==null">
        and cpul.number_plate = #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="uid != null">
        and cpul.uid = #{uid,jdbcType=VARCHAR}
      </if>
      <if test="numberPlates != null and numberPlate == null">
        and cpul.number_plate in
        <foreach collection="numberPlates" item="number_plate" index="index" open="(" close=")" separator=",">
          #{number_plate}
        </foreach>
      </if>
      <if test="carParkId != null">
        and cpul.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="subscribeTime != null">
        and cpul.subscribe_time = #{subscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="cancelSubscribeTime != null">
        and cpul.cancel_subscribe_time = #{cancelSubscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="minSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ >= ]]> #{minSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ <= ]]> #{maxSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="minCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ >= ]]> #{minCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ <= ]]> #{maxCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="minInTime != null">
        and cpul.in_time <![CDATA[ >= ]]> #{minInTime,jdbcType=BIGINT}
      </if>
      <if test="maxInTime != null">
        and cpul.in_time <![CDATA[ <= ]]> #{maxInTime,jdbcType=BIGINT}
      </if>
      <if test="minOutTime != null">
        and cpul.out_time <![CDATA[ >= ]]> #{minOutTime,jdbcType=BIGINT}
      </if>
      <if test="maxOutTime != null">
        and cpul.out_time <![CDATA[ <= ]]> #{maxOutTime,jdbcType=BIGINT}
      </if>
      <if test="inReleaseType != null">
        and cpul.in_release_type = #{inReleaseType,jdbcType=TINYINT}
      </if>
      <if test="outReleaseType != null">
        and cpul.out_release_type = #{outReleaseType,jdbcType=TINYINT}
      </if>
      <if test="inCheckPointId != null">
        and cpul.in_check_point_id = #{inCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="outCheckPointId != null">
        and cpul.out_check_point_id = #{outCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="minCreateTime != null">
        and cpul.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null">
        and cpul.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="createPosition != null">
        and cpul.create_position = #{createPosition,jdbcType=VARCHAR}
      </if>
      <if test="payTime != null">
        and cpul.pay_time = #{payTime,jdbcType=BIGINT}
      </if>
      <if test="minPayTime != null">
        and cpul.pay_time <![CDATA[ >= ]]> #{minPayTime,jdbcType=BIGINT}
      </if>
      <if test="MaxPayTime != null">
        and cpul.pay_time <![CDATA[ <= ]]> #{MaxPayTime,jdbcType=BIGINT}
      </if>

      <if test="inHandleUid != null">
        and cpul.in_handle_uid <![CDATA[ <= ]]> #{inHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="outHandleUid != null">
        and cpul.out_handle_uid <![CDATA[ <= ]]> #{outHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="countFeeStatus != null">
        and cpul.count_fee_status <![CDATA[ <= ]]> #{countFeeStatus,jdbcType=TINYINT}
      </if>

      <if test="orderBy != null">
        order by ${orderBy}
      </if>
      <if test="page!=null and size!=null">
        limit ${(page-1)*size},${size}
      </if>
    </trim>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkUseLogMapper.ContainCarParkResultMap")

    List<CfCarParkUseLog> selectByQuery(CfCarParkUseLogQuery cfCarParkUseLogQuery);

    @Select(value = """
<script>

    select
    cpul.*,cp.name cp_name,cp.free_time cp_free_time,ord.id ord_id,ord.uid ord_uid,ord.amounts_payable ord_amounts_payable,ord.amount_actually_paid ord_amount_actually_paid,
    ord.refund_amount ord_refund_amount,ord.payment_agency_short_name ord_payment_agency_short_name,ord.score_paid ord_score_paid,ord.coupon_paid ord_coupon_paid,ord.manual_offer ord_manual_offer
    from cf_car_park_use_log cpul left join cf_car_park cp on(cpul.car_park_id=cp.id) left join cf_order ord on(ord.goods_id=cpul.id)
    <trim prefix="where" prefixOverrides="and|or">
      <if test="numberPlate != null and numberPlates==null">
        and cpul.number_plate = #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="uid != null">
        and cpul.uid = #{uid,jdbcType=VARCHAR}
      </if>
      <if test="numberPlates != null and numberPlate == null">
        and cpul.number_plate in
        <foreach collection="numberPlates" item="number_plate" index="index" open="(" close=")" separator=",">
          #{number_plate}
        </foreach>
      </if>
      <if test="carParkId != null">
        and cpul.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="subscribeTime != null">
        and cpul.subscribe_time = #{subscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="cancelSubscribeTime != null">
        and cpul.cancel_subscribe_time = #{cancelSubscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="minSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ >= ]]> #{minSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ <= ]]> #{maxSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="minCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ >= ]]> #{minCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ <= ]]> #{maxCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="minInTime != null">
        and cpul.in_time <![CDATA[ >= ]]> #{minInTime,jdbcType=BIGINT}
      </if>
      <if test="maxInTime != null">
        and cpul.in_time <![CDATA[ <= ]]> #{maxInTime,jdbcType=BIGINT}
      </if>
      <if test="minOutTime != null">
        and cpul.out_time <![CDATA[ >= ]]> #{minOutTime,jdbcType=BIGINT}
      </if>
      <if test="maxOutTime != null">
        and cpul.out_time <![CDATA[ <= ]]> #{maxOutTime,jdbcType=BIGINT}
      </if>
      <if test="inReleaseType != null">
        and cpul.in_release_type = #{inReleaseType,jdbcType=TINYINT}
      </if>
      <if test="outReleaseType != null">
        and cpul.out_release_type = #{outReleaseType,jdbcType=TINYINT}
      </if>
      <if test="inCheckPointId != null">
        and cpul.in_check_point_id = #{inCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="outCheckPointId != null">
        and cpul.out_check_point_id = #{outCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="minCreateTime != null">
        and cpul.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null">
        and cpul.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="createPosition != null">
        and cpul.create_position = #{createPosition,jdbcType=VARCHAR}
      </if>
      <if test="payTime != null">
        and cpul.pay_time = #{payTime,jdbcType=BIGINT}
      </if>
      <if test="minPayTime != null">
        and cpul.pay_time <![CDATA[ >= ]]> #{minPayTime,jdbcType=BIGINT}
      </if>
      <if test="MaxPayTime != null">
        and cpul.pay_time <![CDATA[ <= ]]> #{MaxPayTime,jdbcType=BIGINT}
      </if>

      <if test="inHandleUid != null">
        and cpul.in_handle_uid <![CDATA[ <= ]]> #{inHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="outHandleUid != null">
        and cpul.out_handle_uid <![CDATA[ <= ]]> #{outHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="countFeeStatus != null">
        and cpul.count_fee_status <![CDATA[ <= ]]> #{countFeeStatus,jdbcType=TINYINT}
      </if>

      <if test="orderBy != null">
        order by ${orderBy}
      </if>
      <if test="page!=null and size!=null">
        limit ${(page-1)*size},${size}
      </if>
    </trim>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkUseLogMapper.ContainCarParkResultMap")

    List<CfCarParkUseLog> selectByQueryContainOrder(CfCarParkUseLogQuery cfCarParkUseLogQuery);

    /**
     * 根据条件查询停车记录数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkUseLogMapper.ContainCarParkAndCheckPointResultMap")
    List<CfCarParkUseLog> selectListByCondition(String conditions);

    /**
     * 根据条件查询停车记录数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 统计前N天每天的停车记录数
     * @param cfCountCarParkUseLogQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    (from_unixtime(
    create_time / 1000,
    '%Y-%m-%d'
    )) create_date,sum(1) counts
    FROM
    cf_car_park_use_log
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp(
    DATE_FORMAT(NOW(), '%Y-%m-%d 00:00:00') - INTERVAL #{day,jdbcType=INTEGER} DAY
    ) * 1000 and create_time <![CDATA[ < ]]> unix_timestamp(
    DATE_FORMAT(NOW(), '%Y-%m-%d 00:00:00')
    ) * 1000
    <if test="(countryId!=null or provinceId!=null or stateOrCityId!=null or zoneOrCountyId!=null or townshipId!=null) and carparkId==null">
      and car_park_id IN(
        SELECT id FROM cf_car_park
        <trim prefix="where" prefixOverrides="and|or">
          <if test="countryId!=null and carparkId==null">and country_id=#{countryId,jdbcType=VARCHAR}</if>
          <if test="provinceId!=null and carparkId==null">and province_id=#{provinceId,jdbcType=VARCHAR}</if>
          <if test="stateOrCityId!=null and carparkId==null">and state_or_city_id=#{stateOrCityId,jdbcType=VARCHAR}</if>
          <if test="zoneOrCountyId!=null and carparkId==null">and zone_or_county_id=#{zoneOrCountyId,jdbcType=VARCHAR}</if>
          <if test="townshipId!=null and carparkId==null">and township_id=#{townshipId,jdbcType=VARCHAR}</if>
        </trim>
      )
    </if>
    <if test="carparkId!=null">and car_park_id=#{carparkId,jdbcType=VARCHAR}</if>
    <if test="numberPlate!=null">and number_plate=#{numberPlate,jdbcType=VARCHAR}</if>
    GROUP BY create_date
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkUseLogMapper.CountByDayMap")
    List<CountByDay> limitDaysCountByDay(CfCountCarParkUseLogQuery cfCountCarParkUseLogQuery);

    /**
     * 获取某个年份某个月数的停车数
     * @param cfCountCarParkUseLogQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    ( from_unixtime( create_time / 1000, '%Y-%m-%d' ) ) create_date,
    sum( 1 ) counts
    FROM
    cf_car_park_use_log
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp( DATE_ADD(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S'),interval -day(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S'))+1 day)
    ) * 1000
    AND create_time <![CDATA[ < ]]> unix_timestamp( DATE_FORMAT(last_day(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S')),'%Y-%m-%d %H:%i:%S') + INTERVAL 1 DAY ) * 1000
    <if test="(countryId!=null or provinceId!=null or stateOrCityId!=null or zoneOrCountyId!=null or townshipId!=null) and carparkId==null">
      and car_park_id IN(
        SELECT id FROM cf_car_park
        <trim prefix="where" prefixOverrides="and|or">
          <if test="countryId!=null and carparkId==null">and country_id=#{countryId,jdbcType=VARCHAR}</if>
          <if test="provinceId!=null and carparkId==null">and province_id=#{provinceId,jdbcType=VARCHAR}</if>
          <if test="stateOrCityId!=null and carparkId==null">and state_or_city_id=#{stateOrCityId,jdbcType=VARCHAR}</if>
          <if test="zoneOrCountyId!=null and carparkId==null">and zone_or_county_id=#{zoneOrCountyId,jdbcType=VARCHAR}</if>
          <if test="townshipId!=null and carparkId==null">and township_id=#{townshipId,jdbcType=VARCHAR}</if>
        </trim>
      )
    </if>
    <if test="carparkId!=null">and car_park_id=#{carparkId,jdbcType=VARCHAR}</if>
    <if test="numberPlate!=null">and number_plate=#{numberPlate,jdbcType=VARCHAR}</if>
    GROUP BY
    create_date
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkUseLogMapper.CountByDayMap")
    List<CountByDay> yearMonthCountByDay(CfCountCarParkUseLogQuery cfCountCarParkUseLogQuery);

    /**
     * 获取某个年份每个月份的停车数
     * @param cfCountCarParkUseLogQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    (from_unixtime(
    create_time / 1000,
    '%Y-%m'
    )) create_date,sum(1) counts
    FROM
    cf_car_park_use_log
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp(DATE_FORMAT(#{date,jdbcType=VARCHAR}, '%Y-%m-%d %H:%i:%S')) * 1000
    AND create_time <![CDATA[ <= ]]> unix_timestamp(DATE_FORMAT(#{endDate,jdbcType=VARCHAR}, '%Y-%m-%d %H:%i:%S')) * 1000
    <if test="(countryId!=null or provinceId!=null or stateOrCityId!=null or zoneOrCountyId!=null or townshipId!=null) and carparkId==null">
      and car_park_id IN(
        SELECT id FROM cf_car_park
        <trim prefix="where" prefixOverrides="and|or">
          <if test="countryId!=null and carparkId==null">and country_id=#{countryId,jdbcType=VARCHAR}</if>
          <if test="provinceId!=null and carparkId==null">and province_id=#{provinceId,jdbcType=VARCHAR}</if>
          <if test="stateOrCityId!=null and carparkId==null">and state_or_city_id=#{stateOrCityId,jdbcType=VARCHAR}</if>
          <if test="zoneOrCountyId!=null and carparkId==null">and zone_or_county_id=#{zoneOrCountyId,jdbcType=VARCHAR}</if>
          <if test="townshipId!=null and carparkId==null">and township_id=#{townshipId,jdbcType=VARCHAR}</if>
        </trim>
      )
    </if>
    <if test="carparkId!=null">and car_park_id=#{carparkId,jdbcType=VARCHAR}</if>
    <if test="numberPlate!=null">and number_plate=#{numberPlate,jdbcType=VARCHAR}</if>
    GROUP BY create_date
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkUseLogMapper.CountByDayMap")
    List<CountByDay> yearCountByMonth(CfCountCarParkUseLogQuery cfCountCarParkUseLogQuery);

    /**
     * 统计岗亭值班人员一段时间内各渠道收费情况
     * @param countPayAmountByDutyQuery
     * @return
     */
    @Select(value = """
    select sum(ord.amount_actually_paid) from cf_car_park_use_log cpul left join cf_order ord on(cpul.id=ord.goods_id) where cpul.out_handle_uid = #{handleUid,jdbcType=VARCHAR}
    and cpul.pay_time <![CDATA[ >= ]]> #{minTime,jdbcType=BIGINT} and cpul.pay_time <![CDATA[ <= ]]> #{maxTime,jdbcType=BIGINT} and ord.payment_agency_short_name =
    #{paymentAgencyShortName,jdbcType=VARCHAR}
  
    """)
    BigDecimal countPayAmountByDuty(CountPayAmountByDutyQuery countPayAmountByDutyQuery);

    @Select(value = """
<script>

    select
    count(*)
    from cf_car_park_use_log cpul
    <trim prefix="where" prefixOverrides="and|or">
      <if test="numberPlate != null and numberPlates==null">
        and cpul.number_plate = #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="uid != null">
        and cpul.uid = #{uid,jdbcType=VARCHAR}
      </if>
      <if test="numberPlates != null and numberPlate == null">
        and cpul.number_plate in
        <foreach collection="numberPlates" item="number_plate" index="index" open="(" close=")" separator=",">
          #{number_plate}
        </foreach>
      </if>
      <if test="carParkIds != null">
        and cpul.car_park_id in
        <foreach collection="carParkIds" item="carParkId" index="index" open="(" close=")" separator=",">
          #{carParkId}
        </foreach>
      </if>
      <if test="carParkId != null">
        and cpul.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="subscribeTime != null">
        and cpul.subscribe_time = #{subscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="cancelSubscribeTime != null">
        and cpul.cancel_subscribe_time = #{cancelSubscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="minSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ >= ]]> #{minSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ <= ]]> #{maxSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="minCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ >= ]]> #{minCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ <= ]]> #{maxCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="inTime != null">
        and cpul.in_time = #{inTime,jdbcType=BIGINT}
      </if>
      <if test="minInTime != null">
        and cpul.in_time <![CDATA[ >= ]]> #{minInTime,jdbcType=BIGINT}
      </if>
      <if test="maxInTime != null">
        and cpul.in_time <![CDATA[ <= ]]> #{maxInTime,jdbcType=BIGINT}
      </if>
      <if test="outTime != null">
        and cpul.out_time = #{outTime,jdbcType=BIGINT}
      </if>
      <if test="minOutTime != null">
        and cpul.out_time <![CDATA[ >= ]]> #{minOutTime,jdbcType=BIGINT}
      </if>
      <if test="maxOutTime != null">
        and cpul.out_time <![CDATA[ <= ]]> #{maxOutTime,jdbcType=BIGINT}
      </if>
      <if test="inReleaseType != null">
        and cpul.in_release_type = #{inReleaseType,jdbcType=TINYINT}
      </if>
      <if test="outReleaseType != null">
        and cpul.out_release_type = #{outReleaseType,jdbcType=TINYINT}
      </if>
      <if test="inCheckPointId != null">
        and cpul.in_check_point_id = #{inCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="outCheckPointId != null">
        and cpul.out_check_point_id = #{outCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="minCreateTime != null">
        and cpul.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null">
        and cpul.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="createPosition != null">
        and cpul.create_position = #{createPosition,jdbcType=VARCHAR}
      </if>
      <if test="payTime != null">
        and cpul.pay_time = #{payTime,jdbcType=BIGINT}
      </if>
      <if test="minPayTime != null">
        and cpul.pay_time <![CDATA[ >= ]]> #{minPayTime,jdbcType=BIGINT}
      </if>
      <if test="MaxPayTime != null">
        and cpul.pay_time <![CDATA[ <= ]]> #{MaxPayTime,jdbcType=BIGINT}
      </if>

      <if test="inHandleUid != null">
        and cpul.in_handle_uid <![CDATA[ <= ]]> #{inHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="outHandleUid != null">
        and cpul.out_handle_uid <![CDATA[ <= ]]> #{outHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="countFeeStatus != null">
        and cpul.count_fee_status <![CDATA[ <= ]]> #{countFeeStatus,jdbcType=TINYINT}
      </if>
      <if test="totalTime != null">
        and cpul.out_time <![CDATA[ >= ]]> (#{totalTime,jdbcType=TINYINT} + cpul.in_time)
      </if>
      <if test="orderBy != null">
        order by ${orderBy}
      </if>
      <if test="page!=null and size!=null">
        limit ${(page-1)*size},${size}
      </if>
    </trim>
  
</script>

    """)

    Integer countByQuery(CfCarParkUseLogQuery cfCarParkUseLogQuery);

    /**
     * 统计某个字段
     * @param cfCarParkUseLogQuery
     * @return
     */
    @Select(value = """
<script>

    select sum(${countField}) from cf_car_park_use_log cpul
    <trim prefix="where" prefixOverrides="and|or">
      <if test="numberPlate != null and numberPlates==null">
        and cpul.number_plate = #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="uid != null">
        and cpul.uid = #{uid,jdbcType=VARCHAR}
      </if>
      <if test="numberPlates != null and numberPlate == null">
        and cpul.number_plate in
        <foreach collection="numberPlates" item="number_plate" index="index" open="(" close=")" separator=",">
          #{number_plate}
        </foreach>
      </if>
      <if test="carParkId != null">
        and cpul.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="subscribeTime != null">
        and cpul.subscribe_time = #{subscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="cancelSubscribeTime != null">
        and cpul.cancel_subscribe_time = #{cancelSubscribeTime,jdbcType=VARCHAR}
      </if>
      <if test="minSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ >= ]]> #{minSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxSubscribeTime != null">
        and cpul.subscribeTime <![CDATA[ <= ]]> #{maxSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="minCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ >= ]]> #{minCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="maxCancelSubscribeTime != null">
        and cpul.cancelSubscribeTime <![CDATA[ <= ]]> #{maxCancelSubscribeTime,jdbcType=BIGINT}
      </if>
      <if test="minInTime != null">
        and cpul.in_time <![CDATA[ >= ]]> #{minInTime,jdbcType=BIGINT}
      </if>
      <if test="maxInTime != null">
        and cpul.in_time <![CDATA[ <= ]]> #{maxInTime,jdbcType=BIGINT}
      </if>
      <if test="minOutTime != null">
        and cpul.out_time <![CDATA[ >= ]]> #{minOutTime,jdbcType=BIGINT}
      </if>
      <if test="maxOutTime != null">
        and cpul.out_time <![CDATA[ <= ]]> #{maxOutTime,jdbcType=BIGINT}
      </if>
      <if test="inReleaseType != null">
        and cpul.in_release_type = #{inReleaseType,jdbcType=TINYINT}
      </if>
      <if test="outReleaseType != null">
        and cpul.out_release_type = #{outReleaseType,jdbcType=TINYINT}
      </if>
      <if test="inCheckPointId != null">
        and cpul.in_check_point_id = #{inCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="outCheckPointId != null">
        and cpul.out_check_point_id = #{outCheckPointId,jdbcType=VARCHAR}
      </if>
      <if test="minCreateTime != null">
        and cpul.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null">
        and cpul.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="createPosition != null">
        and cpul.create_position = #{createPosition,jdbcType=VARCHAR}
      </if>
      <if test="payTime != null">
        and cpul.pay_time = #{payTime,jdbcType=BIGINT}
      </if>
      <if test="minPayTime != null">
        and cpul.pay_time <![CDATA[ >= ]]> #{minPayTime,jdbcType=BIGINT}
      </if>
      <if test="MaxPayTime != null">
        and cpul.pay_time <![CDATA[ <= ]]> #{MaxPayTime,jdbcType=BIGINT}
      </if>

      <if test="inHandleUid != null">
        and cpul.in_handle_uid <![CDATA[ <= ]]> #{inHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="outHandleUid != null">
        and cpul.out_handle_uid <![CDATA[ <= ]]> #{outHandleUid,jdbcType=VARCHAR}
      </if>
      <if test="countFeeStatus != null">
        and cpul.count_fee_status <![CDATA[ <= ]]> #{countFeeStatus,jdbcType=TINYINT}
      </if>
    </trim>
  
</script>
    """)
    Long countByField(CfCarParkUseLogQuery cfCarParkUseLogQuery);
}