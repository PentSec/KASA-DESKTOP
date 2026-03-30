package com.tplink.libtapocameranetwork.bean;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import java.io.Serializable;
import java.util.Map;
import org.apache.commons.lang.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CameraBasicInfo implements Serializable {

    @c("anti_theft_status")
    private Integer antiTheftStatus;

    @c("avatar")
    private String avatar;

    @c("barcode")
    private String barcode;

    @c("battery_charging")
    private String batteryCharging;

    @c("battery_overheated")
    private Boolean batteryOverheated;

    @c("battery_percent")
    private Integer batteryPercent;

    @c("cameraAvatarInfo")
    private CameraAvatarInfo cameraAvatarInfo;

    @c("cameraComponent")
    private CameraComponent cameraComponent;
    private SirenStatusResult cameraHubSirenStatus;

    @c("cameraLastEvent")
    private CameraLastEvent cameraLastEvent;
    private String category;

    @c("device_alias")
    private String deviceAlias;

    @c("device_id")
    private String deviceId;

    @c("device_info")
    private String deviceInfo;

    @c("device_mode")
    private String deviceModel;

    @c("device_name")
    private String deviceName;

    @c("device_type")
    private String deviceType;

    @c("feature")
    private String feature;

    @c("ffs")
    private boolean ffs;

    @c("firmware_status")
    private String firmwareStatus;

    @c("hw_desc")
    private String hardwareDesc;

    @c("hw_id")
    private String hardwareId;

    @c("hw_ver")
    private String hardwareVer;

    @c("has_set_location_info")
    private Integer hasSetLocationInfo;
    private Integer latitude;

    @c("led_status")
    private String ledStatus;

    @c("lock_message")
    private String lockMessage;

    @c("lock_status")
    private int lockStatus;
    private Integer longitude;

    @c(EnumTRVState.TRV_LOW_BATTERY)
    private Boolean lowBattery;

    @c("mac")
    private String mac;

    @c("need_sync_sha1_password")
    private Integer needSyncSha1Password;

    @c("no_rtsp_constrain")
    private Integer noRtspConstrain;

    @c("oem_id")
    private String oemId;

    @c("oem_name")
    private String oemName;
    private Boolean online;

    @c("parent_device_id")
    private String parentDeviceId;

    @c("parent_link_type")
    private String parentLinkType;
    private String power;

    @c("power_save_mode")
    private String powerSaveMode;

    @c("power_save_status")
    private String powerSaveStatus;
    private Integer rssi;

    @c("fw_ver")
    private String softwareVer;

    @c("system_time")
    private Long systemTime;
    private Boolean updating;

    @NonNull
    public BatteryPowerSave buildBatteryPowerSave() {
        return new BatteryPowerSave(this.powerSaveMode, this.powerSaveStatus);
    }

    public Integer getAntiTheftStatus() {
        return this.antiTheftStatus;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getAvatarName() {
        CameraAvatarInfo cameraAvatarInfo = this.cameraAvatarInfo;
        return (cameraAvatarInfo == null || cameraAvatarInfo.getAvatarName() == null) ? "" : this.cameraAvatarInfo.getAvatarName();
    }

    public String getBarcode() {
        return this.barcode;
    }

    public String getBatteryCharging() {
        return this.batteryCharging;
    }

    public Boolean getBatteryOverheated() {
        return this.batteryOverheated;
    }

    public Integer getBatteryPercent() {
        return this.batteryPercent;
    }

    public CameraAvatarInfo getCameraAvatarInfo() {
        return this.cameraAvatarInfo;
    }

    public CameraComponent getCameraComponent() {
        return this.cameraComponent;
    }

    public SirenStatusResult getCameraHubSirenStatus() {
        return this.cameraHubSirenStatus;
    }

    public CameraLastEvent getCameraLastEvent() {
        return this.cameraLastEvent;
    }

    public String getCustomLocationUrl() {
        CameraAvatarInfo cameraAvatarInfo = this.cameraAvatarInfo;
        String avatarRemoteUrl = cameraAvatarInfo != null ? cameraAvatarInfo.getAvatarRemoteUrl() : "";
        return avatarRemoteUrl != null ? avatarRemoteUrl : "";
    }

    public String getDeviceAlias() {
        return this.deviceAlias;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceInfo() {
        return this.deviceInfo;
    }

    public String getDeviceLocation() {
        CameraAvatarInfo cameraAvatarInfo = this.cameraAvatarInfo;
        String avatarName = cameraAvatarInfo != null ? cameraAvatarInfo.getAvatarName() : "";
        return avatarName != null ? avatarName : "";
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getFeature() {
        return this.feature;
    }

    public String getHardwareDesc() {
        return this.hardwareDesc;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public Integer getHasSetLocationInfo() {
        return this.hasSetLocationInfo;
    }

    public long getLastAlarmTime() {
        CameraLastEvent cameraLastEvent = this.cameraLastEvent;
        if (cameraLastEvent == null || cameraLastEvent.getAlarmTime() <= 0) {
            return 0L;
        }
        return this.cameraLastEvent.getAlarmTime();
    }

    public String getLastAlarmType() {
        CameraLastEvent cameraLastEvent = this.cameraLastEvent;
        return (cameraLastEvent == null || TextUtils.isEmpty(cameraLastEvent.getAlarmType())) ? "" : this.cameraLastEvent.getAlarmType();
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public String getLockMessage() {
        return this.lockMessage;
    }

    public int getLockStatus() {
        return this.lockStatus;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public Boolean getLowBattery() {
        return this.lowBattery;
    }

    public String getMac() {
        return this.mac;
    }

    public Integer getNeedSyncSha1Password() {
        return this.needSyncSha1Password;
    }

    public Integer getNoRtspConstrain() {
        return this.noRtspConstrain;
    }

    public String getOemId() {
        return this.oemId;
    }

    public String getOemName() {
        return this.oemName;
    }

    public Boolean getOnline() {
        return this.online;
    }

    public String getParentDeviceId() {
        return this.parentDeviceId;
    }

    public String getParentLinkType() {
        return this.parentLinkType;
    }

    public String getPower() {
        return this.power;
    }

    public String getPowerSaveMode() {
        return this.powerSaveMode;
    }

    public String getPowerSaveStatus() {
        return this.powerSaveStatus;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public boolean isDefaultLocation() {
        CameraAvatarInfo cameraAvatarInfo = this.cameraAvatarInfo;
        return cameraAvatarInfo == null || b.d(cameraAvatarInfo.getAvatarDefault());
    }

    public boolean isFfs() {
        return this.ffs;
    }

    public void setAntiTheftStatus(Integer num) {
        this.antiTheftStatus = num;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBarcode(String str) {
        this.barcode = str;
    }

    public void setBasicInfo(BasicInfo basicInfo) {
        if (basicInfo == null) {
            return;
        }
        this.deviceType = basicInfo.getType();
        this.deviceModel = basicInfo.getModel();
        this.deviceName = basicInfo.getName();
        this.deviceInfo = basicInfo.getInfo();
        this.hardwareVer = basicInfo.getHardwareVer();
        this.softwareVer = basicInfo.getSoftwareVer();
        this.deviceAlias = basicInfo.getDeviceAlias();
        this.avatar = basicInfo.getAvatar();
        this.feature = basicInfo.getFeature();
        this.barcode = basicInfo.getBarcode();
        this.mac = basicInfo.getMac();
        this.deviceId = basicInfo.getDeviceId();
        this.oemId = basicInfo.getOemId();
        this.hardwareDesc = basicInfo.getHardwareDesc();
        this.ffs = basicInfo.getFfs();
        this.oemName = basicInfo.getOenName();
        this.lockStatus = basicInfo.getLockStatus() == null ? 0 : basicInfo.getLockStatus().intValue();
        this.lockMessage = basicInfo.getLockMessage();
        this.longitude = basicInfo.getLongitude();
        this.latitude = basicInfo.getLatitude();
        this.hasSetLocationInfo = basicInfo.getHasSetLocationInfo();
        this.needSyncSha1Password = basicInfo.getNeedSyncSha1Password();
        this.parentDeviceId = basicInfo.getParentDeviceId();
        this.parentLinkType = basicInfo.getParentLinkType();
        this.systemTime = basicInfo.getSystemTime();
        this.ledStatus = basicInfo.getLedStatus();
        this.updating = basicInfo.getUpdating();
        this.online = basicInfo.getOnline();
        this.power = basicInfo.getPower();
        this.batteryPercent = basicInfo.getBatteryPercent();
        this.batteryCharging = basicInfo.getBatteryCharging();
        this.batteryOverheated = Boolean.FALSE;
        this.powerSaveMode = basicInfo.getPowerSaveMode();
        this.powerSaveStatus = basicInfo.getPowerSaveStatus();
        this.lowBattery = basicInfo.getLowBattery();
        this.rssi = basicInfo.getRssi();
        this.antiTheftStatus = basicInfo.getAntiTheftStatus();
        this.noRtspConstrain = basicInfo.getNoRtspConstrain();
    }

    public void setBatteryCharging(String str) {
        this.batteryCharging = str;
    }

    public void setBatteryOverheated(Boolean bool) {
        this.batteryOverheated = bool;
    }

    public void setBatteryPercent(Integer num) {
        this.batteryPercent = num;
    }

    public void setCameraAvatarInfo(CameraAvatarInfo cameraAvatarInfo) {
        this.cameraAvatarInfo = cameraAvatarInfo;
    }

    public void setCameraComponent(CameraComponent cameraComponent) {
        this.cameraComponent = cameraComponent;
    }

    public void setCameraHubSirenStatus(SirenStatusResult sirenStatusResult) {
        this.cameraHubSirenStatus = sirenStatusResult;
    }

    public void setCameraLastEvent(CameraLastEvent cameraLastEvent) {
        this.cameraLastEvent = cameraLastEvent;
    }

    public void setDeviceAlias(String str) {
        this.deviceAlias = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceInfo(String str) {
        this.deviceInfo = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setFeature(String str) {
        this.feature = str;
    }

    public void setFfs(boolean z11) {
        this.ffs = z11;
    }

    public void setHardwareDesc(String str) {
        this.hardwareDesc = str;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setHasSetLocationInfo(Integer num) {
        this.hasSetLocationInfo = num;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLockStatus(int i11) {
        this.lockStatus = i11;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setLowBattery(Boolean bool) {
        this.lowBattery = bool;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setNeedSyncSha1Password(Integer num) {
        this.needSyncSha1Password = num;
    }

    public void setNoRtspConstrain(Integer num) {
        this.noRtspConstrain = num;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setOemName(String str) {
        this.oemName = str;
    }

    public void setParentDeviceId(String str) {
        this.parentDeviceId = str;
    }

    public void setParentLinkType(String str) {
        this.parentLinkType = str;
    }

    public void setPower(String str) {
        this.power = str;
    }

    public void setPowerSaveMode(String str) {
        this.powerSaveMode = str;
    }

    public void setPowerSaveStatus(String str) {
        this.powerSaveStatus = str;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }

    public void updateDeviceShadow(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (map.containsKey("batteryOverheated")) {
            Object obj = map.get("batteryOverheated");
            this.batteryOverheated = Boolean.valueOf((obj instanceof Boolean) && ((Boolean) obj).booleanValue());
        }
        if (map.containsKey("batteryRemainingPercent")) {
            Object obj2 = map.get("batteryRemainingPercent");
            this.batteryPercent = Integer.valueOf(obj2 instanceof Number ? ((Number) obj2).intValue() : 0);
        }
        if (map.containsKey("at_low_battery")) {
            Object obj3 = map.get("at_low_battery");
            this.lowBattery = Boolean.valueOf((obj3 instanceof Boolean) && ((Boolean) obj3).booleanValue());
        }
        if (map.containsKey("powerSaveMode")) {
            Object obj4 = map.get("powerSaveMode");
            this.powerSaveMode = obj4 instanceof String ? (String) obj4 : null;
        }
        if (map.containsKey("powerSaveStatus")) {
            Object obj5 = map.get("powerSaveStatus");
            this.powerSaveStatus = obj5 instanceof String ? (String) obj5 : null;
        }
        if (map.containsKey("in_alarm")) {
            Object obj6 = map.get("in_alarm");
            this.cameraHubSirenStatus = new SirenStatusResult(OptionSwitch.fromBoolean((obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue()).getRaw(), 0);
        }
        if (map.containsKey("antiTheftStatus")) {
            Object obj7 = map.get("antiTheftStatus");
            if (!(obj7 instanceof String)) {
                this.antiTheftStatus = null;
            } else if (OptionSwitch.isOn((String) obj7)) {
                this.antiTheftStatus = 1;
            } else {
                this.antiTheftStatus = 0;
            }
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CameraBasicInfo m93clone() {
        CameraBasicInfo cameraBasicInfo = new CameraBasicInfo();
        cameraBasicInfo.deviceType = this.deviceType;
        cameraBasicInfo.deviceModel = this.deviceModel;
        cameraBasicInfo.deviceName = this.deviceName;
        cameraBasicInfo.deviceInfo = this.deviceInfo;
        cameraBasicInfo.deviceAlias = this.deviceAlias;
        cameraBasicInfo.hardwareVer = this.hardwareVer;
        cameraBasicInfo.softwareVer = this.softwareVer;
        cameraBasicInfo.deviceId = this.deviceId;
        cameraBasicInfo.barcode = this.barcode;
        cameraBasicInfo.mac = this.mac;
        cameraBasicInfo.feature = this.feature;
        cameraBasicInfo.oemId = this.oemId;
        cameraBasicInfo.hardwareDesc = this.hardwareDesc;
        cameraBasicInfo.ffs = this.ffs;
        cameraBasicInfo.cameraAvatarInfo = this.cameraAvatarInfo;
        cameraBasicInfo.cameraLastEvent = this.cameraLastEvent;
        cameraBasicInfo.cameraComponent = this.cameraComponent;
        cameraBasicInfo.oemName = this.oemName;
        cameraBasicInfo.lockStatus = this.lockStatus;
        cameraBasicInfo.lockMessage = this.lockMessage;
        cameraBasicInfo.avatar = this.avatar;
        cameraBasicInfo.longitude = this.longitude;
        cameraBasicInfo.latitude = this.latitude;
        cameraBasicInfo.hasSetLocationInfo = this.hasSetLocationInfo;
        cameraBasicInfo.noRtspConstrain = this.noRtspConstrain;
        cameraBasicInfo.parentDeviceId = this.parentDeviceId;
        cameraBasicInfo.category = this.category;
        cameraBasicInfo.hardwareId = this.hardwareId;
        cameraBasicInfo.systemTime = this.systemTime;
        cameraBasicInfo.ledStatus = this.ledStatus;
        cameraBasicInfo.updating = this.updating;
        cameraBasicInfo.online = this.online;
        cameraBasicInfo.firmwareStatus = this.firmwareStatus;
        cameraBasicInfo.power = this.power;
        cameraBasicInfo.batteryPercent = this.batteryPercent;
        cameraBasicInfo.batteryCharging = this.batteryCharging;
        cameraBasicInfo.powerSaveMode = this.powerSaveMode;
        cameraBasicInfo.powerSaveStatus = this.powerSaveStatus;
        cameraBasicInfo.lowBattery = this.lowBattery;
        cameraBasicInfo.rssi = this.rssi;
        cameraBasicInfo.antiTheftStatus = this.antiTheftStatus;
        return cameraBasicInfo;
    }

    public void setBasicInfo(ChildBasicInfo childBasicInfo) {
        if (childBasicInfo == null) {
            return;
        }
        this.deviceType = childBasicInfo.getType();
        this.deviceModel = childBasicInfo.getModel();
        this.deviceName = childBasicInfo.getModel();
        this.hardwareVer = childBasicInfo.getHardwareVer();
        this.softwareVer = childBasicInfo.getSoftwareVer();
        this.deviceAlias = childBasicInfo.getAlias();
        this.avatar = childBasicInfo.getAvatar();
        this.mac = childBasicInfo.getMac();
        this.deviceId = childBasicInfo.getDeviceId();
        this.oemId = childBasicInfo.getOemId();
        this.parentDeviceId = childBasicInfo.getParentDeviceId();
        this.parentLinkType = childBasicInfo.getParentLinkType();
        this.category = childBasicInfo.getCategory();
        this.hardwareId = childBasicInfo.getHardwareId();
        this.systemTime = Long.valueOf(childBasicInfo.getSystemTime());
        this.ledStatus = childBasicInfo.getLedStatus();
        this.updating = Boolean.valueOf(childBasicInfo.getUpdating());
        this.online = Boolean.valueOf(childBasicInfo.getOnline());
        this.firmwareStatus = childBasicInfo.getFirmwareStatus();
        this.power = childBasicInfo.getPower();
        this.batteryPercent = Integer.valueOf(childBasicInfo.getBatteryPercent());
        this.batteryCharging = childBasicInfo.getBatteryCharging();
        this.batteryOverheated = Boolean.FALSE;
        this.powerSaveMode = childBasicInfo.getPowerSaveMode();
        this.powerSaveStatus = childBasicInfo.getPowerSaveStatus();
        this.lowBattery = childBasicInfo.getLowBattery();
        this.rssi = Integer.valueOf(childBasicInfo.getRssi());
        this.antiTheftStatus = childBasicInfo.getAntiTheftStatus();
        this.noRtspConstrain = childBasicInfo.getNoRtspConstrain();
    }
}
