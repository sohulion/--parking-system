package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkReleaseLog;
import com.cf.framework.domain.report.CountByKeyAndValue;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkReleaseLogMapper extends BaseMapper<CfCarParkReleaseLog> {

    /**
     * 根据条件查询放行记录数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkReleaseLogMapper.ContainCarParkAndCheckPointResultMap")
    List<CfCarParkReleaseLog> selectListByCondition(String conditions);

    /**
     * 根据条件查询放行记录数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 更新(值为null的字段会被忽略掉)
     * @param record
     * @return
     */
    @Update(value = """
<script>

    update cf_car_park_release_log
    set
    <trim suffixOverrides=",">
      <if test="carparkId != null" >
        carpark_id = #{carparkId,jdbcType=VARCHAR},
      </if>
      <if test="carparkUseLogId != null" >
        carpark_use_log_id = #{carparkUseLogId,jdbcType=VARCHAR},
      </if>
      <if test="numberPlate != null" >
        number_plate = #{numberPlate,jdbcType=VARCHAR},
      </if>
      <if test="uid != null" >
        uid = #{uid,jdbcType=VARCHAR},
      </if>
      <if test="deviceSerialNumber != null" >
        device_serial_number = #{deviceSerialNumber,jdbcType=VARCHAR},
      </if>
      <if test="applicationTime != null" >
        application_time = #{applicationTime,jdbcType=BIGINT},
      </if>
      <if test="applicationReason != null" >
        application_reason = #{applicationReason,jdbcType=VARCHAR},
      </if>
      <if test="executionTime != null" >
        execution_time = #{executionTime,jdbcType=BIGINT},
      </if>
      <if test="status != null" >
        status = #{status,jdbcType=TINYINT}
      </if>
      <if test="type != null" >
        type = #{type,jdbcType=TINYINT}
      </if>
    </trim>
    where id = #{id,jdbcType=VARCHAR}
  
</script>
    """)
    Integer updateByQuery(CfCarParkReleaseLog record);

    /**
     * 统计N天前的放行次数，并按倒序排序
     * @param day
     * @return
     */
    @Select(value = """
<script>

    select sum(1) counts,cp.name from cf_car_park_release_log cprl left join cf_car_park cp on(cprl.carpark_id=cp.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="carParkIds!=null">
        and cprl.carpark_id in
        <foreach item="item" collection="carParkIds" separator="," open="(" close=")" index="">
          #{item,jdbcType=VARCHAR}
        </foreach>
      </if>
      <if test="day!=null">
        and cprl.execution_time >= unix_timestamp( DATE_FORMAT(NOW(), '%Y-%m-%d 00:00:00') - INTERVAL #{day,jdbcType=INTEGER} DAY ) * 1000
      </if>
      and cprl.type=2 and name is not null
    </trim>
    group by cprl.carpark_id order by counts desc
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkReleaseLogMapper.CountAndOrderResultMap")
    List<CountByKeyAndValue> countAndOrder(@Param("day") Integer day, @Param("carParkIds") List<String> carParkIds);
}