package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfUserFriendAddLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfUserFriendAddLogMapper extends BaseMapper<CfUserFriendAddLog> {

    /**
     * 获取指定用户的好友申请列表
     * @param uid
     * @param page
     * @param limit
     * @return
     */
    @Select(value = """
    select fl.*,u.nick_name,u.avatar from cf_user_friend_add_log fl left join cf_user u on(fl.from_uid=u.id)
    where fl.to_uid=#{uid,jdbcType=VARCHAR} order by fl.create_time desc limit #{page,jdbcType=INTEGER},#{limit,jdbcType=INTEGER}
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserFriendAddLogMapper.FullResultMap")
    List<CfUserFriendAddLog> getFriendRequestsByUid(@Param("uid") String uid,@Param("page")  Integer page,@Param("limit")  Integer limit);

    /**
     * 获取指定来往用户和指定状态好友申请列表
     * @param fromUid
     * @param toUid
     * @param page
     * @param limit
     * @return
     */
    @Select(value = """
    select * from cf_user_friend_add_log where from_uid=#{fromUid,jdbcType=VARCHAR} and to_uid=#{toUid,jdbcType=VARCHAR} and
    status = #{status,jdbcType=TINYINT} limit #{page,jdbcType=INTEGER},#{limit,jdbcType=INTEGER}
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserFriendAddLogMapper.BaseResultMap")
    List<CfUserFriendAddLog> getFriendRequestsByFidAndTidAndStatus(@Param("fromUid") String fromUid,@Param("toUid") String toUid,@Param("status") Integer status,@Param("page")  Integer page,@Param("limit")  Integer limit);

    /**
     * 获取指定申请用户与目标群以及指定状态好友申请列表
     * @param fromUid
     * @param groupId
     * @param page
     * @param limit
     * @return
     */
    @Select(value = """
    select * from cf_user_friend_add_log where from_uid=#{fromUid,jdbcType=VARCHAR} and group_id=#{groupId,jdbcType=VARCHAR} and
    status = #{status,jdbcType=TINYINT} order by create_time desc limit #{page,jdbcType=INTEGER},#{limit,jdbcType=INTEGER}
  
    """)
    @ResultMap("com.cf.ucenter.dao.mapper.CfUserFriendAddLogMapper.BaseResultMap")
    List<CfUserFriendAddLog> getFriendRequestsByFidAndGidAndStatus(@Param("fromUid") String fromUid,@Param("groupId") String groupId,@Param("status") Integer status,@Param("page")  Integer page,@Param("limit")  Integer limit);

    /**
     * 改变状态
     * @param id
     * @param status
     * @return
     */
    @Update(value = """
    update cf_user_friend_add_log
    set status = #{status,jdbcType=INTEGER}
    where id = #{id,jdbcType=VARCHAR}
  
    """)
    int updateStatus(@Param("id") String id,@Param("status") Integer status);

    /**
     * 刷新创建时间
     * @param id
     * @return
     */
    @Update(value = """
    update cf_user_friend_add_log
    set create_time = #{createTime,jdbcType=BIGINT}
    where id = #{id,jdbcType=VARCHAR}
  
    """)
    int updateCreateTime(@Param("id") String id,@Param("createTime") Long createTime);
}