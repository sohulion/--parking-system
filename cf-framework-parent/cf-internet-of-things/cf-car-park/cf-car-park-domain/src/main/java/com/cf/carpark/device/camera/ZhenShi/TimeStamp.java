package com.cf.carpark.device.camera.ZhenShi;

import java.io.Serializable;

/**
 * 请在此填写描述
 *
 * @ClassName TimeStamp
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
public class TimeStamp implements Serializable {
    Timeval timeval;

    public Timeval getTimeval() {
        return timeval;
    }

    public void setTimeval(Timeval timeval) {
        this.timeval = timeval;
    }
}
