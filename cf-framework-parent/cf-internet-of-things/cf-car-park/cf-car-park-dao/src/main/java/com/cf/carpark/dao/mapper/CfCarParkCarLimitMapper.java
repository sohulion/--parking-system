package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkCarLimit;
import com.cf.carpark.domain.request.CfCarParkCarLimitQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkCarLimitMapper extends BaseMapper<CfCarParkCarLimit> {

    @Select(value = """
<script>

    select cpcl.*,cp.name cp_name from cf_car_park_car_limit cpcl left join cf_car_park cp on(cpcl.car_park_id=cp.id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null">
        and cpcl.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="carParkId!=null">
        and cpcl.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="carTypeKey!=null">
        and cpcl.car_type_key = #{carTypeKey,jdbcType=VARCHAR}
      </if>
    </trim>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkCarLimitMapper.ContainCarParkMap")

    List<CfCarParkCarLimit> selectContinCarParkByQuery(CfCarParkCarLimitQuery cfCarParkCarLimitQuery);
}