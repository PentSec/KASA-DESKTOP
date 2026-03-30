package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

import com.tplink.iot.cloud.bean.thing.common.ThingRuleSchedule;
import com.tplink.iot.cloud.enumerate.RuleMode;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplinkra.iot.devices.common.Schedule;
import java.io.Serializable;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ScheduleRuleBean implements Serializable {
    private int day;

    @c("desired_states")
    private DesiredStatesBean desiredStates;
    private boolean enable;

    @c("e_action")
    @Deprecated
    private String endAction;

    @c("e_min")
    private int endTimeMin;

    @c("e_type")
    private RuleTimeType endTimeType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f70245id;
    private transient boolean isDeleting;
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
    protected TimeOption timeOption;

    @c("week_day")
    private byte weekOfDays;
    private int year;

    public enum TimeOption {
        NONE(-1),
        TIME(0),
        SUNRISE(1),
        SUNSET(2);

        private int value;

        TimeOption(int i11) {
            this.value = i11;
        }

        public static Schedule.TimeOption fromValue(int i11) {
            for (Schedule.TimeOption timeOption : Schedule.TimeOption.values()) {
                if (timeOption.getValue() == i11) {
                    return timeOption;
                }
            }
            return null;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int i11) {
            this.value = i11;
        }
    }

    public ScheduleRuleBean() {
        RuleTimeType ruleTimeType = RuleTimeType.NONE;
        this.startTimeType = ruleTimeType;
        this.endTimeType = ruleTimeType;
        this.mode = RuleMode.ONCE;
    }

    public void cloneOther(ScheduleRuleBean scheduleRuleBean) {
        setId(scheduleRuleBean.getId());
        setEnable(scheduleRuleBean.isEnable());
        setStartTimeType(scheduleRuleBean.getStartTimeType());
        setStartTimeMin(scheduleRuleBean.getStartTimeMin());
        setStartAction(scheduleRuleBean.getStartAction());
        setEndTimeType(scheduleRuleBean.getEndTimeType());
        setEndTimeMin(scheduleRuleBean.getEndTimeMin());
        setEndAction(scheduleRuleBean.getEndAction());
        setMode(scheduleRuleBean.getMode());
        setWeekOfDays(scheduleRuleBean.getWeekOfDays());
        setYear(scheduleRuleBean.getYear());
        setMonth(scheduleRuleBean.getMonth());
        setDay(scheduleRuleBean.getDay());
        setTimeOffset(scheduleRuleBean.getTimeOffset());
        setDesiredStates(scheduleRuleBean.getDesiredStates());
    }

    public int getDay() {
        return this.day;
    }

    public DesiredStatesBean getDesiredStates() {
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
        return this.f70245id;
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

    public TimeOption getTimeOption() {
        return this.timeOption;
    }

    public byte getWeekOfDays() {
        return this.weekOfDays;
    }

    public int getYear() {
        return this.year;
    }

    public boolean isActionOn() {
        return "on".equalsIgnoreCase(getStartAction());
    }

    public boolean isDeleting() {
        return this.isDeleting;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isRepeat() {
        return getMode() == RuleMode.REPEAT;
    }

    public void setDay(int i11) {
        this.day = i11;
    }

    public void setDeleting(boolean z11) {
        this.isDeleting = z11;
    }

    public void setDesiredStates(DesiredStatesBean desiredStatesBean) {
        this.desiredStates = desiredStatesBean;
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
        this.f70245id = str;
    }

    public void setMode(RuleMode ruleMode) {
        this.mode = ruleMode;
    }

    public void setMonth(int i11) {
        this.month = i11;
    }

    public void setRepeat(boolean z11) {
        setMode(z11 ? RuleMode.REPEAT : RuleMode.ONCE);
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

    public void setTimeOption(TimeOption timeOption) {
        this.timeOption = timeOption;
    }

    public void setWeekOfDays(byte b11) {
        this.weekOfDays = b11;
    }

    public void setYear(int i11) {
        this.year = i11;
    }

    public ThingRuleSchedule toThingRuleSchedule() {
        ThingRuleSchedule thingRuleSchedule = new ThingRuleSchedule(this.enable, this.startTimeType, this.startTimeMin, this.endTimeType, this.endTimeMin, this.weekOfDays, this.mode);
        thingRuleSchedule.setId(this.f70245id);
        thingRuleSchedule.setMonth(this.month);
        thingRuleSchedule.setYear(this.year);
        thingRuleSchedule.setDay(this.day);
        thingRuleSchedule.setTimeOffset(this.timeOffset);
        thingRuleSchedule.setEndAction(this.endAction);
        thingRuleSchedule.setStartAction(this.startAction);
        DesiredStatesBean desiredStatesBean = this.desiredStates;
        if (desiredStatesBean != null) {
            thingRuleSchedule.setDesiredStates(desiredStatesBean.toMap());
        }
        return thingRuleSchedule;
    }

    public ScheduleRuleBean(ThingRuleSchedule thingRuleSchedule) {
        RuleTimeType ruleTimeType = RuleTimeType.NONE;
        this.startTimeType = ruleTimeType;
        this.endTimeType = ruleTimeType;
        this.mode = RuleMode.ONCE;
        if (thingRuleSchedule == null) {
            return;
        }
        setId(thingRuleSchedule.getId());
        setEnable(thingRuleSchedule.isEnable());
        setStartTimeType(thingRuleSchedule.getStartTimeType());
        setStartTimeMin(thingRuleSchedule.getStartTimeMin());
        setStartAction(thingRuleSchedule.getStartAction());
        setEndTimeType(thingRuleSchedule.getEndTimeType());
        setEndTimeMin(thingRuleSchedule.getEndTimeMin());
        setEndAction(thingRuleSchedule.getEndAction());
        setMode(thingRuleSchedule.getMode());
        setWeekOfDays(thingRuleSchedule.getWeekOfDays());
        setYear(thingRuleSchedule.getYear());
        setMonth(thingRuleSchedule.getMonth());
        setDay(thingRuleSchedule.getDay());
        setTimeOffset(thingRuleSchedule.getTimeOffset());
        Map<String, Object> desiredStates = thingRuleSchedule.getDesiredStates();
        if (desiredStates != null) {
            this.desiredStates = (DesiredStatesBean) b.a(b.j(desiredStates), DesiredStatesBean.class);
        }
    }
}
