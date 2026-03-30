package com.tplink.libtapoiotnetwork.bean.sub;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.sub.result.SubDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotBatteryInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import qb0.a;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTSubDevice extends LocalIoTBaseDevice {
    public static final String STATUS_OFFLINE = "offline";
    public static final String STATUS_ONLINE = "online";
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
    private transient long latestLogTimestamp;

    @c("max_control_temp")
    private int maxControlTemp;

    @c("min_control_temp")
    private int minControlTemp;

    @c("original_device_id")
    private String originalDeviceId;
    private int position;

    @c("slot_number")
    private int slotNumber;
    private String status;

    @c("target_temp")
    private int targetTemp;

    @c("temp_humidity_notification")
    private boolean tempHumNotification;

    @c("temp_offset")
    private int tempOffset;

    @c("temp_unit")
    private String tempUnit;
    private String triggerEvent;

    @c("trigger_timestamp")
    private Long triggerTimestamp;

    @c("trv_states")
    private List<EnumTRVState> trvStates;

    @c("water_leak_status")
    private String waterLeakStatus;

    public IoTSubDevice() {
        this.batteryPercentage = -1;
        this.latestLogTimestamp = -1L;
        this.atLowBattery = false;
    }

    public Integer getBatteryPercentage() {
        return this.batteryPercentage;
    }

    public int getBindCount() {
        return this.bindCount;
    }

    public boolean getBoost() {
        return this.boost;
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

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public DeviceInfoParams getDeviceInfoParams() {
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setNickname(this.nickname);
        subDeviceInfoParams.setAvatar(this.avatar);
        subDeviceInfoParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        subDeviceInfoParams.setLongitude(this.longitude);
        subDeviceInfoParams.setLatitude(this.latitude);
        subDeviceInfoParams.setTempUnit(this.tempUnit);
        subDeviceInfoParams.setTargetTemp(Integer.valueOf(this.targetTemp));
        subDeviceInfoParams.setTempOffset(Integer.valueOf(this.tempOffset));
        subDeviceInfoParams.setFrostProtectionOn(Boolean.valueOf(this.frostProtectionOn));
        subDeviceInfoParams.setMinControlTemp(Integer.valueOf(this.minControlTemp));
        subDeviceInfoParams.setMaxControlTemp(Integer.valueOf(this.maxControlTemp));
        subDeviceInfoParams.setInAlarm(Boolean.valueOf(this.inAlarm));
        subDeviceInfoParams.setWaterLeakStatus(this.waterLeakStatus);
        subDeviceInfoParams.setBoost(Boolean.valueOf(this.boost));
        subDeviceInfoParams.setHoldOn(Boolean.valueOf(this.holdOn));
        subDeviceInfoParams.setDefaultBoostTime(Integer.valueOf(this.defaultBoostTime));
        subDeviceInfoParams.setDefaultHoldOnTime(Integer.valueOf(this.defaultHoldOnTime));
        subDeviceInfoParams.setTempHumNotification(Boolean.valueOf(this.tempHumNotification));
        subDeviceInfoParams.setHidden(Boolean.valueOf(this.hidden));
        return subDeviceInfoParams;
    }

    public EnumTemperatureUnit getEnumTempUnit() {
        return EnumTemperatureUnit.fromString(getTempUnit());
    }

    public boolean getHidden() {
        return this.hidden;
    }

    public boolean getHoldOn() {
        return this.holdOn;
    }

    public Integer getJammingRssi() {
        return this.jammingRssi;
    }

    public Integer getJammingSignalLevel() {
        return this.jammingSignalLevel;
    }

    public long getLatestLogTimestamp() {
        return this.latestLogTimestamp;
    }

    public int getMaxControlTemp() {
        return this.maxControlTemp;
    }

    public int getMinControlTemp() {
        return this.minControlTemp;
    }

    public String getOriginalDeviceId() {
        return this.originalDeviceId;
    }

    public int getPosition() {
        return this.position;
    }

    public int getSlotNumber() {
        return this.slotNumber;
    }

    public String getStatus() {
        return this.status;
    }

    public int getTargetTemp() {
        return this.targetTemp;
    }

    public boolean getTempHumNotification() {
        return this.tempHumNotification;
    }

    public int getTempOffset() {
        return this.tempOffset;
    }

    public String getTempUnit() {
        return this.tempUnit;
    }

    public String getTriggerEvent() {
        return this.triggerEvent;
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

    public boolean isFrostProtectionOn() {
        return this.frostProtectionOn;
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

    public void setBoost(boolean z11) {
        this.boost = z11;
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

    public void setHidden(boolean z11) {
        this.hidden = z11;
    }

    public void setHoldOn(boolean z11) {
        this.holdOn = z11;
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

    public void setLatestLogTimestamp(long j11) {
        this.latestLogTimestamp = j11;
    }

    public void setMaxControlTemp(int i11) {
        this.maxControlTemp = i11;
    }

    public void setMinControlTemp(int i11) {
        this.minControlTemp = i11;
    }

    public void setOriginalDeviceId(String str) {
        this.originalDeviceId = str;
    }

    public void setPosition(int i11) {
        this.position = i11;
    }

    public void setSlotNumber(int i11) {
        this.slotNumber = i11;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTargetTemp(int i11) {
        this.targetTemp = i11;
    }

    public void setTempHumNotification(boolean z11) {
        a.d("nnnnn", "set tempHumNotification = " + z11);
        this.tempHumNotification = z11;
    }

    public void setTempOffset(int i11) {
        this.tempOffset = i11;
    }

    public void setTempUnit(String str) {
        this.tempUnit = str;
    }

    public void setTriggerEvent(String str) {
        this.triggerEvent = str;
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

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        super.updateDeviceInfoParam(deviceInfoParams);
        if (deviceInfoParams instanceof SubDeviceInfoParams) {
            SubDeviceInfoParams subDeviceInfoParams = (SubDeviceInfoParams) deviceInfoParams;
            if (subDeviceInfoParams.getTempUnit() != null) {
                this.tempUnit = subDeviceInfoParams.getTempUnit();
            }
            if (subDeviceInfoParams.getTargetTemp() != null) {
                this.targetTemp = subDeviceInfoParams.getTargetTemp().intValue();
            }
            if (subDeviceInfoParams.getTempOffset() != null) {
                this.tempOffset = subDeviceInfoParams.getTempOffset().intValue();
            }
            if (subDeviceInfoParams.getFrostProtectionOn() != null) {
                this.frostProtectionOn = subDeviceInfoParams.getFrostProtectionOn().booleanValue();
            }
            if (subDeviceInfoParams.getMinControlTemp() != null) {
                this.minControlTemp = subDeviceInfoParams.getMinControlTemp().intValue();
            }
            if (subDeviceInfoParams.getMaxControlTemp() != null) {
                this.maxControlTemp = subDeviceInfoParams.getMaxControlTemp().intValue();
            }
            if (subDeviceInfoParams.getInAlarm() != null) {
                this.inAlarm = subDeviceInfoParams.getInAlarm().booleanValue();
            }
            if (subDeviceInfoParams.getWaterLeakStatus() != null) {
                this.waterLeakStatus = subDeviceInfoParams.getWaterLeakStatus();
            }
            if (subDeviceInfoParams.getBoost() != null) {
                this.boost = subDeviceInfoParams.getBoost().booleanValue();
            }
            if (subDeviceInfoParams.getHoldOn() != null) {
                this.holdOn = subDeviceInfoParams.getHoldOn().booleanValue();
            }
            if (subDeviceInfoParams.getDefaultBoostTime() != null) {
                this.defaultBoostTime = subDeviceInfoParams.getDefaultBoostTime().intValue();
            }
            if (subDeviceInfoParams.getDefaultHoldOnTime() != null) {
                this.defaultHoldOnTime = subDeviceInfoParams.getDefaultHoldOnTime().intValue();
            }
            if (subDeviceInfoParams.getTempHumNotification() != null) {
                this.tempHumNotification = subDeviceInfoParams.getTempHumNotification().booleanValue();
            }
            if (subDeviceInfoParams.getHidden() != null) {
                this.hidden = subDeviceInfoParams.getHidden().booleanValue();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        if (deviceRunningInfoResult != null) {
            if (!TextUtils.isEmpty(deviceRunningInfoResult.getFwVer())) {
                this.fwVer = deviceRunningInfoResult.getFwVer();
            }
            this.nickname = deviceRunningInfoResult.getNickname();
            this.avatar = deviceRunningInfoResult.getAvatar();
            this.deviceOn = deviceRunningInfoResult.isDeviceOn();
            this.overheated = deviceRunningInfoResult.isOverheated();
            this.hasSetLocationInfo = deviceRunningInfoResult.isHasSetLocationInfo();
            if (deviceRunningInfoResult.getLongitude() != null && deviceRunningInfoResult.getLatitude() != null) {
                this.longitude = deviceRunningInfoResult.getLongitude();
                this.latitude = deviceRunningInfoResult.getLatitude();
            }
            this.lang = deviceRunningInfoResult.getLang();
            this.defaultStates = deviceRunningInfoResult.getDefaultStates();
            if (!z11) {
                this.rssi = deviceRunningInfoResult.getRssi();
                this.signalLevel = deviceRunningInfoResult.getSignalLevel();
            }
        }
        if (deviceRunningInfoResult instanceof SubDeviceRunningInfoResult) {
            SubDeviceRunningInfoResult subDeviceRunningInfoResult = (SubDeviceRunningInfoResult) deviceRunningInfoResult;
            if (z11) {
                this.atLowBattery = subDeviceRunningInfoResult.isAtLowBattery();
            }
            if (!TextUtils.isEmpty(subDeviceRunningInfoResult.getStatus())) {
                this.status = subDeviceRunningInfoResult.getStatus();
            }
            if (!z11) {
                this.jammingSignalLevel = subDeviceRunningInfoResult.getJammingSignalLevel();
                this.jammingRssi = subDeviceRunningInfoResult.getJammingRssi();
            }
            this.bindCount = subDeviceRunningInfoResult.getBindCount();
            this.tempUnit = subDeviceRunningInfoResult.getTempUnit();
            this.currentTemp = subDeviceRunningInfoResult.getCurrentTemp();
            this.currentHumidity = subDeviceRunningInfoResult.getCurrentHumidity();
            this.currentTempException = subDeviceRunningInfoResult.getCurrentTempException();
            this.currentHumidityException = subDeviceRunningInfoResult.getCurrentHumidityException();
            this.targetTemp = subDeviceRunningInfoResult.getTargetTemp();
            this.minControlTemp = subDeviceRunningInfoResult.getMinControlTemp();
            this.maxControlTemp = subDeviceRunningInfoResult.getMaxControlTemp();
            this.tempOffset = subDeviceRunningInfoResult.getTempOffset();
            this.frostProtectionOn = subDeviceRunningInfoResult.isFrostProtectionOn();
            this.trvStates = subDeviceRunningInfoResult.getTrvStates();
            this.inAlarm = subDeviceRunningInfoResult.isInAlarm();
            this.waterLeakStatus = subDeviceRunningInfoResult.getWaterLeakStatus();
            this.triggerTimestamp = subDeviceRunningInfoResult.getTriggerTimestamp();
            this.batteryPercentage = subDeviceRunningInfoResult.getBatteryPercentage();
            if (z11) {
                this.boost = this.trvStates.contains(EnumTRVState.BOOST);
                this.holdOn = this.trvStates.contains(EnumTRVState.HOLD_ON);
            } else {
                this.boost = subDeviceRunningInfoResult.isBoost().booleanValue();
                this.holdOn = subDeviceRunningInfoResult.isHoldOn().booleanValue();
            }
            this.defaultBoostTime = subDeviceRunningInfoResult.getDefaultBoostTime().intValue();
            this.defaultHoldOnTime = subDeviceRunningInfoResult.getDefaultHoldOnTime().intValue();
            if (!z11) {
                this.tempHumNotification = subDeviceRunningInfoResult.getTempHumNotification().booleanValue();
            }
            this.hidden = subDeviceRunningInfoResult.getHidden().booleanValue();
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceShadow(Map<String, Object> map) {
        super.updateDeviceShadow(map);
        if (map != null) {
            if (map.containsKey("on")) {
                Object obj = map.get("on");
                this.deviceOn = (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            }
            if (map.containsKey("at_low_battery")) {
                Object obj2 = map.get("at_low_battery");
                this.atLowBattery = (obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue();
            }
            if (map.containsKey("temp_unit")) {
                Object obj3 = map.get("temp_unit");
                this.tempUnit = obj3 instanceof String ? (String) obj3 : DesiredStates.TEMP_UNIT_CELSIUS;
            }
            if (map.containsKey("current_temp")) {
                Object obj4 = map.get("current_temp");
                this.currentTemp = obj4 instanceof Number ? ((Number) obj4).floatValue() : 0.0f;
            }
            if (map.containsKey("current_humidity")) {
                Object obj5 = map.get("current_humidity");
                this.currentHumidity = obj5 instanceof Number ? ((Number) obj5).intValue() : 0;
            }
            if (map.containsKey("current_temp_exception")) {
                Object obj6 = map.get("current_temp_exception");
                this.currentTempException = obj6 instanceof Number ? ((Number) obj6).floatValue() : 0.0f;
            }
            if (map.containsKey("current_humidity_exception")) {
                Object obj7 = map.get("current_humidity_exception");
                this.currentHumidityException = obj7 instanceof Number ? ((Number) obj7).intValue() : 0;
            }
            if (map.containsKey("target_temp")) {
                Object obj8 = map.get("target_temp");
                this.targetTemp = obj8 instanceof Number ? ((Number) obj8).intValue() : 0;
            }
            if (map.containsKey("temp_offset")) {
                Object obj9 = map.get("temp_offset");
                this.tempOffset = obj9 instanceof Number ? ((Number) obj9).intValue() : 0;
            }
            if (map.containsKey("min_control_temp")) {
                Object obj10 = map.get("min_control_temp");
                this.minControlTemp = obj10 instanceof Number ? ((Number) obj10).intValue() : 0;
            }
            if (map.containsKey("max_control_temp")) {
                Object obj11 = map.get("max_control_temp");
                this.maxControlTemp = obj11 instanceof Number ? ((Number) obj11).intValue() : 0;
            }
            if (map.containsKey("frost_protection_on")) {
                Object obj12 = map.get("frost_protection_on");
                this.frostProtectionOn = (obj12 instanceof Boolean) && ((Boolean) obj12).booleanValue();
            }
            if (map.containsKey("trv_states")) {
                Object obj13 = map.get("trv_states");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (obj13 instanceof String[]) {
                    arrayList2.addAll(Arrays.asList((String[]) obj13));
                } else if (obj13 instanceof List) {
                    for (Object obj14 : (List) obj13) {
                        if (obj14 instanceof String) {
                            arrayList2.add((String) obj14);
                        }
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    EnumTRVState enumTRVStateFromString = EnumTRVState.fromString((String) it.next());
                    if (enumTRVStateFromString != null) {
                        arrayList.add(enumTRVStateFromString);
                    }
                }
                this.trvStates = arrayList;
                this.boost = arrayList.contains(EnumTRVState.BOOST);
                this.holdOn = this.trvStates.contains(EnumTRVState.HOLD_ON);
                a.q("TRV", "enumTrvStates: " + b.k(arrayList));
            }
            if (map.containsKey("in_alarm")) {
                Object obj15 = map.get("in_alarm");
                this.inAlarm = (obj15 instanceof Boolean) && ((Boolean) obj15).booleanValue();
            }
            if (map.containsKey("water_leak_status")) {
                Object obj16 = map.get("water_leak_status");
                this.waterLeakStatus = obj16 instanceof String ? (String) obj16 : EnumWaterLeakStatus.NORMAL.getValue();
            }
            if (map.containsKey("trigger_timestamp")) {
                Object obj17 = map.get("trigger_timestamp");
                this.triggerTimestamp = Long.valueOf(obj17 instanceof Number ? ((Number) obj17).longValue() : 0L);
            }
            if (map.containsKey(RobotBatteryInfo.BATTERY_PERCENTAGE)) {
                Object obj18 = map.get(RobotBatteryInfo.BATTERY_PERCENTAGE);
                this.batteryPercentage = Integer.valueOf(obj18 instanceof Number ? ((Number) obj18).intValue() : -1);
            }
            if (map.containsKey("default_boost_time")) {
                Object obj19 = map.get("default_boost_time");
                this.defaultBoostTime = obj19 instanceof Number ? ((Number) obj19).intValue() : 30;
            }
            if (map.containsKey("default_hold_on_time")) {
                Object obj20 = map.get("default_hold_on_time");
                this.defaultHoldOnTime = obj20 instanceof Number ? ((Number) obj20).intValue() : 0;
            }
            if (map.containsKey("temp_humidity_notification")) {
                Object obj21 = map.get("temp_humidity_notification");
                this.tempHumNotification = (obj21 instanceof Boolean) && ((Boolean) obj21).booleanValue();
            }
            if (map.containsKey("hidden")) {
                Object obj22 = map.get("hidden");
                this.hidden = (obj22 instanceof Boolean) && ((Boolean) obj22).booleanValue();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateThingRealTimeInfo(ThingRealTimeInfo thingRealTimeInfo) {
        super.updateThingRealTimeInfo(thingRealTimeInfo);
        if (thingRealTimeInfo != null) {
            this.jammingSignalLevel = thingRealTimeInfo.getJammingSignalLevel();
            this.jammingRssi = thingRealTimeInfo.getJammingRssi();
        }
    }

    public IoTSubDevice(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.batteryPercentage = -1;
        this.latestLogTimestamp = -1L;
        boolean z11 = false;
        this.atLowBattery = false;
        this.deviceId = thingShadowResult.getThingName();
        this.type = thingDetail.getDeviceType();
        this.model = thingDetail.getModel();
        this.mac = thingDetail.getMac();
        this.hwVer = thingDetail.getHwVer();
        this.hwId = thingDetail.getHwId();
        this.fwVer = thingDetail.getFwVer();
        this.fwId = thingDetail.getFwId();
        this.oemId = thingDetail.getOemId();
        this.originalDeviceId = thingDetail.getOriginalThingName();
        this.slotNumber = thingDetail.getSlotNumber();
        this.position = thingDetail.getPosition();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        this.timeDiff = thingSetting.getTimeDiff().intValue();
        this.region = thingSetting.getRegion();
        this.lang = thingSetting.getLang();
        this.specs = thingSetting.getSpecs();
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("on");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.deviceOn = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty("at_low_battery");
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.atLowBattery = (reportedValue2 instanceof Boolean) && ((Boolean) reportedValue2).booleanValue();
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("temp_unit");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.tempUnit = reportedValue3 instanceof String ? (String) reportedValue3 : DesiredStates.TEMP_UNIT_CELSIUS;
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("current_temp");
            if (thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                this.currentTemp = reportedValue4 instanceof Number ? ((Number) reportedValue4).floatValue() : 0.0f;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("current_humidity");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.currentHumidity = reportedValue5 instanceof Number ? ((Number) reportedValue5).intValue() : 0;
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty("current_temp_exception");
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.currentTempException = reportedValue6 instanceof Number ? ((Number) reportedValue6).floatValue() : 0.0f;
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("current_humidity_exception");
            if (thingProperty7 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty7);
                this.currentHumidityException = reportedValue7 instanceof Number ? ((Number) reportedValue7).intValue() : 0;
            }
            ThingProperty thingProperty8 = thingModel.getThingProperty("target_temp");
            if (thingProperty8 != null) {
                Object reportedValue8 = thingShadowResult.getReportedValue(thingProperty8);
                this.targetTemp = reportedValue8 instanceof Number ? ((Number) reportedValue8).intValue() : 0;
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("min_control_temp");
            if (thingProperty9 != null) {
                Object reportedValue9 = thingShadowResult.getReportedValue(thingProperty9);
                this.minControlTemp = reportedValue9 instanceof Number ? ((Number) reportedValue9).intValue() : 0;
            }
            ThingProperty thingProperty10 = thingModel.getThingProperty("max_control_temp");
            if (thingProperty10 != null) {
                Object reportedValue10 = thingShadowResult.getReportedValue(thingProperty10);
                this.maxControlTemp = reportedValue10 instanceof Number ? ((Number) reportedValue10).intValue() : 0;
            }
            ThingProperty thingProperty11 = thingModel.getThingProperty("temp_offset");
            if (thingProperty11 != null) {
                Object reportedValue11 = thingShadowResult.getReportedValue(thingProperty11);
                this.tempOffset = reportedValue11 instanceof Number ? ((Number) reportedValue11).intValue() : 0;
            }
            ThingProperty thingProperty12 = thingModel.getThingProperty("frost_protection_on");
            if (thingProperty12 != null) {
                Object reportedValue12 = thingShadowResult.getReportedValue(thingProperty12);
                this.frostProtectionOn = (reportedValue12 instanceof Boolean) && ((Boolean) reportedValue12).booleanValue();
            }
            ThingProperty thingProperty13 = thingModel.getThingProperty("trv_states");
            if (thingProperty13 != null) {
                Object reportedValue13 = thingShadowResult.getReportedValue(thingProperty13);
                ArrayList arrayList = new ArrayList();
                if (reportedValue13 instanceof String[]) {
                    for (String str : (String[]) reportedValue13) {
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
}
