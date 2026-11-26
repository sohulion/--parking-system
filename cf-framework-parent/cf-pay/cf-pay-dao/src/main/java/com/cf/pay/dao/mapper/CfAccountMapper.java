package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfAccount;
import com.cf.pay.domain.request.CfAccountQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfAccountMapper extends BaseMapper<CfAccount> {

    @Update(value = """
<script>

    update cf_account set balance = balance+(#{changeValue,jdbcType=DECIMAL})
    <trim prefix="where " prefixOverrides="and">
      <if test="id != null" >
        and id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="uid != null" >
        and uid=#{uid,jdbcType=VARCHAR}
      </if>
      <if test="type != null" >
        and type=#{type,jdbcType=TINYINT}
      </if>
    </trim>
  
</script>

    """)

    Integer updateBalanceByQuery(CfAccountQuery cfAccountQuery);
}