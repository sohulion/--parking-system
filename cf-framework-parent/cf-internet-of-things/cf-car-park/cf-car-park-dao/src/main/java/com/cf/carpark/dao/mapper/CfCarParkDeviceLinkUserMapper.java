package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkDeviceLinkUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkDeviceLinkUserMapper extends BaseMapper<CfCarParkDeviceLinkUser> {

    @Select(value = """
    ${value}
  

    """)

    Integer batchAdd(String batchSQL);
}