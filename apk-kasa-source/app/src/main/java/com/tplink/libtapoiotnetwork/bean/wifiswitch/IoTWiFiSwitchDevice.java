package com.tplink.libtapoiotnetwork.bean.wifiswitch;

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
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.BrightnessBean;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.WiFiSwitchDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import java.util.List;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTWiFiSwitchDevice extends LocalIoTBaseDevice {

    @c("auto_off_end_time")
    private int autoOffEndTime;

    @c("auto_off_remain_time")
    private int autoOffRemainTime;

    @c("auto_off_status")
    private String autoOffStatus;
    protected int brightness;
    private String category;

    @c("fan_sleep_mode_on")
    private boolean fanSleepModeOn;

    @c("fan_speed_level")
    private int fanSpeedLevel;

    @c("led_off")
    private int ledStatus;

    @c("original_device_id")
    private String originalDeviceId;

    @c("overheat_status")
    protected String overheatStatus;

    @c("preset_state")
    private List<BrightnessBean> presetState;

    @c("smart_switch_state")
    private boolean smartSwitchState;

    public IoTWiFiSwitchDevice() {
    }

    private boolean isSupportAutoOffV1() {
        return getComponentVersion(EnumIoTComponent.AUTO_OFF) == 1;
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

    public String getCategory() {
        return this.category;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public DeviceInfoParams getDeviceInfoParams() {
        WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = new WiFiSwitchDeviceInfoParams();
        wiFiSwitchDeviceInfoParams.setNickname(this.nickname);
        wiFiSwitchDeviceInfoParams.setAvatar(this.avatar);
        wiFiSwitchDeviceInfoParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        wiFiSwitchDeviceInfoParams.setLongitude(this.longitude);
        wiFiSwitchDeviceInfoParams.setLatitude(this.latitude);
        wiFiSwitchDeviceInfoParams.setBrightness(Integer.valueOf(this.brightness));
        wiFiSwitchDeviceInfoParams.setDefaultStates(this.defaultStates);
        return wiFiSwitchDeviceInfoParams;
    }

    public int getFanSpeedLevel() {
        return this.fanSpeedLevel;
    }

    public int getLedStatus() {
        return this.ledStatus;
    }

    public String getOriginalDeviceId() {
        return this.originalDeviceId;
    }

    public String getOverheatStatus() {
        return this.overheatStatus;
    }

    public List<BrightnessBean> getPresetState() {
        return this.presetState;
    }

    public boolean getSmartSwitchState() {
        return this.smartSwitchState;
    }

    public boolean isFanSleepModeOn() {
        return this.fanSleepModeOn;
    }

    public boolean isSupportAutoOffV2() {
        return getComponentVersion(EnumIoTComponent.AUTO_OFF) == 2;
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

    public void setCategory(String str) {
        this.category = str;
    }

    public void setFanSleepModeOn(boolean z11) {
        this.fanSleepModeOn = z11;
    }

    public void setFanSpeedLevel(int i11) {
        this.fanSpeedLevel = i11;
    }

    public void setLedStatus(int i11) {
        this.ledStatus = i11;
    }

    public void setOriginalDeviceId(String str) {
        this.originalDeviceId = str;
    }

    public void setOverheatStatus(String str) {
        this.overheatStatus = str;
    }

    public void setPresetState(List<BrightnessBean> list) {
        this.presetState = list;
    }

    public void setSmartSwitchState(boolean z11) {
        this.smartSwitchState = z11;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        super.updateDeviceInfoParam(deviceInfoParams);
        if (deviceInfoParams instanceof WiFiSwitchDeviceInfoParams) {
            WiFiSwitchDeviceInfoParams wiFiSwitchDeviceInfoParams = (WiFiSwitchDeviceInfoParams) deviceInfoParams;
            if (wiFiSwitchDeviceInfoParams.getBrightness() != null) {
                this.brightness = wiFiSwitchDeviceInfoParams.getBrightness().intValue();
            }
            if (wiFiSwitchDeviceInfoParams.getFanSpeedLevel() != null) {
                this.fanSpeedLevel = wiFiSwitchDeviceInfoParams.getFanSpeedLevel().intValue();
            }
            if (wiFiSwitchDeviceInfoParams.getFanSleepModeOn() != null) {
                this.fanSleepModeOn = wiFiSwitchDeviceInfoParams.getFanSleepModeOn().booleanValue();
            }
            if (wiFiSwitchDeviceInfoParams.getSmartSwitchState() != null) {
                this.smartSwitchState = wiFiSwitchDeviceInfoParams.getSmartSwitchState().booleanValue();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        super.updateDeviceRunningInfo(deviceRunningInfoResult, z11);
        if (deviceRunningInfoResult instanceof WiFiSwitchDeviceRunningInfoResult) {
            WiFiSwitchDeviceRunningInfoResult wiFiSwitchDeviceRunningInfoResult = (WiFiSwitchDeviceRunningInfoResult) deviceRunningInfoResult;
            this.brightness = wiFiSwitchDeviceRunningInfoResult.getBrightness();
            this.overheatStatus = wiFiSwitchDeviceRunningInfoResult.getOverheatStatus();
            this.fanSpeedLevel = wiFiSwitchDeviceRunningInfoResult.getFanSpeedLevel();
            this.fanSleepModeOn = wiFiSwitchDeviceRunningInfoResult.isFanSleepModeOn();
            String str = this.autoOffStatus;
            this.autoOffStatus = wiFiSwitchDeviceRunningInfoResult.getAutoOffStatus();
            if (!isSupportAutoOffV2()) {
                this.autoOffEndTime = wiFiSwitchDeviceRunningInfoResult.getAutoOffEndTime();
            } else if (z11) {
                int autoOffRemainTime = wiFiSwitchDeviceRunningInfoResult.getAutoOffRemainTime();
                if (shouldUpdateAutoOffRemainTime(str, this.autoOffStatus)) {
                    setAutoOffRemainTime(autoOffRemainTime);
                }
            } else {
                setAutoOffRemainTime(wiFiSwitchDeviceRunningInfoResult.getAutoOffRemainTime());
            }
            this.smartSwitchState = wiFiSwitchDeviceRunningInfoResult.getSmartSwitchState();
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
            if (map.containsKey(DefaultStatesBean.KEY_BRIGHTNESS)) {
                Object obj2 = map.get(DefaultStatesBean.KEY_BRIGHTNESS);
                this.brightness = obj2 instanceof Number ? ((Number) obj2).intValue() : 0;
            }
            if (map.containsKey("overheat_status")) {
                Object obj3 = map.get("overheat_status");
                this.overheatStatus = obj3 instanceof String ? (String) obj3 : "normal";
            }
            if (map.containsKey("speed_level")) {
                Object obj4 = map.get("speed_level");
                this.fanSpeedLevel = obj4 instanceof Number ? ((Number) obj4).intValue() : 0;
            }
            if (map.containsKey("sleep_mode")) {
                Object obj5 = map.get("sleep_mode");
                this.fanSleepModeOn = obj5 instanceof Boolean ? ((Boolean) obj5).booleanValue() : false;
            }
            String str = this.autoOffStatus;
            if (map.containsKey("auto_off_status")) {
                Object obj6 = map.get("auto_off_status");
                this.autoOffStatus = obj6 instanceof String ? (String) obj6 : null;
            }
            if (isSupportAutoOffV1() && map.containsKey("auto_off_end_time")) {
                Object obj7 = map.get("auto_off_end_time");
                this.autoOffEndTime = obj7 instanceof Number ? ((Number) obj7).intValue() : 0;
            }
            if (isSupportAutoOffV2() && map.containsKey("auto_off_remain_time")) {
                Object obj8 = map.get("auto_off_remain_time");
                int iIntValue = obj8 instanceof Number ? ((Number) obj8).intValue() : 0;
                if (shouldUpdateAutoOffRemainTime(str, this.autoOffStatus)) {
                    setAutoOffRemainTime(iIntValue);
                }
            }
            if (map.containsKey("smart_switch_state")) {
                Object obj9 = map.get("smart_switch_state");
                this.smartSwitchState = (obj9 instanceof Boolean) && ((Boolean) obj9).booleanValue();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateInfo(LocalIoTBaseDevice localIoTBaseDevice) {
        super.updateInfo(localIoTBaseDevice);
        if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            IoTWiFiSwitchDevice ioTWiFiSwitchDevice = (IoTWiFiSwitchDevice) localIoTBaseDevice;
            setAutoOffRemainTime(ioTWiFiSwitchDevice.getAutoOffRemainTime());
            setAutoOffEndTime(ioTWiFiSwitchDevice.getAutoOffEndTime());
            setSmartSwitchState(ioTWiFiSwitchDevice.getSmartSwitchState());
        }
    }

    public IoTWiFiSwitchDevice(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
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
                this.fanSpeedLevel = reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("sleep_mode");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.fanSleepModeOn = reportedValue5 instanceof Boolean ? ((Boolean) reportedValue5).booleanValue() : false;
            }
            String str = this.autoOffStatus;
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
            if (isSupportAutoOffV2() && thingProperty8 != null) {
                Object reportedValue8 = thingShadowResult.getReportedValue(thingProperty8);
                int iIntValue = reportedValue8 instanceof Number ? ((Number) reportedValue8).intValue() : 0;
                if (shouldUpdateAutoOffRemainTime(str, this.autoOffStatus)) {
                    setAutoOffRemainTime(iIntValue);
                }
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("smart_switch_state");
            if (thingProperty9 != null) {
                Object reportedValue9 = thingShadowResult.getReportedValue(thingProperty9);
                this.smartSwitchState = (reportedValue9 instanceof Boolean) && ((Boolean) reportedValue9).booleanValue();
            }
        }
    }
}
