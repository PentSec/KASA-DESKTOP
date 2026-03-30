package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/WifiList;", "", "wpa3Supported", "", "wifiList", "", "Lcom/tplink/libtapocameranetwork/model/Wifi;", "(ZLjava/util/List;)V", "getWifiList", "()Ljava/util/List;", "getWpa3Supported", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WifiList {

    @z3.c("ap_list")
    private final List<Wifi> wifiList;

    @z3.c("wpa3_supported")
    private final boolean wpa3Supported;

    public WifiList(boolean z11, List<Wifi> wifiList) {
        j.h(wifiList, "wifiList");
        this.wpa3Supported = z11;
        this.wifiList = wifiList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WifiList copy$default(WifiList wifiList, boolean z11, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = wifiList.wpa3Supported;
        }
        if ((i11 & 2) != 0) {
            list = wifiList.wifiList;
        }
        return wifiList.copy(z11, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getWpa3Supported() {
        return this.wpa3Supported;
    }

    public final List<Wifi> component2() {
        return this.wifiList;
    }

    public final WifiList copy(boolean wpa3Supported, List<Wifi> wifiList) {
        j.h(wifiList, "wifiList");
        return new WifiList(wpa3Supported, wifiList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WifiList)) {
            return false;
        }
        WifiList wifiList = (WifiList) other;
        return this.wpa3Supported == wifiList.wpa3Supported && j.c(this.wifiList, wifiList.wifiList);
    }

    public final List<Wifi> getWifiList() {
        return this.wifiList;
    }

    public final boolean getWpa3Supported() {
        return this.wpa3Supported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.wpa3Supported;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (r02 * 31) + this.wifiList.hashCode();
    }

    public String toString() {
        return "WifiList(wpa3Supported=" + this.wpa3Supported + ", wifiList=" + this.wifiList + ')';
    }
}
