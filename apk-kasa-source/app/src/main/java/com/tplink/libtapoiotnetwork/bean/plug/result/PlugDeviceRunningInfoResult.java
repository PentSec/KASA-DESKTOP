package com.tplink.libtapoiotnetwork.bean.plug.result;

import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class PlugDeviceRunningInfoResult extends DeviceRunningInfoResult {

    @c("auto_off_end_time")
    private int autoOffEndTime;

    @c("auto_off_remain_time")
    private int autoOffRemainTime;

    @c("auto_off_status")
    private String autoOffStatus;
    private int brightness;
    private int currentPower;

    @c("led_enable")
    @Deprecated
    private boolean ledEnable;
    private int maxPower;

    @c("overheat_status")
    private String overheatStatus;

    @c("power_protection_status")
    private String powerProtectionStatus;

    @c("time_usage_past30")
    private int timeUsagePast30;

    @c("time_usage_past7")
    private int timeUsagePast7;

    @c("time_usage_today")
    private int timeUsageToday;

    public PlugDeviceRunningInfoResult(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.fwVer = thingDetail.getFwVer();
        this.f67956ip = thingDetail.getIp();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        this.defaultStates = (DefaultStatesBean) b.a(thingSetting.getDefaultStates(), DefaultStatesBean.class);
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("on");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.deviceOn = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty("auto_off_status");
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.autoOffStatus = reportedValue2 instanceof String ? (String) reportedValue2 : null;
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("auto_off_end_time");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.autoOffEndTime = reportedValue3 instanceof Number ? ((Number) reportedValue3).intValue() : 0;
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("auto_off_remain_time");
            if (thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                this.autoOffRemainTime = reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("power_protection_status");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.powerProtectionStatus = reportedValue5 instanceof String ? (String) reportedValue5 : EnumPowerProtectionStatus.NORMAL.getValue();
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty("max_power");
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.maxPower = reportedValue6 instanceof Number ? ((Number) reportedValue6).intValue() : 0;
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("current_power");
            if (thingProperty7 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty7);
                this.currentPower = reportedValue7 instanceof Number ? ((Number) reportedValue7).intValue() : 0;
            }
            ThingProperty thingProperty8 = thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS);
            if (thingProperty8 != null) {
                Object reportedValue8 = thingShadowResult.getReportedValue(thingProperty8);
                this.brightness = reportedValue8 instanceof Number ? ((Number) reportedValue8).intValue() : 0;
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("overheat_status");
            if (thingProperty9 != null) {
                Object reportedValue9 = thingShadowResult.getReportedValue(thingProperty9);
                this.overheatStatus = reportedValue9 instanceof String ? (String) reportedValue9 : "normal";
            }
        }
    }

    public int getAutoOffEndTime() {
        return this.autoOffEndTime;
    }

    public int getAutoOffRemainTime() {
        return this.autoOffRemainTime;
    }

    public String getAutoOffStatus() {
        return this.autoOffStatus;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public int getCurrentPower() {
        return this.currentPower;
    }

    public int getMaxPower() {
        return this.maxPower;
    }

    public String getOverheatStatus() {
        return this.overheatStatus;
    }

    public String getPowerProtectionStatus() {
        return this.powerProtectionStatus;
    }

    public int getTimeUsagePast30() {
        return this.timeUsagePast30;
    }

    public int getTimeUsagePast7() {
        return this.timeUsagePast7;
    }

    public int getTimeUsageToday() {
        return this.timeUsageToday;
    }

    public boolean isLedEnable() {
        return this.ledEnable;
    }

    public void setAutoOffEndTime(int i11) {
        this.autoOffEndTime = i11;
    }

    public void setAutoOffRemainTime(int i11) {
        this.autoOffRemainTime = i11;
    }

    public void setAutoOffStatus(String str) {
        this.autoOffStatus = str;
    }

    public void setBrightness(int i11) {
        this.brightness = i11;
    }

    public void setLedEnable(boolean z11) {
        this.ledEnable = z11;
    }

    public void setTimeUsagePast30(int i11) {
        this.timeUsagePast30 = i11;
    }

    public void setTimeUsagePast7(int i11) {
        this.timeUsagePast7 = i11;
    }

    public void setTimeUsageToday(int i11) {
        this.timeUsageToday = i11;
    }
}
