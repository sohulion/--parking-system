package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkWhitelistIssuedLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkWhitelistIssuedLogMapper extends BaseMapper<CfCarParkWhitelistIssuedLog> {

    @Insert(value = """
<script>

    insert into cf_car_park_whitelist_issued_log
    (id,device_sn,number_plate,issued_time)
    values
    <foreach collection="list" item="item" index="index" separator=",">
      (#{item.id},#{item.deviceSn},#{item.numberPlate},#{item.issuedTime})
    </foreach>
  
</script>

    """)

    int batchAdd(List<CfCarParkWhitelistIssuedLog> cfCarParkWhitelistIssuedLogList);
}