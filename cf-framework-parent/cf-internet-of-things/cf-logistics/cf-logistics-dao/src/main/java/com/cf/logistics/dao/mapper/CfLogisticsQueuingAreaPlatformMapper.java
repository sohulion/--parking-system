package com.cf.logistics.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.logistics.domain.CfLogisticsQueuingAreaPlatform;
import com.cf.logistics.domain.request.CfLogisticsQueuingAreaPlatformQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfLogisticsQueuingAreaPlatformMapper extends BaseMapper<CfLogisticsQueuingAreaPlatform> {

    @Select(value = """
<script>

    select lqap.*,lgsh.storehouse_name lgsh_storehouse_name,lgshpf.platform_name lgshpf_platform_name from cf_logistics_queuing_area_platform lqap
    left join cf_logistics_storehouse lgsh on(lqap.logistics_storehouse_id=lgsh.id)
    left join cf_logistics_storehouse_platform lgshpf on(lqap.logistics_storehouse_platform_id=lgshpf.id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null">
        and lqap.id = #{id,jdbcType=BIGINT}
      </if>
      <if test="queuingAreaId!=null">
        and lqap.queuing_area_id = #{queuingAreaId,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehouseId!=null">
        and lqap.logistics_storehouse_id = #{logisticsStorehouseId,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehousePlatformId!=null">
        and lqap.logistics_storehouse_platform_id = #{logisticsStorehousePlatformId,jdbcType=BIGINT}
      </if>
    </trim>
    <if test="orderBy!=null and orderBy!=''">
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsQueuingAreaPlatformMapper.LeftJoinResultMap")

    List<CfLogisticsQueuingAreaPlatform> selectByQuery(CfLogisticsQueuingAreaPlatformQuery cfLogisticsQueuingAreaPlatformQuery);
}