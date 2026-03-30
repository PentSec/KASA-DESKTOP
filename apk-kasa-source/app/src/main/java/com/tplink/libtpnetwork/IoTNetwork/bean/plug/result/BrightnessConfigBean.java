package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class BrightnessConfigBean implements Serializable {

    @c("bri_type")
    private String brightnessType;

    @c("day_bri")
    private Integer dayBrightness;

    @c("night_bri")
    private Integer nightBrightness;

    @c("overall_bri")
    private Integer overallBrightness;

    public String getBrightnessType() {
        return this.brightnessType;
    }

    public Integer getDayBrightness() {
        return this.dayBrightness;
    }

    public Integer getNightBrightness() {
        return this.nightBrightness;
    }

    public Integer getOverallBrightness() {
        return this.overallBrightness;
    }

    public void setBrightnessType(String str) {
        this.brightnessType = str;
    }

    public void setDayBrightness(Integer num) {
        this.dayBrightness = num;
    }

    public void setNightBrightness(Integer num) {
        this.nightBrightness = num;
    }

    public void setOverallBrightness(Integer num) {
        this.overallBrightness = num;
    }
}
