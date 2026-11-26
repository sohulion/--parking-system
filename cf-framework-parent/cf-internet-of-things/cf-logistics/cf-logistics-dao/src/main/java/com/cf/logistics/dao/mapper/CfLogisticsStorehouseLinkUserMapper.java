package com.cf.logistics.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.logistics.domain.CfLogisticsStorehouseLinkUser;
import com.cf.logistics.domain.request.CfLogisticsStorehouseLinkUserQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfLogisticsStorehouseLinkUserMapper extends BaseMapper<CfLogisticsStorehouseLinkUser> {

    @Select(value = """
<script>

    select lgshlk.*,lgsh.storehouse_name lgsh_storehouse_name from cf_logistics_storehouse_link_user lgshlk left join cf_logistics_storehouse lgsh on (lgshlk.logistics_storehouse_id=lgsh.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and lgshlk.id = #{id,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehouseId!=null">
        and lgshlk.logistics_storehouse_id = #{logisticsStorehouseId,jdbcType=BIGINT}
      </if>
      <if test="uid!=null">
        and lgshlk.uid = #{uid,jdbcType=VARCHAR}
      </if>
    </trim>
    <if test="orderBy!=null">
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsStorehouseLinkUserMapper.LkUserContainLogisticsStorehouseResultMap")

    List<CfLogisticsStorehouseLinkUser> selectListByQuery(CfLogisticsStorehouseLinkUserQuery cfLogisticsStorehouseLinkUserQuery);
}