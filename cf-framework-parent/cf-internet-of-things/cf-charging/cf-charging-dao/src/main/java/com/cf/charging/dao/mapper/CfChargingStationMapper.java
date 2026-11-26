package com.cf.charging.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.charging.domain.CfChargingStation;
import com.cf.charging.domain.request.CfChargingStationQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfChargingStationMapper extends BaseMapper<CfChargingStation> {

    /**
     * 根据条件查询充电站数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.charging.dao.mapper.CfChargingStationMapper.BaseResultMap")
    List<CfChargingStation> selectListByCondition(String conditions);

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
     * 查询附近充电站并返回其距离当前位置的距离(单位米)
     * @param cfChargingStationQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    cst.*,CASE WHEN true THEN (st_distance (point (cst.position_x, cst.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195) END distance
    FROM
    `cf_charging_station` cst
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="distance!=null">
        and (st_distance (point (cst.position_x, cst.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195) <![CDATA[ <= ]]> #{distance,jdbcType=INTEGER}
      </if>
      <if test="stationName!=null">
        and cst.station_name like "%"#{stationName,jdbcType=VARCHAR}"%"
      </if>
      <if test="stationType!=null">
        and cst.station_type = #{stationType,jdbcType=TINYINT}
      </if>
    </trim>
    order by distance asc limit #{page,jdbcType=INTEGER},#{size,jdbcType=INTEGER}
  
</script>
    """)
    @ResultMap("com.cf.charging.dao.mapper.CfChargingStationMapper.ContainDistanceResultMap")
    List<CfChargingStation> selectContalDistanceListByQuery(CfChargingStationQuery cfChargingStationQuery);

    /**
     * 更新部分字段的值
     * @param cfChargingStation
     * @return
     */
    @Update(value = """
<script>

    <if test="usedSlowChargeNumber!=null or usedFastChargeNumber!=null or usedSlowChargeNumber!=null">
      update cf_charging_station
       <set>
        <if test="usedSlowChargeNumber != null">
        used_slow_charge_number = used_slow_charge_number + (#{usedSlowChargeNumber,jdbcType=SMALLINT}),
        </if>
        <if test="usedFastChargeNumber != null">
         used_fast_charge_number = used_fast_charge_number + (#{usedFastChargeNumber,jdbcType=SMALLINT}),
        </if>
        <if test="usedSuperFastChargeNumber != null">
         used_super_fast_charge_number = used_super_fast_charge_number + (#{usedSuperFastChargeNumber,jdbcType=SMALLINT}),
        </if>
       </set>
      where id = #{id,jdbcType=VARCHAR}
    </if>
  
</script>
    """)
    Integer increaseOrreduceFieldValue(CfChargingStation cfChargingStation);
}