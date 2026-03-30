package com.tplink.libtapoiotnetwork.bean.plug;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.plug.params.PlugDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.plug.result.PlugDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTPlugDevice extends LocalIoTBaseDevice {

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

    @c("on_time")
    private long onTime;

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

    public IoTPlugDevice() {
    }

    private boolean isSupportAutoOffV1() {
        return getComponentVersion(EnumIoTComponent.AUTO_OFF) == 1;
    }

    private boolean isSupportAutoOffV2() {
        return getComponentVersion(EnumIoTComponent.AUTO_OFF) == 2;
    }

    private boolean shouldUpdateAutoOffRemainTime(@Nullable String str, @Nullable String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.equals(str, str2)) ? false : true;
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

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public DeviceInfoParams getDeviceInfoParams() {
        PlugDeviceInfoParams plugDeviceInfoParams = new PlugDeviceInfoParams();
        plugDeviceInfoParams.setNickname(this.nickname);
        plugDeviceInfoParams.setLocation(this.location);
        plugDeviceInfoParams.setAvatar(this.avatar);
        plugDeviceInfoParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        plugDeviceInfoParams.setLongitude(this.longitude);
        plugDeviceInfoParams.setLatitude(this.latitude);
        plugDeviceInfoParams.setLedEnable(Boolean.valueOf(this.ledEnable));
        plugDeviceInfoParams.setBrightness(Integer.valueOf(this.brightness));
        plugDeviceInfoParams.setDefaultStates(this.defaultStates);
        return plugDeviceInfoParams;
    }

    public int getMaxPower() {
        return this.maxPower;
    }

    public long getOnTime() {
        return this.onTime;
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
        if (isSupportAutoOffV2()) {
            this.autoOffEndTime = ((int) (System.currentTimeMillis() / 1000)) + i11;
        }
    }

    public void setAutoOffStatus(String str) {
        this.autoOffStatus = str;
    }

    public void setBrightness(int i11) {
        this.brightness = i11;
    }

    public void setCurrentPower(int i11) {
        this.currentPower = i11;
    }

    public void setLedEnable(boolean z11) {
        this.ledEnable = z11;
    }

    public void setMaxPower(int i11) {
        this.maxPower = i11;
    }

    public void setOnTime(long j11) {
        this.onTime = j11;
    }

    public void setOverheatStatus(String str) {
        this.overheatStatus = str;
    }

    public void setPowerProtectionStatus(String str) {
        this.powerProtectionStatus = str;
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

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        super.updateDeviceInfoParam(deviceInfoParams);
        if (deviceInfoParams instanceof PlugDeviceInfoParams) {
            PlugDeviceInfoParams plugDeviceInfoParams = (PlugDeviceInfoParams) deviceInfoParams;
            if (plugDeviceInfoParams.getLedEnable() != null) {
                this.ledEnable = plugDeviceInfoParams.getLedEnable().booleanValue();
            }
            if (plugDeviceInfoParams.getBrightness() != null) {
                this.brightness = plugDeviceInfoParams.getBrightness().intValue();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        super.updateDeviceRunningInfo(deviceRunningInfoResult, z11);
        if (deviceRunningInfoResult != null) {
            this.onTime = deviceRunningInfoResult.getOnTime();
        }
        if (deviceRunningInfoResult instanceof PlugDeviceRunningInfoResult) {
            PlugDeviceRunningInfoResult plugDeviceRunningInfoResult = (PlugDeviceRunningInfoResult) deviceRunningInfoResult;
            this.ledEnable = plugDeviceRunningInfoResult.isLedEnable();
            this.timeUsageToday = plugDeviceRunningInfoResult.getTimeUsageToday();
            this.timeUsagePast7 = plugDeviceRunningInfoResult.getTimeUsagePast7();
            this.timeUsagePast30 = plugDeviceRunningInfoResult.getTimeUsagePast30();
            String str = this.autoOffStatus;
            this.autoOffStatus = plugDeviceRunningInfoResult.getAutoOffStatus();
            if (!isSupportAutoOffV2()) {
                this.autoOffEndTime = plugDeviceRunningInfoResult.getAutoOffEndTime();
            } else if (z11) {
                int autoOffRemainTime = plugDeviceRunningInfoResult.getAutoOffRemainTime();
                if (shouldUpdateAutoOffRemainTime(str, this.autoOffStatus)) {
                    setAutoOffRemainTime(autoOffRemainTime);
                }
            } else {
                setAutoOffRemainTime(plugDeviceRunningInfoResult.getAutoOffRemainTime());
            }
            this.powerProtectionStatus = plugDeviceRunningInfoResult.getPowerProtectionStatus();
            this.maxPower = plugDeviceRunningInfoResult.getMaxPower();
            this.currentPower = plugDeviceRunningInfoResult.getCurrentPower();
            this.brightness = plugDeviceRunningInfoResult.getBrightness();
            this.overheatStatus = plugDeviceRunningInfoResult.getOverheatStatus();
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
            String str = this.autoOffStatus;
            if (map.containsKey("auto_off_status")) {
                Object obj2 = map.get("auto_off_status");
                this.autoOffStatus = obj2 instanceof String ? (String) obj2 : null;
            }
            if (isSupportAutoOffV1() && map.containsKey("auto_off_end_time")) {
                Object obj3 = map.get("auto_off_end_time");
                this.autoOffEndTime = obj3 instanceof Number ? ((Number) obj3).intValue() : 0;
            }
            if (isSupportAutoOffV2() && map.containsKey("auto_off_remain_time")) {
                Object obj4 = map.get("auto_off_remain_time");
                int iIntValue = obj4 instanceof Number ? ((Number) obj4).intValue() : 0;
                if (shouldUpdateAutoOffRemainTime(str, this.autoOffStatus)) {
                    setAutoOffRemainTime(iIntValue);
                }
            }
            if (map.containsKey("power_protection_status")) {
                Object obj5 = map.get("power_protection_status");
                this.powerProtectionStatus = obj5 instanceof String ? (String) obj5 : EnumPowerProtectionStatus.NORMAL.getValue();
            }
            if (map.containsKey("current_power")) {
                Object obj6 = map.get("current_power");
                this.currentPower = obj6 instanceof Number ? ((Number) obj6).intValue() : 0;
            }
            if (map.containsKey("max_power")) {
                Object obj7 = map.get("max_power");
                this.maxPower = obj7 instanceof Number ? ((Number) obj7).intValue() : 0;
            }
            if (map.containsKey(DefaultStatesBean.KEY_BRIGHTNESS)) {
                Object obj8 = map.get(DefaultStatesBean.KEY_BRIGHTNESS);
                this.brightness = obj8 instanceof Number ? ((Number) obj8).intValue() : 0;
            }
            if (map.containsKey("overheat_status")) {
                Object obj9 = map.get("overheat_status");
                this.overheatStatus = obj9 instanceof String ? (String) obj9 : "normal";
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateInfo(LocalIoTBaseDevice localIoTBaseDevice) {
        super.updateInfo(localIoTBaseDevice);
        if (localIoTBaseDevice instanceof IoTPlugDevice) {
            IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) localIoTBaseDevice;
            setAutoOffRemainTime(ioTPlugDevice.getAutoOffRemainTime());
            setAutoOffEndTime(ioTPlugDevice.getAutoOffEndTime());
        }
    }

    public IoTPlugDevice(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.deviceId = thingShadowResult.getThingName();
        this.type = thingDetail.getDeviceType();
        this.model = thingDetail.getModel();
        this.ssid = thingDetail.getSsid();
        this.mac = thingDetail.getMac();
        this.hwVer = thingDetail.getHwVer();
        this.hwId = thingDetail.getHwId();
        this.fwVer = thingDetail.getFwVer();
        this.fwId = thingDetail.getFwId();
        this.oemId = thingDetail.getOemId();
        this.f67954ip = thingDetail.getIp();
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
        this.defaultStates = (DefaultStatesBean) b.a(thingSetting.getDefaultStates(), DefaultStatesBean.class);
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("on");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.deviceOn = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            String str = this.autoOffStatus;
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
            if (isSupportAutoOffV2() && thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                int iIntValue = reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0;
                if (shouldUpdateAutoOffRemainTime(str, this.autoOffStatus)) {
                    setAutoOffRemainTime(iIntValue);
                }
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("power_protection_status");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.powerProtectionStatus = reportedValue5 instanceof String ? (String) reportedValue5 : EnumPowerProtectionStatus.NORMAL.getValue();
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty("current_power");
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.currentPower = reportedValue6 instanceof Number ? ((Number) reportedValue6).intValue() : 0;
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("max_power");
            if (thingProperty7 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty7);
                this.maxPower = reportedValue7 instanceof Number ? ((Number) reportedValue7).intValue() : 0;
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
}
