package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.domain.response.ResponseResult;
import com.cf.framework.domain.ucenter.friends.FriendsCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.ucenter.dao.mapper.CfUserFriendMapper;
import com.cf.ucenter.domain.CfUser;
import com.cf.ucenter.domain.CfUserFriend;
import com.cf.ucenter.service.CfUserFriendService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfUserFriendServiceImpl implements CfUserFriendService {
    @Autowired
    private CfUserFriendMapper cfUserFriendMapper;
    @Override
    public ResponseResult addFriend(CfUserFriend cfUserFriend) {
        checkFriendship(cfUserFriend.getUid(), cfUserFriend.getFriendId(), true);
        cfUserFriend.setCreateTime(System.currentTimeMillis());
        cfUserFriendMapper.insert(cfUserFriend);
        return new ResponseResult(CommonCode.SUCCESS,cfUserFriend);
    }

    @Override
    public ResponseResult getMyFriendList(String uid, Integer page, Integer limit) {
        List<CfUser> cfUsers = cfUserFriendMapper.selectListByUid(uid, page-1, limit);
        return new ResponseResult(CommonCode.SUCCESS,cfUsers);
    }

    @Override
    public CfUserFriend getFriendByUidAndFriendId(String uid, String friendId) {
        QueryWrapper<CfUserFriend> cfUserFriendExample = Wrappers.query();
        cfUserFriendExample.eq("uid", uid).eq("friend_id", friendId);
        List<CfUserFriend> cfUserFriends = cfUserFriendMapper.selectList(cfUserFriendExample);
        if(cfUserFriends==null || cfUserFriends.size()==0){
            return null;
        }
        return cfUserFriends.get(0);
    }

    @Override
    public CfUserFriend checkFriendship(String uid, String friendId, Boolean expectEmpty) {
        CfUserFriend cfUserFriend = getFriendByUidAndFriendId(uid,friendId);
        if(expectEmpty && cfUserFriend!=null){
            ExceptionCast.cast(FriendsCode.FRIENDS_EXIST);
            return null;
        }else if(!expectEmpty && cfUserFriend==null){
            ExceptionCast.cast(FriendsCode.FRIENDS_NOT_EXIST);
            return null;
        }
        return cfUserFriend;
    }
}
