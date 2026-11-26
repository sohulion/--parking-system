package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfUserRole;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfUserRoleMapper extends BaseMapper<CfUserRole> {

    @Insert(value = """
<script>

    insert into cf_user_role
    (id,uid,role_id)
    values
    <foreach collection="list" item="item" index="index" separator=",">
      (#{item.id},#{item.uid},#{item.roleId})
    </foreach>
  
</script>

    """)

    Integer batchInsert(List<CfUserRole> cfUserRoles);
}