package com.tplink.libtapoiotnetwork.bean.wifiswitch.result;

import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class WiFiSwitchDeviceRunningInfoResult extends DeviceRunningInfoResult {

    @c("auto_off_end_time")
    private int autoOffEndTime;

    @c("auto_off_remain_time")
    private int autoOffRemainTime;

    @c("auto_off_status")
    private String autoOffStatus;
    protected int brightness;

    @c("fan_sleep_mode_on")
    private boolean fanSleepModeOn;

    @c("fan_speed_level")
    private int fanSpeedLevel;

    @c("overheat_status")
    protected String overheatStatus;

    @c("smart_switch_state")
    private boolean smartSwitchState;

    public WiFiSwitchDeviceRunningInfoResult() {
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

    public int getFanSpeedLevel() {
        return this.fanSpeedLevel;
    }

    public String getOverheatStatus() {
        return this.overheatStatus;
    }

    public boolean getSmartSwitchState() {
        return this.smartSwitchState;
    }

    public boolean isFanSleepModeOn() {
        return this.fanSleepModeOn;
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

    public void setFanSleepModeOn(boolean z11) {
        this.fanSleepModeOn = z11;
    }

    public void setFanSpeedLevel(int i11) {
        this.fanSpeedLevel = i11;
    }

    public void setOverheatStatus(String str) {
        this.overheatStatus = str;
    }

    public void setSmartSwitchState(boolean z11) {
        this.smartSwitchState = z11;
    }

    public WiFiSwitchDeviceRunningInfoResult(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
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
            ThingProperty thingProperty2 = thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS);
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.brightness = reportedValue2 instanceof Number ? ((Number) reportedValue2).intValue() : 0;
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("overheat_status");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.overheatStatus = reportedValue3 instanceof String ? (String) reportedValue3 : "normal";
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("speed_level");
            if (thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                this.fanSpeedLevel = reportedValue4 instanceof Integer ? ((Integer) reportedValue4).intValue() : 0;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("sleep_mode");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.fanSleepModeOn = reportedValue5 instanceof Boolean ? ((Boolean) reportedValue5).booleanValue() : false;
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty("auto_off_status");
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.autoOffStatus = reportedValue6 instanceof String ? (String) reportedValue6 : null;
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("auto_off_end_time");
            if (thingProperty7 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty7);
                this.autoOffEndTime = reportedValue7 instanceof Number ? ((Number) reportedValue7).intValue() : 0;
            }
            ThingProperty thingProperty8 = thingModel.getThingProperty("auto_off_remain_time");
            if (thingProperty8 != null) {
                Object reportedValue8 = thingShadowResult.getReportedValue(thingProperty8);
                this.autoOffRemainTime = reportedValue8 instanceof Number ? ((Number) reportedValue8).intValue() : 0;
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("smart_switch_state");
            if (thingProperty9 != null) {
                Object reportedValue9 = thingShadowResult.getReportedValue(thingProperty9);
                this.smartSwitchState = (reportedValue9 instanceof Boolean) && ((Boolean) reportedValue9).booleanValue();
            }
        }
    }
}
