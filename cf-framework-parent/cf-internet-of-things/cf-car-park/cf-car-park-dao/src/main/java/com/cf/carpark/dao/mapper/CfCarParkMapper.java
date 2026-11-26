package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarPark;
import com.cf.carpark.domain.CfCarParkFinanceReport;
import com.cf.carpark.domain.request.CfCarParkQuery;
import com.cf.carpark.domain.request.CfCarParkUseLogQuery;
import com.cf.pay.domain.request.CfOrderQuery;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface CfCarParkMapper extends BaseMapper<CfCarPark> {

    /**
     * 根据条件查询停车场数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkMapper.ContainCheckPointCountsResultMap")
    List<CfCarPark> selectListByCondition(String conditions);

    /**
     * 根据条件查询停车场数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 查询附近停车场并返回其距离当前位置的距离(单位米)
     * @param positionX
     * @param positionY
     * @param page
     * @param limit
     * @return
     */
    @Select(value = """
    SELECT
    cp.*,CASE WHEN true THEN (st_distance (point (cp.position_x, cp.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195) END distance
    FROM
    `cf_car_park` cp
    WHERE
    (st_distance (point (cp.position_x, cp.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195)
    <![CDATA[ <= ]]> 10000 order by distance asc limit #{page,jdbcType=INTEGER},#{limit,jdbcType=INTEGER}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkMapper.ContainDistanceResultMap")
    List<CfCarPark> selectNearbyDatas(@Param("positionX") BigDecimal positionX, @Param("positionY") BigDecimal positionY, @Param("page") Integer page,
                                      @Param("limit") Integer limit, @Param("currentHourTime") Long currentHourTime, @Param("currentTimeStamp") Long currentTimeStamp);

    @Select(value = """
<script>

    SELECT
    cp.*,CASE WHEN true THEN (st_distance (point (cp.position_x, cp.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195) END distance
    FROM
    `cf_car_park` cp
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and cp.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="distance!=null">
        and (st_distance (point (cp.position_x, cp.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195) <![CDATA[ <= ]]> #{distance,jdbcType=INTEGER}
      </if>
      <if test="name!=null">
        and cp.name like "%"#{name,jdbcType=VARCHAR}"%"
      </if>
      <if test="minAdvanceSubscribeTime!=null">
        and cp.min_advance_subscribe_time <![CDATA[ >= ]]> #{minAdvanceSubscribeTime,jdbcType=BIGINT}
      </if>
    </trim>
    order by distance asc limit #{page,jdbcType=INTEGER},#{size,jdbcType=INTEGER}
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkMapper.ContainDistanceResultMap")

    List<CfCarPark> selectContalDistanceListByQuery(CfCarParkQuery cfCarParkQuery);

    /**
     * 根据传入的经纬度(计算距离)和优惠券id查询该优惠券可用的停车场列表
     * @param positionX
     * @param positionY
     * @param couponId
     * @return
     */
    @Select(value = """
    SELECT
      cp.*,CASE WHEN true THEN (st_distance (point (cp.position_x, cp.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195) END distance
    FROM
      `cf_car_park` cp
    WHERE
        cp.id IN(select shop_id from cf_coupon_link_shop where coupon_id = #{couponId,jdbcType=VARCHAR}) order by distance asc
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkMapper.ContainDistanceResultMap")
    List<CfCarPark> selectContainDistanceListByCouponId(@Param("positionX") BigDecimal positionX, @Param("positionY") BigDecimal positionY, @Param("couponId") String couponId);

    @Select(value = """
    select * from cf_car_park where id in(select car_park_id from cf_car_park_link_user where uid = #{uid,jdbcType=VARCHAR}) limit ${(page-1)*size},${size}
  

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkMapper.BaseResultMap")

    List<CfCarPark> getListByLinkerUser(@Param("uid") String uid,@Param("page")  Integer page,@Param("size")  Integer size);

    /**
     * 获取停车场报表
     * @param cfOrderQuery
     * @return
     */
    @Select(value = """
<script>

    select
    sum(${countField})
    from
    cf_order
    <trim prefix="where" prefixOverrides="and">
      <if test="shopIds!=null">
        and shop_id in
        <foreach item="item" collection="shopIds" separator="," open="(" close=")" index="">
          #{item,jdbcType=VARCHAR}
        </foreach>
      </if>
      <if test="shopId!=null and shopId!=''">
        and shop_id=#{shopId,jdbcType=VARCHAR}
      </if>
      <if test="minPayTime!=null">
        and pay_time <![CDATA[ >= ]]> #{minPayTime,jdbcType=BIGINT}
      </if>
      <if test="maxPayTime!=null">
        and pay_time <![CDATA[ < ]]> #{maxPayTime,jdbcType=BIGINT}
      </if>

      <if test="minCreateTime!=null">
        and create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime!=null">
        and create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="minUpdateTime!=null">
        and update_time <![CDATA[ >= ]]> #{minUpdateTime,jdbcType=BIGINT}
      </if>
      <if test="maxUpdateTime!=null">
        and update_time <![CDATA[ <= ]]> #{maxUpdateTime,jdbcType=BIGINT}
      </if>

      <if test="paymentAgencyShortName!=null">
        and payment_agency_short_name = #{paymentAgencyShortName,jdbcType=VARCHAR}
      </if>
      <if test="goodsType!=null">
        and goods_type = #{goodsType,jdbcType=TINYINT}
      </if>
    </trim>
  
</script>
    """)
    Double getCarParkFinanceReport(CfOrderQuery cfOrderQuery);

    /**
     * 更新已用车位数
     * @param carParkId 停车场id
     * @param changeValue   改变的值
     * @return
     */
    @Update(value = """
    update cf_car_park set used_parking_space_number = used_parking_space_number+(#{changeValue,jdbcType=INTEGER}) where id = #{carParkId,jdbcType=VARCHAR}
  
    """)
    Integer updateUsedParkingSpaceNumber(@Param("carParkId") String carParkId,@Param("changeValue")  Integer changeValue);

    /**
     * 统计停车场的某些字段
     * @param cfCarParkQuery
     * @return
     */
    @Select(value = """
    select sum(${countField}) from cf_car_park
  
    """)
    Long countByField(CfCarParkQuery cfCarParkQuery);
}