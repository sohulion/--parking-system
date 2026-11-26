package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkSpecialCar;
import com.cf.carpark.domain.request.CfCarParkSpecialCarQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkSpecialCarMapper extends BaseMapper<CfCarParkSpecialCar> {

    @Select(value = """
<script>

    select cpsc.*,cp.name cp_name from cf_car_park_special_car cpsc left join cf_car_park cp on(cpsc.car_park_id=cp.id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null">
        and cpsc.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="carParkId!=null">
        and cpsc.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="carParkIds!=null">
        and cpsc.car_park_id in
        <foreach item="item" collection="carParkIds" separator="," open="(" close=")" index="">
          #{item,jdbcType=VARCHAR}
        </foreach>
      </if>
      <if test="typeKey!=null">
        and cpsc.type_key = #{typeKey,jdbcType=VARCHAR}
      </if>
      <if test="uid!=null">
        and cpsc.uid = #{uid,jdbcType=VARCHAR}
      </if>
      <if test="numberPlate!=null">
        and cpsc.number_plate like "%"#{numberPlate,jdbcType=VARCHAR}"%"
      </if>
      <if test="phone!=null">
        and cpsc.phone = #{phone,jdbcType=VARCHAR}
      </if>
      <if test="carOwnerName!=null">
        and cpsc.car_owner_name like "%"#{carOwnerName,jdbcType=VARCHAR}"%"
      </if>
      <if test="groupFlag!=null">
        and cpsc.group_flag like "%"#{groupFlag,jdbcType=VARCHAR}"%"
      </if>
      <if test="status!=null">
        and cpsc.status = #{status,jdbcType=VARCHAR}
      </if>
      <if test="minCreateTime != null" >
        and cpsc.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null" >
        and cpsc.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="minStartTime != null" >
        and cpsc.start_time <![CDATA[ >= ]]> #{minStartTime,jdbcType=BIGINT}
      </if>
      <if test="maxStartTime != null" >
        and cpsc.start_time <![CDATA[ <= ]]> #{maxStartTime,jdbcType=BIGINT}
      </if>
      <if test="minEndTime != null" >
        and cpsc.end_time <![CDATA[ >= ]]> #{minEndTime,jdbcType=BIGINT}
      </if>
      <if test="maxEndTime != null" >
        and cpsc.end_time <![CDATA[ <= ]]> #{maxEndTime,jdbcType=BIGINT}
      </if>
      <if test="autoGiveAway!=null">
        and cpsc.auto_giveAway = #{autoGiveAway,jdbcType=VARCHAR}
      </if>
    </trim>
    <if test="orderBy != null" >
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkSpecialCarMapper.ContainCarParkMap")

    List<CfCarParkSpecialCar> selectContinCarParkByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery);

    @Insert(value = """
<script>

    insert into cf_car_park_special_car
    (id,car_park_id,type_key,start_time,end_time,create_time,uid,number_plate,phone,
     remarks,car_owner_name,group_flag,status,remaining_park_time,auto_cleared,auto_give_away_date,
     auto_give_away_amount,auto_give_away_time)
    values
    <foreach collection="list" item="item" index="index" separator=",">
      (#{item.id},#{item.carParkId},#{item.typeKey},#{item.startTime},#{item.endTime},#{item.createTime},
       #{item.uid},#{item.numberPlate},#{item.phone},#{item.remarks},#{item.carOwnerName},#{item.groupFlag},
       #{item.status},#{item.remainingParkTime},#{item.autoCleared},#{item.autoGiveAwayDate},
      #{item.autoGiveAwayAmount},#{item.autoGiveAwayTime})
    </foreach>
  
</script>

    """)

    int batchAdd(List<CfCarParkSpecialCar> cfCarParkSpecialCarList);
}