package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfUserPaymentAgency;
import com.cf.pay.domain.CarParkPaymentAgency;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfUserPaymentAgencyMapper extends BaseMapper<CfUserPaymentAgency> {

    /**
     * 根据条件查询用户支付账户数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfUserPaymentAgencyMapper.BaseResultMap")
    List<CfUserPaymentAgency> selectListByCondition(String conditions);

    /**
     * 根据条件查询用户支付账户数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 根据停车场id和支付机构简称查询支付数据(联停车支付相关表)
     * @param carParkId
     * @param paymentAgencyShortName
     * @return
     */
    @Select(value = """
    select * from cf_user_payment_agency where id in
    (select user_payment_agency from cf_car_park_payment_agency where car_park_id = #{carParkId,jdbcType=VARCHAR})
    and payment_agency_short_name = #{paymentAgencyShortName,jdbcType=VARCHAR}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfUserPaymentAgencyMapper.BaseResultMap")
    List<CfUserPaymentAgency> selectListByCarParkIdAndPaymentAgencyShortName(@Param("carParkId") String carParkId, @Param("paymentAgencyShortName") String paymentAgencyShortName);

    /**
     * 根据停车场和支付场景获取停车场的支付数据
     * @param carParkId
     * @return
     */
    @Select(value = """
    select cppa.* from cf_car_park_payment_agency cppa left join cf_user_payment_agency upa on (upa.id=cppa.user_payment_agency)
    where cppa.car_park_id = #{carParkId,jdbcType=VARCHAR} and upa.use_scenes = #{useScenes,jdbcType=VARCHAR}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfUserPaymentAgencyMapper.CarParkPaymentAgencyMap")
    List<CarParkPaymentAgency> findCarParkPaymentAgencyByCarParkIdAndScenes(@Param("carParkId") String carParkId, @Param("useScenes") String useScenes);
}