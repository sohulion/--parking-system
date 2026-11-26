package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkPackageLog;
import com.cf.carpark.domain.request.CfCarParkPackageLogQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkPackageLogMapper extends BaseMapper<CfCarParkPackageLog> {

    @Select(value = """
<script>

    select
    cppl.*,cp1.name before_car_park_name,cp2.name after_car_park_name,cpt1.name before_type_key_name,cpt2.name after_type_key_name,u.user_name handle_user_name
    from cf_car_park_package_log cppl
    left join cf_car_park cp1 on(cppl.before_car_park_id=cp1.id)
    left join cf_car_park cp2 on(cppl.after_car_park_id=cp2.id)
    left join cf_car_park_car_type cpt1 on(cppl.before_type_key=cpt1.flag_key)
    left join cf_car_park_car_type cpt2 on(cppl.after_type_key=cpt2.flag_key)
    left join cf_user u on(cppl.handle_uid=u.id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null">
        and cppl.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="packageId!=null">
        and cppl.package_id = #{packageId,jdbcType=VARCHAR}
      </if>
      <if test="minActionTime != null" >
        and cppl.action_time <![CDATA[ >= ]]> #{minActionTime,jdbcType=BIGINT}
      </if>
      <if test="maxActionTime != null" >
        and cppl.action_time <![CDATA[ <= ]]> #{maxActionTime,jdbcType=BIGINT}
      </if>
    </trim>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkPackageLogMapper.MixResultMap")

    List<CfCarParkPackageLog> selectByQuery(CfCarParkPackageLogQuery cfCarParkPackageLogQuery);
}