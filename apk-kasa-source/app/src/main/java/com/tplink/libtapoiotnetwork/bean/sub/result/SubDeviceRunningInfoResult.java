package com.tplink.libtapoiotnetwork.bean.sub.result;

import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotBatteryInfo;
import java.util.ArrayList;
import java.util.List;
import qb0.a;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class SubDeviceRunningInfoResult extends DeviceRunningInfoResult {
    private transient boolean atLowBattery;

    @c(RobotBatteryInfo.BATTERY_PERCENTAGE)
    private Integer batteryPercentage;

    @c("bind_count")
    private int bindCount;

    @c(EnumTRVState.TRV_BOOST)
    private boolean boost;
    private String category;

    @c("current_humidity")
    private int currentHumidity;

    @c("current_humidity_exception")
    private int currentHumidityException;

    @c("current_temp")
    private float currentTemp;

    @c("current_temp_exception")
    private float currentTempException;

    @c("default_boost_time")
    private int defaultBoostTime;

    @c("default_hold_on_time")
    private int defaultHoldOnTime;

    @c("frost_protection_on")
    private boolean frostProtectionOn;

    @c("hidden")
    private boolean hidden;

    @c(EnumTRVState.TRV_HOLD_ON)
    private boolean holdOn;

    @c("in_alarm")
    private boolean inAlarm;

    @c("jamming_rssi")
    private Integer jammingRssi;

    @c("jamming_signal_level")
    private Integer jammingSignalLevel;

    @c("max_control_temp")
    private int maxControlTemp;

    @c("min_control_temp")
    private int minControlTemp;
    private String status;

    @c("target_temp")
    private int targetTemp;

    @c("temp_humidity_notification")
    private boolean tempHumNotification;

    @c("temp_offset")
    private int tempOffset;

    @c("temp_unit")
    private String tempUnit;

    @c("trigger_timestamp")
    private Long triggerTimestamp;

    @c("trv_states")
    private List<EnumTRVState> trvStates;

    @c("water_leak_status")
    private String waterLeakStatus;

    public SubDeviceRunningInfoResult(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.batteryPercentage = -1;
        boolean z11 = false;
        this.atLowBattery = false;
        this.fwVer = thingDetail.getFwVer();
        this.f67956ip = thingDetail.getIp();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("on");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.deviceOn = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty("temp_unit");
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.tempUnit = reportedValue2 instanceof String ? (String) reportedValue2 : DesiredStates.TEMP_UNIT_CELSIUS;
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("current_temp");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.currentTemp = reportedValue3 instanceof Number ? ((Number) reportedValue3).floatValue() : 0.0f;
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("current_humidity");
            if (thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                this.currentHumidity = reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("current_temp_exception");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.currentTempException = reportedValue5 instanceof Number ? ((Number) reportedValue5).floatValue() : 0.0f;
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty("current_humidity_exception");
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.currentHumidityException = reportedValue6 instanceof Number ? ((Number) reportedValue6).intValue() : 0;
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("target_temp");
            if (thingProperty7 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty7);
                this.targetTemp = reportedValue7 instanceof Number ? ((Number) reportedValue7).intValue() : 0;
            }
            ThingProperty thingProperty8 = thingModel.getThingProperty("min_control_temp");
            if (thingProperty8 != null) {
                Object reportedValue8 = thingShadowResult.getReportedValue(thingProperty8);
                this.minControlTemp = reportedValue8 instanceof Number ? ((Number) reportedValue8).intValue() : 0;
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("max_control_temp");
            if (thingProperty9 != null) {
                Object reportedValue9 = thingShadowResult.getReportedValue(thingProperty9);
                this.maxControlTemp = reportedValue9 instanceof Number ? ((Number) reportedValue9).intValue() : 0;
            }
            ThingProperty thingProperty10 = thingModel.getThingProperty("temp_offset");
            if (thingProperty10 != null) {
                Object reportedValue10 = thingShadowResult.getReportedValue(thingProperty10);
                this.tempOffset = reportedValue10 instanceof Number ? ((Number) reportedValue10).intValue() : 0;
            }
            ThingProperty thingProperty11 = thingModel.getThingProperty("frost_protection_on");
            if (thingProperty11 != null) {
                Object reportedValue11 = thingShadowResult.getReportedValue(thingProperty11);
                this.frostProtectionOn = (reportedValue11 instanceof Boolean) && ((Boolean) reportedValue11).booleanValue();
            }
            ThingProperty thingProperty12 = thingModel.getThingProperty("trv_states");
            if (thingProperty12 != null) {
                Object reportedValue12 = thingShadowResult.getReportedValue(thingProperty12);
                ArrayList arrayList = new ArrayList();
                if (reportedValue12 instanceof String[]) {
                    for (String str : (String[]) reportedValue12) {
                        EnumTRVState enumTRVStateFromString = EnumTRVState.fromString(str);
                        if (enumTRVStateFromString != null) {
                            arrayList.add(enumTRVStateFromString);
                        }
                    }
                }
                a.q("TRV", "enumTrvStates: " + b.k(arrayList));
                this.trvStates = arrayList;
                this.boost = arrayList.contains(EnumTRVState.BOOST);
                this.holdOn = this.trvStates.contains(EnumTRVState.HOLD_ON);
            }
            ThingProperty thingProperty13 = thingModel.getThingProperty("at_low_battery");
            if (thingProperty13 != null) {
                Object reportedValue13 = thingShadowResult.getReportedValue(thingProperty13);
                this.atLowBattery = (reportedValue13 instanceof Boolean) && ((Boolean) reportedValue13).booleanValue();
            }
            ThingProperty thingProperty14 = thingModel.getThingProperty("in_alarm");
            if (thingProperty14 != null) {
                Object reportedValue14 = thingShadowResult.getReportedValue(thingProperty14);
                this.inAlarm = (reportedValue14 instanceof Boolean) && ((Boolean) reportedValue14).booleanValue();
            }
            ThingProperty thingProperty15 = thingModel.getThingProperty("water_leak_status");
            if (thingProperty15 != null) {
                Object reportedValue15 = thingShadowResult.getReportedValue(thingProperty15);
                this.waterLeakStatus = reportedValue15 instanceof String ? (String) reportedValue15 : EnumWaterLeakStatus.NORMAL.getValue();
            }
            ThingProperty thingProperty16 = thingModel.getThingProperty("trigger_timestamp");
            if (thingProperty16 != null) {
                Object reportedValue16 = thingShadowResult.getReportedValue(thingProperty16);
                this.triggerTimestamp = Long.valueOf(reportedValue16 instanceof Number ? ((Number) reportedValue16).longValue() : 0L);
            }
            ThingProperty thingProperty17 = thingModel.getThingProperty(RobotBatteryInfo.BATTERY_PERCENTAGE);
            if (thingProperty17 != null) {
                Object reportedValue17 = thingShadowResult.getReportedValue(thingProperty17);
                this.batteryPercentage = Integer.valueOf(reportedValue17 instanceof Number ? ((Number) reportedValue17).intValue() : -1);
            }
            ThingProperty thingProperty18 = thingModel.getThingProperty("default_boost_time");
            if (thingProperty18 != null) {
                Object reportedValue18 = thingShadowResult.getReportedValue(thingProperty18);
                this.defaultBoostTime = reportedValue18 instanceof Number ? ((Number) reportedValue18).intValue() : 30;
            }
            ThingProperty thingProperty19 = thingModel.getThingProperty("default_hold_on_time");
            if (thingProperty19 != null) {
                Object reportedValue19 = thingShadowResult.getReportedValue(thingProperty19);
                this.defaultHoldOnTime = reportedValue19 instanceof Number ? ((Number) reportedValue19).intValue() : 0;
            }
            ThingProperty thingProperty20 = thingModel.getThingProperty("temp_humidity_notification");
            if (thingProperty20 != null) {
                Object reportedValue20 = thingShadowResult.getReportedValue(thingProperty20);
                this.tempHumNotification = (reportedValue20 instanceof Boolean) && ((Boolean) reportedValue20).booleanValue();
            }
            ThingProperty thingProperty21 = thingModel.getThingProperty("hidden");
            if (thingProperty21 != null) {
                Object reportedValue21 = thingShadowResult.getReportedValue(thingProperty21);
                if ((reportedValue21 instanceof Boolean) && ((Boolean) reportedValue21).booleanValue()) {
                    z11 = true;
                }
                this.hidden = z11;
            }
        }
    }

    public Integer getBatteryPercentage() {
        return this.batteryPercentage;
    }

    public int getBindCount() {
        return this.bindCount;
    }

    public String getCategory() {
        return this.category;
    }

    public int getCurrentHumidity() {
        return this.currentHumidity;
    }

    public int getCurrentHumidityException() {
        return this.currentHumidityException;
    }

    public float getCurrentTemp() {
        return this.currentTemp;
    }

    public float getCurrentTempException() {
        return this.currentTempException;
    }

    public Integer getDefaultBoostTime() {
        return Integer.valueOf(this.defaultBoostTime);
    }

    public Integer getDefaultHoldOnTime() {
        return Integer.valueOf(this.defaultHoldOnTime);
    }

    public Boolean getHidden() {
        return Boolean.valueOf(this.hidden);
    }

    public Integer getJammingRssi() {
        return this.jammingRssi;
    }

    public Integer getJammingSignalLevel() {
        return this.jammingSignalLevel;
    }

    public int getMaxControlTemp() {
        return this.maxControlTemp;
    }

    public int getMinControlTemp() {
        return this.minControlTemp;
    }

    public String getStatus() {
        return this.status;
    }

    public int getTargetTemp() {
        return this.targetTemp;
    }

    public Boolean getTempHumNotification() {
        return Boolean.valueOf(this.tempHumNotification);
    }

    public int getTempOffset() {
        return this.tempOffset;
    }

    public String getTempUnit() {
        return this.tempUnit;
    }

    public Long getTriggerTimestamp() {
        return this.triggerTimestamp;
    }

    public List<EnumTRVState> getTrvStates() {
        return this.trvStates;
    }

    public String getWaterLeakStatus() {
        return this.waterLeakStatus;
    }

    public boolean isAtLowBattery() {
        return this.atLowBattery;
    }

    public Boolean isBoost() {
        return Boolean.valueOf(this.boost);
    }

    public boolean isFrostProtectionOn() {
        return this.frostProtectionOn;
    }

    public Boolean isHoldOn() {
        return Boolean.valueOf(this.holdOn);
    }

    public boolean isInAlarm() {
        return this.inAlarm;
    }

    public void setAtLowBattery(boolean z11) {
        this.atLowBattery = z11;
    }

    public void setBindCount(int i11) {
        this.bindCount = i11;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setCurrentHumidity(int i11) {
        this.currentHumidity = i11;
    }

    public void setCurrentTemp(float f11) {
        this.currentTemp = f11;
    }

    public void setFrostProtectionOn(boolean z11) {
        this.frostProtectionOn = z11;
    }

    public void setInAlarm(boolean z11) {
        this.inAlarm = z11;
    }

    public void setJammingRssi(Integer num) {
        this.jammingRssi = num;
    }

    public void setJammingSignalLevel(Integer num) {
        this.jammingSignalLevel = num;
    }

    public void setMaxControlTemp(int i11) {
        this.maxControlTemp = i11;
    }

    public void setMinControlTemp(int i11) {
        this.minControlTemp = i11;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTargetTemp(int i11) {
        this.targetTemp = i11;
    }

    public void setTempOffset(int i11) {
        this.tempOffset = i11;
    }

    public void setTempUnit(String str) {
        this.tempUnit = str;
    }

    public void setTriggerTimestamp(Long l11) {
        this.triggerTimestamp = l11;
    }

    public void setTrvStates(List<EnumTRVState> list) {
        this.trvStates = list;
    }

    public void setWaterLeakStatus(String str) {
        this.waterLeakStatus = str;
    }
}
