package com.cf.framework.domain.ucenter.response;

import com.cf.framework.domain.response.ResultCode;
import com.google.common.collect.ImmutableMap;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.ToString;


/**
 * Created by admin on 2026/11/23.
 */
@ToString
public enum RoleCode implements ResultCode {
    HAVE_NOT_USER_ROLES(false,90000,"请提供用户角色列表数据！"),
    ;

    //操作代码
    @Schema(description = "操作是否成功", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
    boolean success;

    //操作代码
    @Schema(description = "操作代码", example = "22001", requiredMode = Schema.RequiredMode.REQUIRED)
    int code;
    //提示信息
    @Schema(description = "操作提示", example = "操作过于频繁！", requiredMode = Schema.RequiredMode.REQUIRED)
    String message;
    private RoleCode(boolean success, int code, String message){
        this.success = success;
        this.code = code;
        this.message = message;
    }
    private static final ImmutableMap<Integer, RoleCode> CACHE;

    static {
        final ImmutableMap.Builder<Integer, RoleCode> builder = ImmutableMap.builder();
        for (RoleCode commonCode : values()) {
            builder.put(commonCode.code(), commonCode);
        }
        CACHE = builder.build();
    }

    @Override
    public boolean success() {
        return success;
    }

    @Override
    public int code() {
        return code;
    }

    @Override
    public String message() {
        return message;
    }

    @Override
    public void setMessage(String _message) {
        this.message = _message;
    }

    String mixMessage;
    @Override
    public String mixMessage() {
        return mixMessage;
    }

    @Override
    public void setMixMessage(String _mixMessage) {
        this.mixMessage = _mixMessage;
    }
}
