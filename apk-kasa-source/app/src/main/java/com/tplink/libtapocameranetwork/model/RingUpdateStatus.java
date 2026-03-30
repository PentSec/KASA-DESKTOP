package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/RingUpdateStatus;", "", "updateStatus", "", "updateTime", "", "(Ljava/lang/String;J)V", "getUpdateStatus", "()Ljava/lang/String;", "getUpdateTime", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RingUpdateStatus {

    @z3.c("update_status")
    private final String updateStatus;

    @z3.c("update_time")
    private final long updateTime;

    public RingUpdateStatus(String updateStatus, long j11) {
        j.h(updateStatus, "updateStatus");
        this.updateStatus = updateStatus;
        this.updateTime = j11;
    }

    public static /* synthetic */ RingUpdateStatus copy$default(RingUpdateStatus ringUpdateStatus, String str, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = ringUpdateStatus.updateStatus;
        }
        if ((i11 & 2) != 0) {
            j11 = ringUpdateStatus.updateTime;
        }
        return ringUpdateStatus.copy(str, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUpdateStatus() {
        return this.updateStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final RingUpdateStatus copy(String updateStatus, long updateTime) {
        j.h(updateStatus, "updateStatus");
        return new RingUpdateStatus(updateStatus, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RingUpdateStatus)) {
            return false;
        }
        RingUpdateStatus ringUpdateStatus = (RingUpdateStatus) other;
        return j.c(this.updateStatus, ringUpdateStatus.updateStatus) && this.updateTime == ringUpdateStatus.updateTime;
    }

    public final String getUpdateStatus() {
        return this.updateStatus;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        return (this.updateStatus.hashCode() * 31) + Long.hashCode(this.updateTime);
    }

    public String toString() {
        return "RingUpdateStatus(updateStatus=" + this.updateStatus + ", updateTime=" + this.updateTime + ')';
    }
}
