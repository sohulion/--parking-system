package com.cf.forward.dh.lib.structure;

import com.cf.forward.dh.lib.NetSDKLib;
import com.cf.forward.dh.lib.NetSDKLib.fPTZStatusProcCallBack;

/**
 * @author 251823
 * @description 订阅云台元数据接口输入参数
 * @date 2026/11/23 17:34
 */
public class NET_IN_PTZ_STATUS_PROC extends NetSDKLib.SdkStructure{
	 /**
     * dwSize;
     */
    public int dwSize;
    /**
     *  云台通道
     */
    public int nChannel;

    /**
     *  状态回调函数
     */
    public fPTZStatusProcCallBack cbPTZStatusProc;

    /**
     *  用户数据
     */
    public long dwUser;

    public NET_IN_PTZ_STATUS_PROC(){
        this.dwSize = this.size();
    }

}
