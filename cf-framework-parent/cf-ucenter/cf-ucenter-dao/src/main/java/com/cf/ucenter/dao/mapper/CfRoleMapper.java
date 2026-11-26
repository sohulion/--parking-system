package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfRole;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfRoleMapper extends BaseMapper<CfRole> {

    @Select(value = """
    select
     r.*,dp.name department_name,dp.icon department_icon,dp.sort_index department_sort_index
    from
     cf_role r
    left join
     cf_department dp on(r.department_id=dp.id)
    where
     r.id in(select role_id from cf_user_role where uid = #{uid,jdbcType=VARCHAR})
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfRoleMapper.ContainDepartmentResultMap")

    List<CfRole> selectContainDepartmentByUid(String uid);

    @Select(value = """
    select
     r.*,dp.name department_name,dp.icon department_icon,dp.sort_index department_sort_index
    from
     cf_role r
    left join
     cf_department dp on(r.department_id=dp.id)
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfRoleMapper.ContainDepartmentResultMap")

    List<CfRole> selectContainDepartment();
}