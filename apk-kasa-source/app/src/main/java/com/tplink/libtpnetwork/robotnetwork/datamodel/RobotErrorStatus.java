package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotErrorStatus;", "", "errorCode", "", "errorId", "", "(IJ)V", "getErrorCode", "()I", "getErrorId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotErrorStatus {

    @c("code")
    private final int errorCode;

    @c("id")
    private final long errorId;

    public RobotErrorStatus(int i11, long j11) {
        this.errorCode = i11;
        this.errorId = j11;
    }

    public static /* synthetic */ RobotErrorStatus copy$default(RobotErrorStatus robotErrorStatus, int i11, long j11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotErrorStatus.errorCode;
        }
        if ((i12 & 2) != 0) {
            j11 = robotErrorStatus.errorId;
        }
        return robotErrorStatus.copy(i11, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getErrorId() {
        return this.errorId;
    }

    public final RobotErrorStatus copy(int errorCode, long errorId) {
        return new RobotErrorStatus(errorCode, errorId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotErrorStatus)) {
            return false;
        }
        RobotErrorStatus robotErrorStatus = (RobotErrorStatus) other;
        return this.errorCode == robotErrorStatus.errorCode && this.errorId == robotErrorStatus.errorId;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final long getErrorId() {
        return this.errorId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.errorCode) * 31) + Long.hashCode(this.errorId);
    }

    public String toString() {
        return "RobotErrorStatus(errorCode=" + this.errorCode + ", errorId=" + this.errorId + ')';
    }
}
