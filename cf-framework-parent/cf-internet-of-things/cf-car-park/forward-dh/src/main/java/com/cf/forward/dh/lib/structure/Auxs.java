package com.cf.forward.dh.lib.structure;/**
 * @author 47081
 * @descriptio
 * @date 2026/11/23 17:34
 * @version 1.0
 */

import com.cf.forward.dh.lib.NetSDKLib;

import static com.cf.forward.dh.lib.constant.SDKStructureFieldLenth.CFG_COMMON_STRING_32;

/**
 * @author 47081
 * @version 1.0
 * @description
 * @date 2026/11/23 17:34
 */
public class Auxs extends NetSDKLib.SdkStructure {
    public byte[] auxs=new byte[CFG_COMMON_STRING_32];
}
