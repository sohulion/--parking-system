package com.cf.logistics.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.logistics.domain.CfLogisticsTask;
import com.cf.logistics.domain.request.CfLogisticsTaskQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfLogisticsTaskMapper extends BaseMapper<CfLogisticsTask> {

    @Select(value = """
<script>

    select lgshts.*,lgsh.storehouse_name lgsh_storehouse_name,lgft.factory_name lgft_factory_name from cf_logistics_task lgshts
    left join cf_logistics_storehouse lgsh on (lgshts.logistics_storehouse_id=lgsh.id)
    left join cf_logistics_factory lgft on (lgshts.factory_id=lgft.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and lgshts.id = #{id,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehouseId!=null">
        and lgshts.logistics_storehouse_id = #{logisticsStorehouseId,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehouseIds!=null">
        and lgshts.logistics_storehouse_id in
        <foreach item="item" collection="logisticsStorehouseIds" separator="," open="(" close=")" index="">
          #{item,jdbcType=BIGINT}
        </foreach>
      </if>
      <if test="pid!=null">
        and lgshts.pid = #{pid,jdbcType=BIGINT}
      </if>
      <if test="cargoType!=null">
        and lgshts.cargo_type = #{cargoType,jdbcType=VARCHAR}
      </if>
      <if test="carType!=null">
        and lgshts.car_type = #{carType,jdbcType=VARCHAR}
      </if>
      <if test="createTime!=null">
        and lgshts.create_time = #{createTime,jdbcType=BIGINT}
      </if>
      <if test="minCreateTime!=null">
        and lgshts.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxStartTime!=null">
        and lgshts.create_time <![CDATA[ <= ]]> #{maxStartTime,jdbcType=BIGINT}
      </if>
      <if test="startTime!=null">
        and lgshts.start_time = #{startTime,jdbcType=BIGINT}
      </if>
      <if test="minStartTime!=null">
        and lgshts.start_time <![CDATA[ >= ]]> #{minStartTime,jdbcType=BIGINT}
      </if>
      <if test="maxStartTime!=null">
        and lgshts.start_time <![CDATA[ <= ]]> #{maxStartTime,jdbcType=BIGINT}
      </if>
      <if test="endTime!=null">
        and lgshts.end_time = #{endTime,jdbcType=BIGINT}
      </if>
      <if test="minEndTime!=null">
        and lgshts.end_time <![CDATA[ >= ]]> #{minEndTime,jdbcType=BIGINT}
      </if>
      <if test="maxEndTime!=null">
        and lgshts.end_time <![CDATA[ <= ]]> #{maxEndTime,jdbcType=BIGINT}
      </if>
      <if test="editerUid!=null">
        and lgshts.editer_uid = #{editerUid,jdbcType=VARCHAR}
      </if>
      <if test="taskStatus!=null">
        and lgshts.task_status = #{taskStatus,jdbcType=TINYINT}
      </if>
      <if test="taskType!=null">
        and lgshts.task_type = #{taskType,jdbcType=TINYINT}
      </if>
      <if test="waybillNumber!=null">
        and lgshts.waybill_number = #{waybillNumber,jdbcType=VARCHAR}
      </if>
      <if test="emergencyLevel!=null">
        and lgshts.emergency_level = #{emergencyLevel,jdbcType=TINYINT}
      </if>
    </trim>
    <if test="orderBy!=null">
      order by ${orderBy}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsTaskMapper.ContainLogisticsStorehouseResultMap")

    List<CfLogisticsTask> selectListByQuery(CfLogisticsTaskQuery cfLogisticsTaskQuery);

    @Update(value = """
    update cf_logistics_task set reserved_vehicles = reserved_vehicles+(#{changeValue,jdbcType=SMALLINT}) where id = #{id,jdbcType=VARCHAR}
  

    """)

    Integer updateReservedVehicles(@Param("id") Long id, @Param("changeValue") short changeValue);
}
