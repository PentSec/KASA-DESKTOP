package com.tplink.libtapoiotnetwork.bean.common;

import androidx.annotation.NonNull;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libutility.Base64TypeAdapter;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LocalIoTBaseDevice implements Serializable, Comparable<LocalIoTBaseDevice>, Cloneable {
    protected String avatar;
    protected List<ComponentBean> components;

    @c("default_states")
    protected DefaultStatesBean defaultStates;

    @c("device_id")
    protected String deviceId;

    @c("device_on")
    protected boolean deviceOn;

    @c("fw_id")
    protected String fwId;

    @c("fw_ver")
    protected String fwVer;

    @c("has_set_location_info")
    protected boolean hasSetLocationInfo;

    @c("hw_id")
    protected String hwId;

    @c("hw_ver")
    protected String hwVer;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    protected String f67954ip;
    protected String lang;
    protected Integer latitude;

    @Deprecated
    protected String location;
    protected Integer longitude;
    protected String mac;
    protected String model;

    @b(Base64TypeAdapter.class)
    protected String nickname;

    @c("oem_id")
    protected String oemId;
    protected boolean overheated;

    @c("parent_device_id")
    protected String parentDeviceId;
    protected String region;
    protected Integer rssi;

    @c("signal_level")
    protected int signalLevel;
    protected String specs;

    @b(Base64TypeAdapter.class)
    protected String ssid;

    @c("time_diff")
    protected int timeDiff;
    protected String type;

    @Override // java.lang.Comparable
    public int compareTo(@NonNull LocalIoTBaseDevice localIoTBaseDevice) {
        return 0;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getComponentVersion(EnumIoTComponent enumIoTComponent) {
        List<ComponentBean> list = this.components;
        if (list != null && !list.isEmpty()) {
            for (ComponentBean componentBean : this.components) {
                if (componentBean != null && enumIoTComponent == componentBean.getId()) {
                    return Math.max(componentBean.getVersion(), 0);
                }
            }
        }
        return 0;
    }

    public List<ComponentBean> getComponents() {
        return this.components;
    }

    public DefaultStatesBean getDefaultStates() {
        return this.defaultStates;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public DeviceInfoParams getDeviceInfoParams() {
        DeviceInfoParams deviceInfoParams = new DeviceInfoParams();
        deviceInfoParams.setNickname(this.nickname);
        deviceInfoParams.setLocation(this.location);
        deviceInfoParams.setAvatar(this.avatar);
        deviceInfoParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        deviceInfoParams.setLongitude(this.longitude);
        deviceInfoParams.setLatitude(this.latitude);
        return deviceInfoParams;
    }

    public String getFwId() {
        return this.fwId;
    }

    public String getFwVer() {
        return this.fwVer;
    }

    public String getHwId() {
        return this.hwId;
    }

    public String getHwVer() {
        return this.hwVer;
    }

    public String getIp() {
        return this.f67954ip;
    }

    public String getLang() {
        return this.lang;
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public String getLocation() {
        return this.location;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public String getMac() {
        return this.mac;
    }

    public String getModel() {
        return this.model;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getOemId() {
        return this.oemId;
    }

    public String getParentDeviceId() {
        return this.parentDeviceId;
    }

    public String getRegion() {
        return this.region;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public int getSignalLevel() {
        return this.signalLevel;
    }

    public String getSpecs() {
        return this.specs;
    }

    public String getSsid() {
        return this.ssid;
    }

    public int getTimeDiff() {
        return this.timeDiff;
    }

    public String getType() {
        return this.type;
    }

    public boolean isDeviceOn() {
        return this.deviceOn;
    }

    public boolean isHasSetLocationInfo() {
        Integer num;
        return this.hasSetLocationInfo && (num = this.longitude) != null && this.latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
    }

    public boolean isOverheated() {
        return this.overheated;
    }

    public boolean isSupportChild() {
        return isSupportComponent(EnumIoTComponent.CHILD_DEVICE) && isSupportComponent(EnumIoTComponent.CONTROL_CHILD);
    }

    public boolean isSupportCloudConnect() {
        return isSupportComponent(EnumIoTComponent.CLOUD_CONNECT);
    }

    public boolean isSupportColor() {
        return isSupportComponent(EnumIoTComponent.COLOR);
    }

    public boolean isSupportColorAndColorTemp() {
        return isSupportComponent(EnumIoTComponent.COLOR) && isSupportComponent(EnumIoTComponent.COLOR_TEMPERATURE);
    }

    public boolean isSupportColorTemp() {
        return isSupportComponent(EnumIoTComponent.COLOR_TEMPERATURE);
    }

    public boolean isSupportComponent(EnumIoTComponent enumIoTComponent) {
        return enumIoTComponent.isTargetComponentVersionAPPSupport(getComponentVersion(enumIoTComponent));
    }

    public boolean isSupportDefaultStates() {
        return isSupportComponent(EnumIoTComponent.DEFAULT_STATES);
    }

    public boolean isSupportDimmer() {
        return isSupportComponent(EnumIoTComponent.DIMMER_CALIBRATION);
    }

    public boolean isSupportFan() {
        return isSupportComponent(EnumIoTComponent.FAN_CONTROL);
    }

    public boolean isSupportFirmware() {
        return isSupportComponent(EnumIoTComponent.FIRMWARE);
    }

    public boolean isSupportIoTCloudComponent() {
        return isSupportComponent(EnumIoTComponent.IOT_CLOUD);
    }

    public boolean isSupportLED() {
        return isSupportComponent(EnumIoTComponent.LED);
    }

    public boolean isSupportSreenSetting() {
        return isSupportComponent(EnumIoTComponent.SCREEN_SETTING);
    }

    public boolean isSupportSunriseSunset() {
        return isSupportComponent(EnumIoTComponent.SUNRISE_SUNSET);
    }

    public boolean isSupportTempAndHumidity() {
        return isSupportComponent(EnumIoTComponent.TEMPERATURE) && isSupportComponent(EnumIoTComponent.HUMIDITY);
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setComponents(List<ComponentBean> list) {
        this.components = list;
    }

    public void setDefaultStates(DefaultStatesBean defaultStatesBean) {
        this.defaultStates = defaultStatesBean;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceOn(boolean z11) {
        this.deviceOn = z11;
    }

    public void setFwId(String str) {
        this.fwId = str;
    }

    public void setFwVer(String str) {
        this.fwVer = str;
    }

    public void setHasSetLocationInfo(boolean z11) {
        this.hasSetLocationInfo = z11;
    }

    public void setHwId(String str) {
        this.hwId = str;
    }

    public void setHwVer(String str) {
        this.hwVer = str;
    }

    public void setIp(String str) {
        this.f67954ip = str;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setOverheated(boolean z11) {
        this.overheated = z11;
    }

    public void setParentDeviceId(String str) {
        this.parentDeviceId = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSignalLevel(int i11) {
        this.signalLevel = i11;
    }

    public void setSpecs(String str) {
        this.specs = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setTimeDiff(int i11) {
        this.timeDiff = i11;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        if (deviceInfoParams != null) {
            if (deviceInfoParams.getNickname() != null) {
                this.nickname = deviceInfoParams.getNickname();
            }
            if (deviceInfoParams.getAvatar() != null) {
                this.avatar = deviceInfoParams.getAvatar();
            }
            if (deviceInfoParams.getLocation() != null) {
                this.location = deviceInfoParams.getLocation();
            }
            if (deviceInfoParams.getDeviceOn() != null) {
                this.deviceOn = deviceInfoParams.getDeviceOn().booleanValue();
            }
            if (deviceInfoParams.getLongitude() != null) {
                this.longitude = deviceInfoParams.getLongitude();
            }
            if (deviceInfoParams.getLatitude() != null) {
                this.latitude = deviceInfoParams.getLatitude();
            }
            if (deviceInfoParams.getDefaultStates() != null) {
                this.defaultStates = deviceInfoParams.getDefaultStates();
            }
        }
    }

    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        if (deviceRunningInfoResult != null) {
            this.fwVer = deviceRunningInfoResult.getFwVer();
            this.nickname = deviceRunningInfoResult.getNickname();
            this.location = deviceRunningInfoResult.getLocation();
            this.avatar = deviceRunningInfoResult.getAvatar();
            this.f67954ip = deviceRunningInfoResult.getIp();
            this.deviceOn = deviceRunningInfoResult.isDeviceOn();
            this.overheated = deviceRunningInfoResult.isOverheated();
            this.hasSetLocationInfo = deviceRunningInfoResult.isHasSetLocationInfo();
            this.longitude = deviceRunningInfoResult.getLongitude();
            this.latitude = deviceRunningInfoResult.getLatitude();
            this.lang = deviceRunningInfoResult.getLang();
            this.defaultStates = deviceRunningInfoResult.getDefaultStates();
            if (z11) {
                return;
            }
            this.signalLevel = deviceRunningInfoResult.getSignalLevel();
            this.rssi = deviceRunningInfoResult.getRssi();
        }
    }

    public void updateThingRealTimeInfo(ThingRealTimeInfo thingRealTimeInfo) {
        if (thingRealTimeInfo != null) {
            this.signalLevel = thingRealTimeInfo.getSignalLevel();
            this.rssi = thingRealTimeInfo.getRssi();
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LocalIoTBaseDevice m101clone() {
        try {
            return (LocalIoTBaseDevice) super.clone();
        } catch (CloneNotSupportedException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public void updateDeviceShadow(Map<String, Object> map) {
    }

    public void updateInfo(LocalIoTBaseDevice localIoTBaseDevice) {
    }
}
