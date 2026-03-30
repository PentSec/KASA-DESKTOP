package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SettingsCacheModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DeviceInfoCache;", "", "mac", "", "deviceId", "ip", "imgUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getImgUrl", "setImgUrl", "getIp", "setIp", "getMac", "setMac", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DeviceInfoCache {
    private String deviceId;
    private String imgUrl;
    private String ip;
    private String mac;

    public DeviceInfoCache(String str, String deviceId, String str2, String str3) {
        j.h(deviceId, "deviceId");
        this.mac = str;
        this.deviceId = deviceId;
        this.ip = str2;
        this.imgUrl = str3;
    }

    public static /* synthetic */ DeviceInfoCache copy$default(DeviceInfoCache deviceInfoCache, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = deviceInfoCache.mac;
        }
        if ((i11 & 2) != 0) {
            str2 = deviceInfoCache.deviceId;
        }
        if ((i11 & 4) != 0) {
            str3 = deviceInfoCache.ip;
        }
        if ((i11 & 8) != 0) {
            str4 = deviceInfoCache.imgUrl;
        }
        return deviceInfoCache.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIp() {
        return this.ip;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final DeviceInfoCache copy(String mac, String deviceId, String ip2, String imgUrl) {
        j.h(deviceId, "deviceId");
        return new DeviceInfoCache(mac, deviceId, ip2, imgUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfoCache)) {
            return false;
        }
        DeviceInfoCache deviceInfoCache = (DeviceInfoCache) other;
        return j.c(this.mac, deviceInfoCache.mac) && j.c(this.deviceId, deviceInfoCache.deviceId) && j.c(this.ip, deviceInfoCache.ip) && j.c(this.imgUrl, deviceInfoCache.imgUrl);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getIp() {
        return this.ip;
    }

    public final String getMac() {
        return this.mac;
    }

    public int hashCode() {
        String str = this.mac;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.deviceId.hashCode()) * 31;
        String str2 = this.ip;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imgUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setDeviceId(String str) {
        j.h(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public final void setIp(String str) {
        this.ip = str;
    }

    public final void setMac(String str) {
        this.mac = str;
    }

    public String toString() {
        return "DeviceInfoCache(mac=" + this.mac + ", deviceId=" + this.deviceId + ", ip=" + this.ip + ", imgUrl=" + this.imgUrl + ')';
    }
}
