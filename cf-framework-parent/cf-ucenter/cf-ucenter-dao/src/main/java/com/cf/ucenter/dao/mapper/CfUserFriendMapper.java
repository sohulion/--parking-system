package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfUserFriend;
import com.cf.ucenter.domain.CfUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfUserFriendMapper extends BaseMapper<CfUserFriend> {

    @Select(value = """
    select u.id,u.user_name,u.avatar,u.type,u.nick_name,u.sex,u.sign from cf_user_friend uf
    left join cf_user u on(uf.friend_id=u.id) where uf.uid = #{uid,jdbcType=VARCHAR} limit #{page,jdbcType=INTEGER},#{limit,jdbcType=INTEGER}
  

    """)

    @ResultMap("com.cf.ucenter.dao.mapper.CfUserFriendMapper.CfUserResultMap")

    List<CfUser> selectListByUid(@Param("uid") String uid, @Param("page") Integer page, @Param("limit") Integer limit);
}