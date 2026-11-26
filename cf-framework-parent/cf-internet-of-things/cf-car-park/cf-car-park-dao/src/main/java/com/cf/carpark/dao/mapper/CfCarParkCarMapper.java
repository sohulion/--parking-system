package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkCar;
import com.cf.carpark.domain.request.CfCarParkCarQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkCarMapper extends BaseMapper<CfCarParkCar> {

    /**
     * 根据条件查询用户车辆数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkCarMapper.ContainNameResultMap")
    List<CfCarParkCar> selectListByCondition(String conditions);

    /**
     * 根据条件查询用户车辆数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 查询某个用户的车辆数
     * @param uid
     * @return
     */
    @Select(value = """
    select count(*) from cf_car_park_car where uid = #{uid,jdbcType=VARCHAR}
  
    """)
    Integer getCountsByUid(String uid);

    /**
     * 根据条件查询(自定义原生sql)
     * @param cfCarParkCarQuery
     * @return
     */
    @Select(value = """
<script>

    select cpc.*,(select count(*) from cf_car_park_package cpp where cpp.number_plate=cpc.number_plate) package_counts from cf_car_park_car cpc
    <trim prefix="where " prefixOverrides="and" suffixOverrides="," >
      <if test="id != null and id != ''" >
        cpc.id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="numberPlate != null and numberPlate != ''" >
        cpc.number_plate=#{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="uid != null and uid != ''" >
        cpc.uid=#{uid,jdbcType=VARCHAR}
      </if>
      <if test="status != null" >
        cpc.status=#{status,jdbcType=TINYINT}
      </if>
    </trim>
    <if test="orderBy != null and orderBy != ''" >
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkCarMapper.ContainNameResultMap")
    List<CfCarParkCar> selectByQuery(CfCarParkCarQuery cfCarParkCarQuery);
}