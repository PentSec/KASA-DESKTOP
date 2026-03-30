package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NetworkInfo;", "", "ssid", "", "linkType", "rssi", "rssiValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinkType", "()Ljava/lang/String;", "getRssi", "getRssiValue", "getSsid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class NetworkInfo {

    @z3.c("link_type")
    private final String linkType;
    private final String rssi;
    private final String rssiValue;
    private final String ssid;

    public NetworkInfo(String ssid, String str, String rssi, String rssiValue) {
        j.h(ssid, "ssid");
        j.h(rssi, "rssi");
        j.h(rssiValue, "rssiValue");
        this.ssid = ssid;
        this.linkType = str;
        this.rssi = rssi;
        this.rssiValue = rssiValue;
    }

    public static /* synthetic */ NetworkInfo copy$default(NetworkInfo networkInfo, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = networkInfo.ssid;
        }
        if ((i11 & 2) != 0) {
            str2 = networkInfo.linkType;
        }
        if ((i11 & 4) != 0) {
            str3 = networkInfo.rssi;
        }
        if ((i11 & 8) != 0) {
            str4 = networkInfo.rssiValue;
        }
        return networkInfo.copy(str, str2, str3, str4);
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

    public final NetworkInfo copy(String ssid, String linkType, String rssi, String rssiValue) {
        j.h(ssid, "ssid");
        j.h(rssi, "rssi");
        j.h(rssiValue, "rssiValue");
        return new NetworkInfo(ssid, linkType, rssi, rssiValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkInfo)) {
            return false;
        }
        NetworkInfo networkInfo = (NetworkInfo) other;
        return j.c(this.ssid, networkInfo.ssid) && j.c(this.linkType, networkInfo.linkType) && j.c(this.rssi, networkInfo.rssi) && j.c(this.rssiValue, networkInfo.rssiValue);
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
        int iHashCode = this.ssid.hashCode() * 31;
        String str = this.linkType;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.rssi.hashCode()) * 31) + this.rssiValue.hashCode();
    }

    public String toString() {
        return "NetworkInfo(ssid=" + this.ssid + ", linkType=" + this.linkType + ", rssi=" + this.rssi + ", rssiValue=" + this.rssiValue + ')';
    }
}
