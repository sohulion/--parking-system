package com.cf.logistics.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.logistics.domain.CfLogisticsStorehouse;
import com.cf.logistics.domain.request.CfLogisticsStorehouseQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfLogisticsStorehouseMapper extends BaseMapper<CfLogisticsStorehouse> {

    /**
     * 获取附近的物流仓库
     * @param cfLogisticsStorehouseQuery
     * @return
     */
    @Select(value = """
    SELECT
    lgsh.*
    FROM
    `cf_logistics_storehouse` lgsh
    WHERE
     (st_distance (point (lgsh.position_x, lgsh.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195)
     <![CDATA[ <= ]]> 300
  
    """)
    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsStorehouseMapper.BaseResultMap")
    List<CfLogisticsStorehouse> selectNearLogisticsStorehouse(CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery);

    /**
     * 根据Query条件查询仓库数据，会联表查询工厂数据
     * @param cfLogisticsStorehouseQuery
     * @return
     */
    @Select(value = """
<script>

    select lgsh.*,lgft.factory_name lgft_factory_name from cf_logistics_storehouse lgsh
    left join cf_logistics_factory lgft on (lgsh.factory_id=lgft.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and lgsh.id = #{id,jdbcType=BIGINT}
      </if>
      <if test="ids != null">
        and lgsh.id in
        <foreach collection="ids" item="storehouseId" index="index" open="(" close=")" separator=",">
          #{storehouseId}
        </foreach>
      </if>
      <if test="factoryId!=null">
        and lgsh.factory_id = #{factoryId,jdbcType=BIGINT}
      </if>

      <if test="storehouseName!=null">
        and lgsh.storehouse_name like "%"#{storehouseName,jdbcType=VARCHAR}"%"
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
    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsStorehouseMapper.ContainFactoryResultMap")
    List<CfLogisticsStorehouse> selectListByQuery(CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery);
}