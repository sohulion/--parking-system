package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfPaymentAgency;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfPaymentAgencyMapper extends BaseMapper<CfPaymentAgency> {

    /**
     * 获取指定停车场的支付方式(机构)列表
     * @param carParkId
     * @param useScenes
     * @return
     */
    @Select(value = """
    select upa.id,pa.name,pa.short_name,pa.image,pa.sort_index,pa.score_type from
    (select id,payment_agency_short_name from cf_user_payment_agency where id in(
     select user_payment_agency from cf_car_park_payment_agency where car_park_id = #{carParkId,jdbcType=VARCHAR}
     and use_scenes = #{useScenes,jdbcType=VARCHAR}
    )) upa left join cf_payment_agency pa on(upa.payment_agency_short_name=pa.short_name)
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfPaymentAgencyMapper.BaseResultMap")
    public List<CfPaymentAgency> getPaymentAgencyListByCarParkId(@Param("carParkId")String carParkId, @Param("useScenes") String useScenes);

    /**
     * 根据条件查询支付机构数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfPaymentAgencyMapper.BaseResultMap")
    List<CfPaymentAgency> selectListByCondition(String conditions);

    /**
     * 根据条件查询支付机构数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);
}