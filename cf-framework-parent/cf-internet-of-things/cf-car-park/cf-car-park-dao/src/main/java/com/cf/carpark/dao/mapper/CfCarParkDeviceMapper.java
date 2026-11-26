package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkDevice;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkDeviceMapper extends BaseMapper<CfCarParkDevice> {

    /**
     * 根据条件查询停车场硬件数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkDeviceMapper.MixResultMap")
    List<CfCarParkDevice> selectListByCondition(String conditions);

    /**
     * 根据条件查询停车场硬件数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);
}