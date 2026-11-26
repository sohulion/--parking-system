package com.cf.charging.dao.mapper;



import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.charging.domain.CfChargingStationDeviceLinkUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfChargingStationDeviceLinkUserMapper extends BaseMapper<CfChargingStationDeviceLinkUser> {

    @Select(value = """
    ${value}
  

    """)

    Integer batchAdd(String batchSQL);
}