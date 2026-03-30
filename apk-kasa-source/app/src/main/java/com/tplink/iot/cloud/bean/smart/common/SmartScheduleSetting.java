package com.tplink.iot.cloud.bean.smart.common;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartScheduleSetting {
    private byte daysOfWeek;
    private int mode;
    private Integer offsetMins;
    private Integer time;

    public SmartScheduleSetting() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartScheduleSetting smartScheduleSetting = (SmartScheduleSetting) obj;
        return this.mode == smartScheduleSetting.mode && this.daysOfWeek == smartScheduleSetting.daysOfWeek && Objects.equals(this.time, smartScheduleSetting.time) && Objects.equals(this.offsetMins, smartScheduleSetting.offsetMins);
    }

    public byte getDaysOfWeek() {
        return this.daysOfWeek;
    }

    public int getMode() {
        return this.mode;
    }

    public Integer getOffsetMins() {
        return this.offsetMins;
    }

    public Integer getTime() {
        return this.time;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mode), Byte.valueOf(this.daysOfWeek), this.time, this.offsetMins);
    }

    public void setDaysOfWeek(byte b11) {
        this.daysOfWeek = b11;
    }

    public void setMode(int i11) {
        this.mode = i11;
    }

    public void setOffsetMins(Integer num) {
        this.offsetMins = num;
    }

    public void setTime(Integer num) {
        this.time = num;
    }

    public SmartScheduleSetting(int i11, byte b11) {
        this.mode = i11;
        this.daysOfWeek = b11;
    }

    public SmartScheduleSetting(int i11, byte b11, Integer num) {
        this.mode = i11;
        this.daysOfWeek = b11;
        this.time = num;
    }
}
