package com.tplink.libtapocameranetwork.model.camerahub;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/AddScanChildDeviceInfo;", "", "deviceId", "", "category", "(Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getDeviceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AddScanChildDeviceInfo {
    private final String category;

    @c("device_id")
    private final String deviceId;

    public AddScanChildDeviceInfo(String deviceId, String category) {
        j.h(deviceId, "deviceId");
        j.h(category, "category");
        this.deviceId = deviceId;
        this.category = category;
    }

    public static /* synthetic */ AddScanChildDeviceInfo copy$default(AddScanChildDeviceInfo addScanChildDeviceInfo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = addScanChildDeviceInfo.deviceId;
        }
        if ((i11 & 2) != 0) {
            str2 = addScanChildDeviceInfo.category;
        }
        return addScanChildDeviceInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    public final AddScanChildDeviceInfo copy(String deviceId, String category) {
        j.h(deviceId, "deviceId");
        j.h(category, "category");
        return new AddScanChildDeviceInfo(deviceId, category);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddScanChildDeviceInfo)) {
            return false;
        }
        AddScanChildDeviceInfo addScanChildDeviceInfo = (AddScanChildDeviceInfo) other;
        return j.c(this.deviceId, addScanChildDeviceInfo.deviceId) && j.c(this.category, addScanChildDeviceInfo.category);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public int hashCode() {
        return (this.deviceId.hashCode() * 31) + this.category.hashCode();
    }

    public String toString() {
        return "AddScanChildDeviceInfo(deviceId=" + this.deviceId + ", category=" + this.category + ')';
    }
}
