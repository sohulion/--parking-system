package com.cf.logistics.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.logistics.domain.CfLogisticsQueuingArea;
import com.cf.logistics.domain.request.CfLogisticsQueuingAreaQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfLogisticsQueuingAreaMapper extends BaseMapper<CfLogisticsQueuingArea> {

    /**
     * 根据Query返回数据，会返回工厂信息
     * @param cfLogisticsQueuingAreaQuery
     * @return
     */
    @Select(value = """
<script>

    select lgqa.*,lgft.factory_name lgft_factory_name
    from cf_logistics_queuing_area lgqa
    left join cf_logistics_factory lgft on(lgqa.factory_id=lgft.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and lgqa.id = #{id,jdbcType=BIGINT}
      </if>
      <if test="factoryId!=null">
        and lgqa.factory_id = #{factoryId,jdbcType=BIGINT}
      </if>
      <if test="groupFlag!=null">
        and lgqa.group_flag = #{groupFlag,jdbcType=VARCHAR}
      </if>
      <if test="areaName!=null">
        and lgqa.area_name like "%"#{areaName,jdbcType=VARCHAR}"%"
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
    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsQueuingAreaMapper.ContainFactoryResultMap")
    List<CfLogisticsQueuingArea> selectListByQuery(CfLogisticsQueuingAreaQuery cfLogisticsQueuingAreaQuery);
}