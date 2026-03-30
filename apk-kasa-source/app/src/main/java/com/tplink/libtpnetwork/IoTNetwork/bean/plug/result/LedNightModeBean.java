package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LedNightModeBean implements Serializable {

    @c("end_time")
    private Integer endTime;

    @c("night_mode_type")
    private String nightModeType;

    @c("start_time")
    private Integer startTime;

    @c("sunrise_offset")
    private Integer sunriseOffset;

    @c("sunset_offset")
    private Integer sunsetOffset;

    public Integer getEndTime() {
        return this.endTime;
    }

    public String getNightModeType() {
        return this.nightModeType;
    }

    public Integer getStartTime() {
        return this.startTime;
    }

    public int getSunriseOffset() {
        Integer num = this.sunriseOffset;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int getSunsetOffset() {
        Integer num = this.sunsetOffset;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public void setEndTime(Integer num) {
        this.endTime = num;
    }

    public void setNightModeType(String str) {
        this.nightModeType = str;
    }

    public void setStartTime(Integer num) {
        this.startTime = num;
    }

    public void setSunriseOffset(Integer num) {
        this.sunriseOffset = num;
    }

    public void setSunsetOffset(Integer num) {
        this.sunsetOffset = num;
    }
}
