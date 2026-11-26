package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkLinkUser;
import com.cf.carpark.domain.request.CfCarParkLinkUserQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkLinkUserMapper extends BaseMapper<CfCarParkLinkUser> {

    /**
     * 根据query条件原始sql查询
     * @param cfCarParkLinkUserQuery
     * @return
     */
    @Select(value = """
<script>

    select cplku.*,u.user_name u_user_name,u.true_name u_true_name,u.phone u_phone,u.email u_email,pk.name pk_name from cf_car_park_link_user cplku
    left join cf_user u on (u.id=cplku.uid) left join cf_car_park pk on(pk.id=cplku.car_park_id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null and id!=''">
        and cplku.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="carParkId!=null and carParkId!=''">
        and cplku.car_park_id = #{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="uid!=null and uid!=''">
        and cplku.uid = #{uid,jdbcType=VARCHAR}
      </if>
      <if test="allowEdit!=null">
        and cplku.allow_edit = #{allowEdit,jdbcType=TINYINT}
      </if>
      <if test="allowDelete!=null">
        and cplku.allow_delete = #{allowDelete,jdbcType=TINYINT}
      </if>
    </trim>
    <if test="orderBy!=null and orderBy!=''">
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkLinkUserMapper.ContainUserResultMap")
    List<CfCarParkLinkUser> selectByQueryLeftJoinUser(CfCarParkLinkUserQuery cfCarParkLinkUserQuery);

}