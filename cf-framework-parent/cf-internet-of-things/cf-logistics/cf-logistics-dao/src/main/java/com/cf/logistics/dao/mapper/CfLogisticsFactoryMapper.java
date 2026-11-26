package com.cf.logistics.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.logistics.domain.CfLogisticsFactory;
import com.cf.logistics.domain.request.CfLogisticsFactoryQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfLogisticsFactoryMapper extends BaseMapper<CfLogisticsFactory> {

    /**
     * 获取附近的物流工厂
     * @param cfLogisticsFactoryQuery
     * @return
     */
    @Select(value = """
    SELECT
      lgft.*
    FROM
      `cf_logistics_factory` lgft
    WHERE
        (st_distance (point (lgft.position_x, lgft.position_y),point(#{positionX,jdbcType=DECIMAL},#{positionY,jdbcType=DECIMAL}) ) * 111195)
     <![CDATA[ <= ]]> lgft.sign_in_range
  
    """)
    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsFactoryMapper.BaseResultMap")
    List<CfLogisticsFactory> selectNearLogisticsFactory(CfLogisticsFactoryQuery cfLogisticsFactoryQuery);
}