package com.tplink.libtapocameranetwork.bean;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceFeatureInfo {

    @c("deviceAvatarFeatureInfo")
    private DeviceAvatarFeatureInfo deviceAvatarFeatureInfo;

    @c("lastUpdateTimestamp")
    private transient Long lastUpdateTimestamp;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DeviceFeatureInfo deviceFeatureInfo = (DeviceFeatureInfo) obj;
        Long l11 = this.lastUpdateTimestamp;
        if (l11 == null ? deviceFeatureInfo.lastUpdateTimestamp != null : !l11.equals(deviceFeatureInfo.lastUpdateTimestamp)) {
            return false;
        }
        DeviceAvatarFeatureInfo deviceAvatarFeatureInfo = this.deviceAvatarFeatureInfo;
        DeviceAvatarFeatureInfo deviceAvatarFeatureInfo2 = deviceFeatureInfo.deviceAvatarFeatureInfo;
        return deviceAvatarFeatureInfo != null ? deviceAvatarFeatureInfo.equals(deviceAvatarFeatureInfo2) : deviceAvatarFeatureInfo2 == null;
    }

    public DeviceAvatarFeatureInfo getDeviceAvatarFeatureInfo() {
        return this.deviceAvatarFeatureInfo;
    }

    public Long getLastUpdateTimestamp() {
        return this.lastUpdateTimestamp;
    }

    public int hashCode() {
        Long l11 = this.lastUpdateTimestamp;
        int iHashCode = (l11 != null ? l11.hashCode() : 0) * 31;
        DeviceAvatarFeatureInfo deviceAvatarFeatureInfo = this.deviceAvatarFeatureInfo;
        return iHashCode + (deviceAvatarFeatureInfo != null ? deviceAvatarFeatureInfo.hashCode() : 0);
    }

    public void mergeFrom(DeviceFeatureInfo deviceFeatureInfo) {
        if (deviceFeatureInfo.getLastUpdateTimestamp() != null) {
            this.lastUpdateTimestamp = deviceFeatureInfo.getLastUpdateTimestamp();
        }
        if (deviceFeatureInfo.getDeviceAvatarFeatureInfo() != null) {
            DeviceAvatarFeatureInfo deviceAvatarFeatureInfo = this.deviceAvatarFeatureInfo;
            if (deviceAvatarFeatureInfo == null) {
                this.deviceAvatarFeatureInfo = deviceFeatureInfo.getDeviceAvatarFeatureInfo().m96clone();
            } else {
                deviceAvatarFeatureInfo.mergeFrom(deviceFeatureInfo.getDeviceAvatarFeatureInfo());
            }
        }
    }

    public void setDeviceAvatarFeatureInfo(DeviceAvatarFeatureInfo deviceAvatarFeatureInfo) {
        this.deviceAvatarFeatureInfo = deviceAvatarFeatureInfo;
    }

    public void setLastUpdateTimestamp(Long l11) {
        this.lastUpdateTimestamp = l11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DeviceFeatureInfo{lastUpdateTimestamp=");
        sb2.append(this.lastUpdateTimestamp);
        sb2.append(", deviceAvatarFeatureInfo=");
        DeviceAvatarFeatureInfo deviceAvatarFeatureInfo = this.deviceAvatarFeatureInfo;
        sb2.append(deviceAvatarFeatureInfo == null ? null : deviceAvatarFeatureInfo.toString());
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DeviceFeatureInfo m97clone() {
        DeviceFeatureInfo deviceFeatureInfo = new DeviceFeatureInfo();
        deviceFeatureInfo.setLastUpdateTimestamp(getLastUpdateTimestamp());
        DeviceAvatarFeatureInfo deviceAvatarFeatureInfo = this.deviceAvatarFeatureInfo;
        if (deviceAvatarFeatureInfo != null) {
            deviceFeatureInfo.setDeviceAvatarFeatureInfo(deviceAvatarFeatureInfo.m96clone());
        }
        return deviceFeatureInfo;
    }
}
