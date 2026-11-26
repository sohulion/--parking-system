package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfUser;
import com.cf.framework.domain.report.CountByDay;
import com.cf.ucenter.request.CfCountUserQuery;
import com.cf.ucenter.domain.CfUserExt;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfUserMapper extends BaseMapper<CfUser> {

    /**
     * 根据条件查询用户数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserMapper.BaseResultMap")
    List<CfUser> selectListByCondition(String conditions);

    /**
     * 根据条件查询用户数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 根据id获取指定管理员信息
     * @param id
     * @return
     */
    @Select(value = """
    select
      u.*,r.id role_id,r.name role_name,r.department_id,
      dp.name department_name,r.role_level,dp.icon department_icon,
      dp.sort_index department_sort_index,r.icon role_icon,r.description role_description
    from (select * from cf_user where id = #{id,jdbcType=VARCHAR}) u
    left join cf_user_role ur on(u.id=ur.uid)
    left join cf_role r on(ur.role_id=r.id)
    left join cf_department dp on(r.department_id=dp.id)
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserMapper.AdminerResultMap")
    CfUserExt getUserAdministratorByUid(String id);

    /**
     * 统计前N天每天的用户注册录数
     * @param cfCountUserQuery
     * @return
     */
    @Select(value = """
    SELECT
    (from_unixtime(
    create_time / 1000,
    '%Y-%m-%d'
    )) create_date,sum(1) counts
    FROM
    cf_user
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp(
    DATE_FORMAT(NOW(), '%Y-%m-%d 00:00:00') - INTERVAL #{day,jdbcType=INTEGER} DAY
    ) * 1000 and create_time <![CDATA[ < ]]> unix_timestamp(
    DATE_FORMAT(NOW(), '%Y-%m-%d 00:00:00')
    ) * 1000
    GROUP BY create_date
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserMapper.CountByDayMap")
    List<CountByDay> limitDaysCountByDay(CfCountUserQuery cfCountUserQuery);

    /**
     * 获取某个年份某个月数的用户注册录数
     * @param cfCountUserQuery
     * @return
     */
    @Select(value = """
    SELECT
    ( from_unixtime( create_time / 1000, '%Y-%m-%d' ) ) create_date,
    sum( 1 ) counts
    FROM
    cf_user
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp( DATE_ADD(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S'),interval -day(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S'))+1 day)
    ) * 1000
    AND create_time <![CDATA[ < ]]> unix_timestamp( DATE_FORMAT(last_day(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S')),'%Y-%m-%d %H:%i:%S') + INTERVAL 1 DAY ) * 1000
    GROUP BY
    create_date
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserMapper.CountByDayMap")
    List<CountByDay> yearMonthCountByDay(CfCountUserQuery cfCountUserQuery);

    /**
     * 获取某个年份每个月份的用户注册录数
     * @param cfCountUserQuery
     * @return
     */
    @Select(value = """
    SELECT
    (from_unixtime(
    create_time / 1000,
    '%Y-%m'
    )) create_date,sum(1) counts
    FROM
    cf_user
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp(DATE_FORMAT(#{date,jdbcType=VARCHAR}, '%Y-%m-%d %H:%i:%S')) * 1000
    AND create_time <![CDATA[ <= ]]> unix_timestamp(DATE_FORMAT(#{endDate,jdbcType=VARCHAR}, '%Y-%m-%d %H:%i:%S')) * 1000
    GROUP BY create_date
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserMapper.CountByDayMap")
    List<CountByDay> yearCountByMonth(CfCountUserQuery cfCountUserQuery);
}