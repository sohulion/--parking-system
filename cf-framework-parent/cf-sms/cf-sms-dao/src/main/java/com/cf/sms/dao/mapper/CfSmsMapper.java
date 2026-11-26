package com.cf.sms.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.sms.domain.CfSms;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfSmsMapper extends BaseMapper<CfSms> {

    @Select(value = """
    select * from cf_sms where phone = #{phone,jdbcType=VARCHAR} and type = #{type,jdbcType=INTEGER} order by expire_time desc limit 1
  

    """)

    @ResultMap("com.cf.sms.dao.mapper.CfSmsMapper.BaseResultMap")

    List<CfSms> getLastSendLog(@Param("phone")String phone,@Param("type") Integer type);

    @Select(value = """
    select * from cf_sms where phone = #{phone,jdbcType=VARCHAR} and code = #{code,jdbcType=VARCHAR}
    and type = #{type,jdbcType=INTEGER} and status = 0 and create_time > #{create_time,jdbcType=BIGINT}
  

    """)

    @ResultMap("com.cf.sms.dao.mapper.CfSmsMapper.BaseResultMap")

    List<CfSms> getLastValidSmsCode(@Param("phone") String phone,@Param("code") String code,
                                      @Param("type") Integer type,@Param("create_time") Long createTime);

    @Update(value = """
    update cf_sms set status = 1 where phone = #{phone,jdbcType=VARCHAR} and code = #{code,jdbcType=VARCHAR}
    and type = #{type,jdbcType=INTEGER} and status = 0 and expire_time > #{currentTime,jdbcType=BIGINT}
  

    """)

    int updateLastValidSmsCodeStatus(@Param("phone") String phone,@Param("code") String code,
                                     @Param("type") Integer type,@Param("currentTime") Long currentTime);
}