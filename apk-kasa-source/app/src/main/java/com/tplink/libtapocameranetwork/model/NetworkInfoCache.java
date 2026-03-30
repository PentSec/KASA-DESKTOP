package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SettingsCacheModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\t\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NetworkInfoCache;", "", "ssid", "", "linkType", "rssi", "rssiValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinkType", "()Ljava/lang/String;", "getRssi", "setRssi", "(Ljava/lang/String;)V", "getRssiValue", "setRssiValue", "getSsid", "setSsid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class NetworkInfoCache {
    private final String linkType;
    private String rssi;
    private String rssiValue;
    private String ssid;

    public NetworkInfoCache(String str, String str2, String str3, String str4) {
        this.ssid = str;
        this.linkType = str2;
        this.rssi = str3;
        this.rssiValue = str4;
    }

    public static /* synthetic */ NetworkInfoCache copy$default(NetworkInfoCache networkInfoCache, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = networkInfoCache.ssid;
        }
        if ((i11 & 2) != 0) {
            str2 = networkInfoCache.linkType;
        }
        if ((i11 & 4) != 0) {
            str3 = networkInfoCache.rssi;
        }
        if ((i11 & 8) != 0) {
            str4 = networkInfoCache.rssiValue;
        }
        return networkInfoCache.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSsid() {
        return this.ssid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkType() {
        return this.linkType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRssi() {
        return this.rssi;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRssiValue() {
        return this.rssiValue;
    }

    public final NetworkInfoCache copy(String ssid, String linkType, String rssi, String rssiValue) {
        return new NetworkInfoCache(ssid, linkType, rssi, rssiValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkInfoCache)) {
            return false;
        }
        NetworkInfoCache networkInfoCache = (NetworkInfoCache) other;
        return j.c(this.ssid, networkInfoCache.ssid) && j.c(this.linkType, networkInfoCache.linkType) && j.c(this.rssi, networkInfoCache.rssi) && j.c(this.rssiValue, networkInfoCache.rssiValue);
    }

    public final String getLinkType() {
        return this.linkType;
    }

    public final String getRssi() {
        return this.rssi;
    }

    public final String getRssiValue() {
        return this.rssiValue;
    }

    public final String getSsid() {
        return this.ssid;
    }

    public int hashCode() {
        String str = this.ssid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.linkType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rssi;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rssiValue;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setRssi(String str) {
        this.rssi = str;
    }

    public final void setRssiValue(String str) {
        this.rssiValue = str;
    }

    public final void setSsid(String str) {
        this.ssid = str;
    }

    public String toString() {
        return "NetworkInfoCache(ssid=" + this.ssid + ", linkType=" + this.linkType + ", rssi=" + this.rssi + ", rssiValue=" + this.rssiValue + ')';
    }
}
