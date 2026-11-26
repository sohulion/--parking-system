package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkVisit;
import com.cf.carpark.domain.request.CfCarParkVisitQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkVisitMapper extends BaseMapper<CfCarParkVisit> {

    @Select(value = """
<script>

    select cpvt.*,cp.name cp_name,
    fusr.nick_name f_usr_nick_name,fusr.true_name f_usr_true_name,fusr.phone f_usr_phone,
    tusr.nick_name t_usr_nick_name,tusr.true_name t_usr_true_name,tusr.phone t_usr_phone
    from cf_car_park_visit cpvt
    left join cf_car_park cp on(cpvt.car_park_id=cp.id)
    left join cf_user fusr on(cpvt.from_uid=fusr.id)
    left join cf_user tusr on(cpvt.to_uid=tusr.id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null">
        and cpvt.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="plateNumber!=null">
        and cpvt.plate_number = #{plateNumber,jdbcType=VARCHAR}
      </if>
      <if test="carParkId!=null">
        and cpvt.car_park_id = #{carParkId,jdbcType=BIGINT}
      </if>
      <if test="carParkIds != null">
        and cpul.number_plate in
        <foreach collection="carParkIds" item="carParkId" index="index" open="(" close=")" separator=",">
          #{carParkId}
        </foreach>
      </if>
      <if test="fromUid!=null">
        and cpvt.from_uid = #{fromUid,jdbcType=BIGINT}
      </if>
      <if test="toUid!=null">
        and cpvt.to_uid = #{toUid,jdbcType=BIGINT}
      </if>
      <if test="processUid!=null">
        and cpvt.process_uid = #{processUid,jdbcType=BIGINT}
      </if>
      <if test="processStatus!=null">
        and cpvt.process_status = #{processStatus,jdbcType=TINYINT}
      </if>
      <if test="minCreateTime!=null">
        and cpvt.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime!=null">
        and cpvt.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="processTime!=null">
        and cpvt.process_time = #{processTime,jdbcType=BIGINT}
      </if>
      <if test="minProcessTime!=null">
        and cpvt.process_time <![CDATA[ >= ]]> #{minProcessTime,jdbcType=BIGINT}
      </if>
      <if test="maxProcessTime!=null">
        and cpvt.process_time <![CDATA[ <= ]]> #{maxProcessTime,jdbcType=BIGINT}
      </if>
      <if test="visitTime!=null">
        and cpvt.visit_time = #{visitTime,jdbcType=BIGINT}
      </if>
      <if test="minVisitTime!=null">
        and cpvt.visit_time <![CDATA[ >= ]]> #{minVisitTime,jdbcType=BIGINT}
      </if>
      <if test="maxVisitTime!=null">
        and cpvt.visit_time <![CDATA[ <= ]]> #{maxVisitTime,jdbcType=BIGINT}
      </if>
    </trim>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkVisitMapper.ContainMap")

    List<CfCarParkVisit> selectContinByQuery(CfCarParkVisitQuery cfCarParkVisitQuery);
}