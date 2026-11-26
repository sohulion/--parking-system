package com.cf.forward.dh.lib.structure;

import com.cf.forward.dh.lib.NetSDKLib;

/**
 * @author 251823
 * @description CLIENT_GetDeviceAllInfo 输入结构体
 * @date 2026/11/23 17:34
 */
public class NET_IN_GET_DEVICE_AII_INFO extends NetSDKLib.SdkStructure{
	/**
     * 赋值为结构体大小
     */
    public int dwSize;
    
    public NET_IN_GET_DEVICE_AII_INFO(){
        this.dwSize=size();
    }

}
