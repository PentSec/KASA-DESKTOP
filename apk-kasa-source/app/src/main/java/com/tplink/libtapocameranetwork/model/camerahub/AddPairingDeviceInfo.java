package com.tplink.libtapocameranetwork.model.camerahub;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/AddPairingDeviceInfo;", "", "mac", "", "errorCode", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMac", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/camerahub/AddPairingDeviceInfo;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AddPairingDeviceInfo {

    @c(alternate = {"err_code"}, value = "error_code")
    private final Integer errorCode;
    private final String mac;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddPairingDeviceInfo(String mac) {
        this(mac, null, 2, 0 == true ? 1 : 0);
        j.h(mac, "mac");
    }

    public static /* synthetic */ AddPairingDeviceInfo copy$default(AddPairingDeviceInfo addPairingDeviceInfo, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = addPairingDeviceInfo.mac;
        }
        if ((i11 & 2) != 0) {
            num = addPairingDeviceInfo.errorCode;
        }
        return addPairingDeviceInfo.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final AddPairingDeviceInfo copy(String mac, Integer errorCode) {
        j.h(mac, "mac");
        return new AddPairingDeviceInfo(mac, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddPairingDeviceInfo)) {
            return false;
        }
        AddPairingDeviceInfo addPairingDeviceInfo = (AddPairingDeviceInfo) other;
        return j.c(this.mac, addPairingDeviceInfo.mac) && j.c(this.errorCode, addPairingDeviceInfo.errorCode);
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getMac() {
        return this.mac;
    }

    public int hashCode() {
        int iHashCode = this.mac.hashCode() * 31;
        Integer num = this.errorCode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "AddPairingDeviceInfo(mac=" + this.mac + ", errorCode=" + this.errorCode + ')';
    }

    public AddPairingDeviceInfo(String mac, Integer num) {
        j.h(mac, "mac");
        this.mac = mac;
        this.errorCode = num;
    }

    public /* synthetic */ AddPairingDeviceInfo(String str, Integer num, int i11, f fVar) {
        this(str, (i11 & 2) != 0 ? null : num);
    }
}
