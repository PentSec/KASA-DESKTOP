package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/PairingDeviceInfo;", "", Device.DEVICE_MODEL, "", "category", "mac", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getDeviceModel", "getMac", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PairingDeviceInfo {
    private final String category;

    @c("device_model")
    private final String deviceModel;
    private final String mac;

    public PairingDeviceInfo(String deviceModel, String category, String mac) {
        j.h(deviceModel, "deviceModel");
        j.h(category, "category");
        j.h(mac, "mac");
        this.deviceModel = deviceModel;
        this.category = category;
        this.mac = mac;
    }

    public static /* synthetic */ PairingDeviceInfo copy$default(PairingDeviceInfo pairingDeviceInfo, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pairingDeviceInfo.deviceModel;
        }
        if ((i11 & 2) != 0) {
            str2 = pairingDeviceInfo.category;
        }
        if ((i11 & 4) != 0) {
            str3 = pairingDeviceInfo.mac;
        }
        return pairingDeviceInfo.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    public final PairingDeviceInfo copy(String deviceModel, String category, String mac) {
        j.h(deviceModel, "deviceModel");
        j.h(category, "category");
        j.h(mac, "mac");
        return new PairingDeviceInfo(deviceModel, category, mac);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairingDeviceInfo)) {
            return false;
        }
        PairingDeviceInfo pairingDeviceInfo = (PairingDeviceInfo) other;
        return j.c(this.deviceModel, pairingDeviceInfo.deviceModel) && j.c(this.category, pairingDeviceInfo.category) && j.c(this.mac, pairingDeviceInfo.mac);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getMac() {
        return this.mac;
    }

    public int hashCode() {
        return (((this.deviceModel.hashCode() * 31) + this.category.hashCode()) * 31) + this.mac.hashCode();
    }

    public String toString() {
        return "PairingDeviceInfo(deviceModel=" + this.deviceModel + ", category=" + this.category + ", mac=" + this.mac + ')';
    }
}
