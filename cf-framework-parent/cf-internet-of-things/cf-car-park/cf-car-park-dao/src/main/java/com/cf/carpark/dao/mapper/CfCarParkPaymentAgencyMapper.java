package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkPaymentAgency;
import com.cf.carpark.domain.request.CfCarParkPaymentAgencyQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkPaymentAgencyMapper extends BaseMapper<CfCarParkPaymentAgency> {

    @Select(value = """
<script>

    select cppa.*,upa.name upa_name,upa.payment_agency_short_name upa_payment_agency_short_name,pk.name pk_name from cf_car_park_payment_agency cppa
    left join cf_user_payment_agency upa on (upa.id=cppa.user_payment_agency) left join cf_car_park pk on(pk.id=cppa.car_park_id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null and id!=''">
        and cppa.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="carParkId!=null and carParkId!=''">
        and cppa.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="carParkIds!=null and carParkIds!=''">
        and cppa.car_park_id IN (#{carParkIds,jdbcType=VARCHAR})
      </if>
      <if test="userPaymentAgency!=null">
        and cppa.user_payment_agency = #{userPaymentAgency,jdbcType=VARCHAR}
      </if>
    </trim>
    <if test="orderBy!=null and orderBy!=''">
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page!=null and size !=null">
      limit #{page,jdbcType=INTEGER},#{size,jdbcType=INTEGER}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkPaymentAgencyMapper.ContainPaymentAgencyResultMap")

    List<CfCarParkPaymentAgency> selectByQuery(CfCarParkPaymentAgencyQuery cfCarParkPaymentAgencyQuery);
}