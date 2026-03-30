package com.tplink.iot.cloud.bean.smart.common;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartPeriodSetting {
    private SmartTimeSetting customTime;
    private byte daysOfWeek;

    @TimeType
    private int endType;
    private String periodType;

    @TimeType
    private int startType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PeriodType {
        public static final String ALL_DAY = "ALL_DAY";
        public static final String ALWAYS = "ALWAYS";
        public static final String CUSTOM = "CUSTOM";
    }

    public @interface TimeType {
        public static final int SUNRISE = 1;
        public static final int SUNSET = 2;
        public static final int TIME = 0;
    }

    public SmartPeriodSetting() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartPeriodSetting smartPeriodSetting = (SmartPeriodSetting) obj;
        return this.daysOfWeek == smartPeriodSetting.daysOfWeek && this.startType == smartPeriodSetting.startType && this.endType == smartPeriodSetting.endType && Objects.equals(this.periodType, smartPeriodSetting.periodType) && Objects.equals(this.customTime, smartPeriodSetting.customTime);
    }

    public SmartTimeSetting getCustomTime() {
        return this.customTime;
    }

    public byte getDaysOfWeek() {
        return this.daysOfWeek;
    }

    public int getEndType() {
        return this.endType;
    }

    public String getPeriodType() {
        return this.periodType;
    }

    public int getStartType() {
        return this.startType;
    }

    public int hashCode() {
        return Objects.hash(this.periodType, Byte.valueOf(this.daysOfWeek), this.customTime, Integer.valueOf(this.startType), Integer.valueOf(this.endType));
    }

    public void setCustomTime(SmartTimeSetting smartTimeSetting) {
        this.customTime = smartTimeSetting;
    }

    public void setDaysOfWeek(byte b11) {
        this.daysOfWeek = b11;
    }

    public void setEndType(int i11) {
        this.endType = i11;
    }

    public void setPeriodType(String str) {
        this.periodType = str;
    }

    public void setStartType(int i11) {
        this.startType = i11;
    }

    public SmartPeriodSetting(String str, byte b11) {
        this.periodType = str;
        this.daysOfWeek = b11;
    }

    public SmartPeriodSetting(String str, byte b11, SmartTimeSetting smartTimeSetting) {
        this.periodType = str;
        this.daysOfWeek = b11;
        this.customTime = smartTimeSetting;
    }
}
