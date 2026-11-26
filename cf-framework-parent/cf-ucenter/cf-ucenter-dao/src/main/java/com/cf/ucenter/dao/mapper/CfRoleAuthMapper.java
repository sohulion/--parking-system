package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfRoleAuth;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfRoleAuthMapper extends BaseMapper<CfRoleAuth> {

    @Insert(value = """
<script>

    insert into cf_role_auth
    (id,role_id,auth_id)
    values
    <foreach collection="list" item="item" index="index" separator=",">
      (#{item.id},#{item.roleId},#{item.authId})
    </foreach>
  
</script>

    """)

    int batchInsert(List<CfRoleAuth> cfRoleAuths);
}