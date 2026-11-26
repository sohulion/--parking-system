package com.cf.forward.dh.lib.structure;

import com.cf.forward.dh.lib.NetSDKLib;

/**
 * 设置录像模式出参，对应接口{@link NetSDKLib#CLIENT_SetCourseRecordMode }
 *
 * @author ： 47040
 * @since ： Created in 2026/11/23 17:35
 */
public class NET_OUT_SET_COURSE_RECORD_MODE extends NetSDKLib.SdkStructure {
    public int dwSize;

    public NET_OUT_SET_COURSE_RECORD_MODE() {
        dwSize = this.size();
    }
}
