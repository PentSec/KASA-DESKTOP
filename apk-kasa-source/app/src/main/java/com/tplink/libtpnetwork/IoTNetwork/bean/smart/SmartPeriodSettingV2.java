package com.tplink.libtpnetwork.IoTNetwork.bean.smart;

import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class SmartPeriodSettingV2 {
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

    public SmartPeriodSettingV2() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartPeriodSettingV2 smartPeriodSettingV2 = (SmartPeriodSettingV2) obj;
        return this.daysOfWeek == smartPeriodSettingV2.daysOfWeek && this.startType == smartPeriodSettingV2.startType && this.endType == smartPeriodSettingV2.endType && Objects.equals(this.periodType, smartPeriodSettingV2.periodType) && Objects.equals(this.customTime, smartPeriodSettingV2.customTime);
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

    public SmartPeriodSettingV2(String str, byte b11) {
        this.periodType = str;
        this.daysOfWeek = b11;
    }

    public SmartPeriodSettingV2(String str, byte b11, SmartTimeSetting smartTimeSetting) {
        this.periodType = str;
        this.daysOfWeek = b11;
        this.customTime = smartTimeSetting;
    }
}
