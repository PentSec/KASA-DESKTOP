package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.enumerate.RuleMode;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleAwayMode {
    private Integer day;
    private boolean enable;

    @c("end_min")
    private int endTimeMin;

    @c("end_time_offset")
    private int endTimeOffset;

    @c("end_time_type")
    private RuleTimeType endTimeType;
    private int frequency;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24864id;
    private RuleMode mode;
    private Integer month;

    @c("start_min")
    private int startTimeMin;

    @c("start_time_offset")
    private int startTimeOffset;

    @c("start_time_type")
    private RuleTimeType startTimeType;

    @c("week_day")
    private byte weekOfDays;
    private Integer year;

    public ThingRuleAwayMode() {
        RuleTimeType ruleTimeType = RuleTimeType.NONE;
        this.startTimeType = ruleTimeType;
        this.endTimeType = ruleTimeType;
        this.mode = RuleMode.ONCE;
    }

    public Integer getDay() {
        return this.day;
    }

    public int getEndTimeMin() {
        return this.endTimeMin;
    }

    public int getEndTimeOffset() {
        return this.endTimeOffset;
    }

    public RuleTimeType getEndTimeType() {
        return this.endTimeType;
    }

    public int getFrequency() {
        return this.frequency;
    }

    public String getId() {
        return this.f24864id;
    }

    public RuleMode getMode() {
        return this.mode;
    }

    public Integer getMonth() {
        return this.month;
    }

    public int getStartTimeMin() {
        return this.startTimeMin;
    }

    public int getStartTimeOffset() {
        return this.startTimeOffset;
    }

    public RuleTimeType getStartTimeType() {
        return this.startTimeType;
    }

    public byte getWeekOfDays() {
        return this.weekOfDays;
    }

    public Integer getYear() {
        return this.year;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setDay(Integer num) {
        this.day = num;
    }

    public void setEnable(boolean z11) {
        this.enable = z11;
    }

    public void setEndTimeMin(int i11) {
        this.endTimeMin = i11;
    }

    public void setEndTimeOffset(int i11) {
        this.endTimeOffset = i11;
    }

    public void setEndTimeType(RuleTimeType ruleTimeType) {
        this.endTimeType = ruleTimeType;
    }

    public void setFrequency(int i11) {
        this.frequency = i11;
    }

    public void setId(String str) {
        this.f24864id = str;
    }

    public void setMode(RuleMode ruleMode) {
        this.mode = ruleMode;
    }

    public void setMonth(Integer num) {
        this.month = num;
    }

    public void setStartTimeMin(int i11) {
        this.startTimeMin = i11;
    }

    public void setStartTimeOffset(int i11) {
        this.startTimeOffset = i11;
    }

    public void setStartTimeType(RuleTimeType ruleTimeType) {
        this.startTimeType = ruleTimeType;
    }

    public void setWeekOfDays(byte b11) {
        this.weekOfDays = b11;
    }

    public void setYear(Integer num) {
        this.year = num;
    }

    public ThingRuleAwayMode(boolean z11, RuleTimeType ruleTimeType, int i11, RuleTimeType ruleTimeType2, int i12, byte b11, int i13, RuleMode ruleMode) {
        RuleTimeType ruleTimeType3 = RuleTimeType.NONE;
        this.startTimeType = ruleTimeType3;
        this.endTimeType = ruleTimeType3;
        RuleMode ruleMode2 = RuleMode.ONCE;
        this.enable = z11;
        this.startTimeType = ruleTimeType;
        this.startTimeMin = i11;
        this.endTimeType = ruleTimeType2;
        this.endTimeMin = i12;
        this.weekOfDays = b11;
        this.frequency = i13;
        this.mode = ruleMode;
    }
}
