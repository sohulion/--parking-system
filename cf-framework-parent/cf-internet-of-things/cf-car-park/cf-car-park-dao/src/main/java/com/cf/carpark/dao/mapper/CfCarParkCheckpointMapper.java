package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkCheckpoint;
import com.cf.carpark.domain.request.CfCarParkCheckpointQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkCheckpointMapper extends BaseMapper<CfCarParkCheckpoint> {

    /**
     * 查询附近的停车场(可以指定停车场查询)
     * @param cfCarParkCheckpointQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    cpck.*,CASE WHEN true THEN (st_distance (point (cpck.position_x, cpck.position_y),point(#{positionX,jdbcType=DECIMAL},
    #{positionY,jdbcType=DECIMAL}) ) * 111195) END distance,cp.name carpark_name
    FROM
    `cf_car_park_checkpoint` cpck
    LEFT JOIN
    `cf_car_park` cp ON(cp.id=cpck.car_park_id)
    WHERE
    <trim prefixOverrides="and" >
      <if test="distance != null" >
        AND (st_distance (point (cpck.position_x, cpck.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195)
        <![CDATA[ <= ]]> #{distance,jdbcType=INTEGER}
      </if>
      <if test="carParkId != null and carParkId!=''" >
          AND cpck.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="direction != null and direction!=''" >
          AND cpck.direction = #{direction,jdbcType=VARCHAR}
      </if>
    </trim>
    order by distance asc limit #{page,jdbcType=INTEGER},#{size,jdbcType=INTEGER}
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkCheckpointMapper.ContainCarParkNameResultMap")
    List<CfCarParkCheckpoint> selectNearbyCheckPoint(CfCarParkCheckpointQuery cfCarParkCheckpointQuery);

    /**
     * 根据Query条件进行原生sql查询
     * @param cfCarParkCheckpointQuery
     * @return
     */
    @Select(value = """
<script>

    select cpck.*,u.user_name from cf_car_park_checkpoint cpck left join cf_user u on(cpck.duty_uid=u.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="carParkId!=null and carParkId!=''">
        and cpck.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="floor!=null and floor!=''">
        and cpck.floor = #{floor,jdbcType=TINYINT}
      </if>
      <if test="mode!=null and mode!=''">
        and cpck.mode = #{mode,jdbcType=TINYINT}
      </if>
      <if test="status!=null and status!=''">
        and cpck.status = #{status,jdbcType=TINYINT}
      </if>
      <if test="dutyUid!=null and dutyUid!=''">
        and cpck.duty_uid = #{dutyUid,jdbcType=VARCHAR}
      </if>
      <if test="direction!=null and direction!=''">
        and cpck.direction = #{direction,jdbcType=VARCHAR}
      </if>
    </trim>
    <if test="page!=null and size!=null">
      limit #{page,jdbcType=INTEGER},#{size,jdbcType=INTEGER}
    </if>
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkCheckpointMapper.ContainCarParkNameResultMap")
    List<CfCarParkCheckpoint> selectByQuery(CfCarParkCheckpointQuery cfCarParkCheckpointQuery);
}