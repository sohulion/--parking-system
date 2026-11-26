package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfAuth;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfAuthMapper extends BaseMapper<CfAuth> {

    @Select(value = """
    select
      au.* from cf_user_auth ua
                  left join cf_auth au on(au.id=ua.auth_id)
    where
      ua.uid = #{uid,jdbcType=VARCHAR}
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.BaseResultMap")

    List<CfAuth> selectByUid(String uid);

    @Select(value = """
    select
      au.*,ua.auth_id from cf_auth au
                             left join cf_user_auth ua on(au.id=ua.auth_id and ua.uid = #{uid,jdbcType=VARCHAR})
    where
      au.level = #{level,jdbcType=TINYINT}
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.ContainGainedResultMap")

    List<CfAuth> selectByUidAndLevel(@Param("uid")String uid, @Param("level")Byte level);

    @Select(value = """
    select * from cf_auth where id in (select auth_id from cf_role_auth where role_id in(select role_id from cf_user_role where uid = #{uid,jdbcType=VARCHAR}))
                            and level = #{level,jdbcType=TINYINT} group by id
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.BaseResultMap")

    List<CfAuth> selectByUidAndRoleIdAndLevel(@Param("uid")String uid, @Param("level")Byte level);

    @Select(value = """
    select
      au.*,ua.auth_id from cf_auth au
                             left join cf_user_auth ua on(au.id=ua.auth_id and ua.uid = #{uid,jdbcType=VARCHAR})
    where
      au.module = #{module,jdbcType=VARCHAR} and au.level = #{level,jdbcType=TINYINT}
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.ContainGainedResultMap")

    List<CfAuth> selectByUidAndModuleAndLevel(@Param("uid")String uid, @Param("module")String module, @Param("level")Byte level);

    @Select(value = """
    select
      au.*,ua.auth_id from cf_auth au
                             left join cf_user_auth ua on(au.id=ua.auth_id and ua.uid = #{uid,jdbcType=VARCHAR})
    where
      au.controller = #{controller,jdbcType=VARCHAR} and au.level = #{level,jdbcType=TINYINT}
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.ContainGainedResultMap")

    List<CfAuth> selectByUidAndControllerAndLevel(@Param("uid")String uid, @Param("controller")String controller, @Param("level")Byte level);

    @Select(value = """
    select
      au.*,ra.auth_id from cf_auth au
                             left join cf_role_auth ra on(au.id=ra.auth_id and ra.role_id = #{roleId,jdbcType=VARCHAR})
    where
      au.level = #{level,jdbcType=TINYINT} order by au.sort_index asc
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.ContainGainedResultMap")

    List<CfAuth> selectByRoleIdAndLevel(@Param("roleId")String roleId, @Param("level")Byte level);

    @Select(value = """
    select
      au.*,ra.auth_id from cf_auth au
                             left join cf_role_auth ra on(au.id=ra.auth_id and ra.role_id = #{roleId,jdbcType=VARCHAR})
    where
      au.module = #{module,jdbcType=VARCHAR} and au.level = #{level,jdbcType=TINYINT} order by au.sort_index asc
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.ContainGainedResultMap")

    List<CfAuth> selectByRoleIdAndModuleAndLevel(@Param("roleId")String roleId, @Param("module")String module, @Param("level")Byte level);

    @Select(value = """
    select
      au.*,ra.auth_id from cf_auth au
                             left join cf_role_auth ra on(au.id=ra.auth_id and ra.role_id = #{roleId,jdbcType=VARCHAR})
    where
      au.controller = #{controller,jdbcType=VARCHAR} and au.level = #{level,jdbcType=TINYINT} order by au.sort_index asc
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfAuthMapper.ContainGainedResultMap")

    List<CfAuth> selectByRoleIdAndControllerAndLevel(@Param("roleId")String roleId, @Param("controller")String controller, @Param("level")Byte level);

    /**
     * 根据角色id获取获取角色权限路径
     * @param roleId
     * @return
     */
    @Select(value = """
    select auth.path from cf_auth auth left join cf_role_auth rauth on(auth.id=rauth.auth_id) where rauth.role_id = #{roleId,jdbcType=VARCHAR} order by auth.sort_index asc;
  
    """)
    String[] getAuthPathByRoleId(@Param("roleId") String roleId);
}