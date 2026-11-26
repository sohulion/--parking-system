package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfUserAuth;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfUserAuthMapper extends BaseMapper<CfUserAuth> {

    @Insert(value = """
<script>

    insert into cf_user_auth
    (id,uid,auth_id)
    values
    <foreach collection="list" item="item" index="index" separator=",">
      (#{item.id},#{item.uid},#{item.authId})
    </foreach>
  
</script>

    """)

    int batchInsert(List<CfUserAuth> cfUserAuths);

    @Update(value = """
    update cf_car_park_checkpoint set duty_uid = '' where duty_uid = #{uid,jdbcType=VARCHAR}
  

    """)

    void removeCheckPointDutyByUid(@Param("uid") String uid);
}