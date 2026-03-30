package com.tplink.libtapocameranetwork.model;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FirmwareUpdateStatus;", "", "status", "", "lastUpgradingSuccess", "", "(Ljava/lang/String;Z)V", "getLastUpgradingSuccess", "()Z", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FirmwareUpdateStatus {

    @z3.c("lastUpgradingSuccess")
    private final boolean lastUpgradingSuccess;

    @z3.c(DefaultStatesBean.KEY_STATE)
    private final String status;

    public FirmwareUpdateStatus(String status, boolean z11) {
        j.h(status, "status");
        this.status = status;
        this.lastUpgradingSuccess = z11;
    }

    public static /* synthetic */ FirmwareUpdateStatus copy$default(FirmwareUpdateStatus firmwareUpdateStatus, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = firmwareUpdateStatus.status;
        }
        if ((i11 & 2) != 0) {
            z11 = firmwareUpdateStatus.lastUpgradingSuccess;
        }
        return firmwareUpdateStatus.copy(str, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLastUpgradingSuccess() {
        return this.lastUpgradingSuccess;
    }

    public final FirmwareUpdateStatus copy(String status, boolean lastUpgradingSuccess) {
        j.h(status, "status");
        return new FirmwareUpdateStatus(status, lastUpgradingSuccess);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirmwareUpdateStatus)) {
            return false;
        }
        FirmwareUpdateStatus firmwareUpdateStatus = (FirmwareUpdateStatus) other;
        return j.c(this.status, firmwareUpdateStatus.status) && this.lastUpgradingSuccess == firmwareUpdateStatus.lastUpgradingSuccess;
    }

    public final boolean getLastUpgradingSuccess() {
        return this.lastUpgradingSuccess;
    }

    public final String getStatus() {
        return this.status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        boolean z11 = this.lastUpgradingSuccess;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return "FirmwareUpdateStatus(status=" + this.status + ", lastUpgradingSuccess=" + this.lastUpgradingSuccess + ')';
    }
}
