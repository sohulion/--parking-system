package com.cf.ucenter.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

/**
 * 请在此填写描述
 *
 * @ClassName CfUserFriendAddLogSwagger
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@Tag(name = "好友管理")
public interface CfUserFriendSwagger {
    @Operation(summary = "申请添加好友")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "uid", description = "要添加的用户id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "remark", description = "添加好友备注", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult applyAddFriend(String uid, String remark) throws Exception;

    @Operation(summary = "申请添加群")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "group_id", description = "要添加的群id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "remark", description = "添加群备注", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult applyAddGroup(String groupId, String remark) throws Exception;

    @Operation(summary = "获取我的好友申请列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "page", description = "页码最小值1", required = false, in = ParameterIn.PATH),
            @Parameter(name = "limit", description = "每页条数(3-50)", required = false, in = ParameterIn.PATH)
    })
    public ResponseResult getMyFriendRequests(
            @Min(value = 1,message = "页码最小值1") Integer page,
            @Min(value = 3,message = "每页获取条数最小值3") @Max(value = 50,message = "每页获取条数最大值50") Integer limit) throws Exception;

    @Operation(summary = "处理好友申请")//String addLogId, String uid, Integer status
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "好友申请记录id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "status", description = "状态值", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult handleFriendsRequests(
            @NotEmpty(message = "请提供好友申请记录id") String id,
            @Min(value = 0,message = "状态值最小值0")
            @Max(value = 3,message = "状态值最大值3") Integer status) throws Exception;

    @Operation(summary = "获取我的好友列表")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "page", description = "页码最小值1", required = false, in = ParameterIn.PATH),
            @Parameter(name = "limit", description = "每页条数(3-50)", required = false, in = ParameterIn.PATH)
    })
    public ResponseResult getMyFriends(
            @Min(value = 1,message = "页码最小值1") Integer page,
            @Min(value = 3,message = "每页获取条数最小值3") @Max(value = 50,message = "每页获取条数最大值50") Integer limit) throws Exception;

    @Operation(summary = "获取即时通讯在线人数最少的服务器ip")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getMinChatLinkCountsServiceIp() throws Exception;
}
