package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", "", "status", "", "ssid", "keyType", "signalLevel", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getKeyType", "()Ljava/lang/String;", "getSignalLevel", "()I", "getSsid", "getStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WirelessConnectedStatus {

    @c("key_type")
    private final String keyType;

    @c("signal_level")
    private final int signalLevel;
    private final String ssid;
    private final String status;

    public WirelessConnectedStatus(String status, String ssid, String keyType, int i11) {
        j.h(status, "status");
        j.h(ssid, "ssid");
        j.h(keyType, "keyType");
        this.status = status;
        this.ssid = ssid;
        this.keyType = keyType;
        this.signalLevel = i11;
    }

    public static /* synthetic */ WirelessConnectedStatus copy$default(WirelessConnectedStatus wirelessConnectedStatus, String str, String str2, String str3, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = wirelessConnectedStatus.status;
        }
        if ((i12 & 2) != 0) {
            str2 = wirelessConnectedStatus.ssid;
        }
        if ((i12 & 4) != 0) {
            str3 = wirelessConnectedStatus.keyType;
        }
        if ((i12 & 8) != 0) {
            i11 = wirelessConnectedStatus.signalLevel;
        }
        return wirelessConnectedStatus.copy(str, str2, str3, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSsid() {
        return this.ssid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKeyType() {
        return this.keyType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSignalLevel() {
        return this.signalLevel;
    }

    public final WirelessConnectedStatus copy(String status, String ssid, String keyType, int signalLevel) {
        j.h(status, "status");
        j.h(ssid, "ssid");
        j.h(keyType, "keyType");
        return new WirelessConnectedStatus(status, ssid, keyType, signalLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WirelessConnectedStatus)) {
            return false;
        }
        WirelessConnectedStatus wirelessConnectedStatus = (WirelessConnectedStatus) other;
        return j.c(this.status, wirelessConnectedStatus.status) && j.c(this.ssid, wirelessConnectedStatus.ssid) && j.c(this.keyType, wirelessConnectedStatus.keyType) && this.signalLevel == wirelessConnectedStatus.signalLevel;
    }

    public final String getKeyType() {
        return this.keyType;
    }

    public final int getSignalLevel() {
        return this.signalLevel;
    }

    public final String getSsid() {
        return this.ssid;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((this.status.hashCode() * 31) + this.ssid.hashCode()) * 31) + this.keyType.hashCode()) * 31) + Integer.hashCode(this.signalLevel);
    }

    public String toString() {
        return "WirelessConnectedStatus(status=" + this.status + ", ssid=" + this.ssid + ", keyType=" + this.keyType + ", signalLevel=" + this.signalLevel + ')';
    }
}
