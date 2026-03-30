package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.DiscoveryUtils;

/* JADX INFO: loaded from: classes7.dex */
public class GetSystemInfoResponse extends Response {
    protected String alias;
    protected Integer deviceCheckState;
    protected String deviceId;
    protected String deviceName;
    protected String firmwareId;
    protected String hardwareId;
    protected String hardwareVersion;
    protected Integer hold_on;
    protected String iconHash;
    protected Double latitude;
    protected Integer ledOff;
    protected Integer lnk_on;
    protected Double longitude;
    protected String mac;
    private Integer maxThresholdEnable;
    protected String model;
    protected String oemId;
    protected Integer onTime;
    protected Integer rssi;
    protected String softwareVersion;
    protected Integer streamVersion;
    protected String type;
    protected Boolean updating;

    public String getAlias() {
        return this.alias;
    }

    public Integer getDeviceCheckState() {
        return this.deviceCheckState;
    }

    public DeviceContext getDeviceContext() {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setSoftwareVersion(getSoftwareVersion());
        deviceContextImpl.setHardwareVersion(getHardwareVersion());
        deviceContextImpl.setDeviceType(DiscoveryUtils.b(getType()));
        deviceContextImpl.setModel(DiscoveryUtils.a(getModel(), getHardwareVersion()));
        deviceContextImpl.setDeviceModel(getModel());
        deviceContextImpl.setDeviceAddress(getMac());
        deviceContextImpl.setDeviceName(getDeviceName());
        deviceContextImpl.setDeviceAlias(getAlias());
        deviceContextImpl.setRSSI(getRssi());
        deviceContextImpl.setHardwareId(getHardwareId());
        deviceContextImpl.setFirmwareId(getFirmwareId());
        deviceContextImpl.setDeviceId(getDeviceId());
        deviceContextImpl.setOemId(getOemId());
        deviceContextImpl.setDeviceCheckState(getDeviceCheckState());
        deviceContextImpl.setStreamVersion(getStreamVersion());
        deviceContextImpl.setMaxThresholdEnable(getMaxThresholdEnable());
        deviceContextImpl.setLnkOn(getLnkOn());
        deviceContextImpl.setHoldOn(getHoldOn());
        return deviceContextImpl;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getFirmwareId() {
        return this.firmwareId;
    }

    public String getHardwareId() {
        return this.hardwareId;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public Integer getHoldOn() {
        return this.hold_on;
    }

    public String getIconHash() {
        return this.iconHash;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Integer getLedOff() {
        return this.ledOff;
    }

    public Integer getLnkOn() {
        return this.lnk_on;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public String getMac() {
        return this.mac;
    }

    public Integer getMaxThresholdEnable() {
        return this.maxThresholdEnable;
    }

    public String getModel() {
        return this.model;
    }

    public String getOemId() {
        return this.oemId;
    }

    public Integer getOnTime() {
        return this.onTime;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public String getSoftwareVersion() {
        return this.softwareVersion;
    }

    public Integer getStreamVersion() {
        return this.streamVersion;
    }

    public String getType() {
        return this.type;
    }

    public Boolean getUpdating() {
        return this.updating;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setDeviceCheckState(Integer num) {
        this.deviceCheckState = num;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setFirmwareId(String str) {
        this.firmwareId = str;
    }

    public void setHardwareId(String str) {
        this.hardwareId = str;
    }

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public void setHoldOn(Integer num) {
        this.hold_on = num;
    }

    public void setIconHash(String str) {
        this.iconHash = str;
    }

    public void setLatitude(Double d11) {
        this.latitude = d11;
    }

    public void setLedOff(Integer num) {
        this.ledOff = num;
    }

    public void setLnkOn(Integer num) {
        this.lnk_on = num;
    }

    public void setLongitude(Double d11) {
        this.longitude = d11;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setMaxThresholdEnable(Integer num) {
        this.maxThresholdEnable = num;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setOnTime(Integer num) {
        this.onTime = num;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSoftwareVersion(String str) {
        this.softwareVersion = str;
    }

    public void setStreamVersion(Integer num) {
        this.streamVersion = num;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUpdating(Boolean bool) {
        this.updating = bool;
    }
}
