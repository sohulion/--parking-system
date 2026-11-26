package com.cf.forward.dh.lib.structure;

import com.cf.forward.dh.lib.NetSDKLib;

/**
 * PTZ 绝对坐标
 *
 * @author ： 47040
 * @since ： Created in 2026/11/23 17:35
 */
public class POSTION extends NetSDKLib.SdkStructure {
    /**
     * 水平角度
     */
    public int nHorizontalAngle;
    /**
     * 垂直角度
     */
    public int nVerticalAngle;
    /**
     * 放大倍数
     */
    public int nMagnification;
}
