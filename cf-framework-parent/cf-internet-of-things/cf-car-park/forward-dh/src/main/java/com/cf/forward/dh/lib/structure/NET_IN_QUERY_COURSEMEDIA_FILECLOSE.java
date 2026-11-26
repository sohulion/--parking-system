package com.cf.forward.dh.lib.structure;

import com.cf.forward.dh.lib.NetSDKLib;

/**
 * 关闭课程视频查询入参 {@link NetSDKLib#CLIENT_CloseQueryCourseMediaFile}
 *
 * @author ： 47040
 * @since ： Created in 2026/11/23 17:35
 */
public class NET_IN_QUERY_COURSEMEDIA_FILECLOSE extends NetSDKLib.SdkStructure {
    /**
     * dwSize
     */
    public int dwSize;
    /**
     * 查询ID号
     */
    public int nFindID;

    public NET_IN_QUERY_COURSEMEDIA_FILECLOSE() {
        dwSize = this.size();
    }
}
