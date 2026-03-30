package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import com.tplink.iot.cloud.enumerate.RuleMode;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import java.util.Map;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleSchedule {
    private int day;

    @b(MapJsonAdapter.class)
    @c("desired_states")
    private Map<String, Object> desiredStates;
    private boolean enable;

    @c("e_action")
    @Deprecated
    private String endAction;

    @c("e_min")
    private int endTimeMin;

    @c("e_type")
    private RuleTimeType endTimeType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24867id;
    private RuleMode mode;
    private int month;

    @c("s_action")
    @Deprecated
    private String startAction;

    @c("s_min")
    private int startTimeMin;

    @c("s_type")
    private RuleTimeType startTimeType;

    @c("time_offset")
    private int timeOffset;

    @c("week_day")
    private byte weekOfDays;
    private int year;

    public ThingRuleSchedule() {
        RuleTimeType ruleTimeType = RuleTimeType.NONE;
        this.startTimeType = ruleTimeType;
        this.endTimeType = ruleTimeType;
        this.mode = RuleMode.ONCE;
    }

    public int getDay() {
        return this.day;
    }

    public Map<String, Object> getDesiredStates() {
        return this.desiredStates;
    }

    public String getEndAction() {
        return this.endAction;
    }

    public int getEndTimeMin() {
        return this.endTimeMin;
    }

    public RuleTimeType getEndTimeType() {
        return this.endTimeType;
    }

    public String getId() {
        return this.f24867id;
    }

    public RuleMode getMode() {
        return this.mode;
    }

    public int getMonth() {
        return this.month;
    }

    public String getStartAction() {
        return this.startAction;
    }

    public int getStartTimeMin() {
        return this.startTimeMin;
    }

    public RuleTimeType getStartTimeType() {
        return this.startTimeType;
    }

    public int getTimeOffset() {
        return this.timeOffset;
    }

    public byte getWeekOfDays() {
        return this.weekOfDays;
    }

    public int getYear() {
        return this.year;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setDay(int i11) {
        this.day = i11;
    }

    public void setDesiredStates(Map<String, Object> map) {
        this.desiredStates = map;
    }

    public void setEnable(boolean z11) {
        this.enable = z11;
    }

    public void setEndAction(String str) {
        this.endAction = str;
    }

    public void setEndTimeMin(int i11) {
        this.endTimeMin = i11;
    }

    public void setEndTimeType(RuleTimeType ruleTimeType) {
        this.endTimeType = ruleTimeType;
    }

    public void setId(String str) {
        this.f24867id = str;
    }

    public void setMode(RuleMode ruleMode) {
        this.mode = ruleMode;
    }

    public void setMonth(int i11) {
        this.month = i11;
    }

    public void setStartAction(String str) {
        this.startAction = str;
    }

    public void setStartTimeMin(int i11) {
        this.startTimeMin = i11;
    }

    public void setStartTimeType(RuleTimeType ruleTimeType) {
        this.startTimeType = ruleTimeType;
    }

    public void setTimeOffset(int i11) {
        this.timeOffset = i11;
    }

    public void setWeekOfDays(byte b11) {
        this.weekOfDays = b11;
    }

    public void setYear(int i11) {
        this.year = i11;
    }

    public ThingRuleSchedule(boolean z11, RuleTimeType ruleTimeType, int i11, RuleTimeType ruleTimeType2, int i12, byte b11, RuleMode ruleMode) {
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
        this.mode = ruleMode;
    }
}
