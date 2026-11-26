package com.cf.charging.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.charging.domain.CfChargingUseLog;
import com.cf.charging.domain.request.CfChargingUseLogQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfChargingUseLogMapper extends BaseMapper<CfChargingUseLog> {

    /**
     * 根据query条件进行查询(会联表查询停电站信息)
     * @param cfChargingUseLogQuery
     * @return
     */
    @Select(value = """
<script>

    select cul.*,cs.station_name cs_station_name from cf_charging_use_log cul left join cf_charging_station cs on (cul.charging_station_id=cs.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and cul.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="chargingStationId!=null">
        and cul.charging_station_id = #{chargingStationId,jdbcType=VARCHAR}
      </if>
      <if test="chargingDeviceId!=null">
        and cul.charging_device_id = #{chargingDeviceId,jdbcType=VARCHAR}
      </if>
      <if test="chargingPort!=null">
        and cul.charging_port = #{chargingPort,jdbcType=VARCHAR}
      </if>
      <if test="startTime!=null">
        and cul.start_time = #{startTime,jdbcType=BIGINT}
      </if>
      <if test="minStartTime!=null">
        and cul.start_time <![CDATA[ >= ]]> #{minStartTime,jdbcType=BIGINT}
      </if>
      <if test="maxStartTime!=null">
        and cul.start_time <![CDATA[ <= ]]> #{maxStartTime,jdbcType=BIGINT}
      </if>
      <if test="endTime!=null">
        and cul.end_time = #{endTime,jdbcType=BIGINT}
      </if>
      <if test="minEndTime!=null">
        and cul.end_time <![CDATA[ >= ]]> #{minEndTime,jdbcType=BIGINT}
      </if>
      <if test="maxEndTime!=null">
        and cul.end_time <![CDATA[ <= ]]> #{maxEndTime,jdbcType=BIGINT}
      </if>
      <if test="uid!=null">
        and cul.uid = #{uid,jdbcType=VARCHAR}
      </if>
      <if test="chargingStatus!=null">
        and cul.charging_status = #{chargingStatus,jdbcType=TINYINT}
      </if>
      <if test="chargingType!=null">
        and cul.charging_type = #{chargingType,jdbcType=TINYINT}
      </if>
    </trim>
    <if test="orderBy!=null">
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>
    """)
    @ResultMap("com.cf.charging.dao.mapper.CfChargingUseLogMapper.ContainStationResultMap")
    List<CfChargingUseLog> selectListByQuery(CfChargingUseLogQuery cfChargingUseLogQuery);

    /**
     * 根据条件查询充电记录数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.charging.dao.mapper.CfChargingUseLogMapper.ContainStationResultMap")
    List<CfChargingUseLog> selectListByCondition(String conditions);

    /**
     * 根据条件查询充电记录数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);
}