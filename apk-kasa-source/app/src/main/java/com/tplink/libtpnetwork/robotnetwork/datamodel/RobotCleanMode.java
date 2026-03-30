package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanMode;", "", "cleanMode", "", "workStatus", "", "(ILjava/lang/Boolean;)V", "getCleanMode", "()I", "getWorkStatus", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(ILjava/lang/Boolean;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanMode;", "equals", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotCleanMode {
    public static final String CLEAN_STATUS = "clean_status";

    @c(CLEAN_STATUS)
    private final int cleanMode;

    @c("is_working")
    private final Boolean workStatus;

    public RobotCleanMode(int i11, Boolean bool) {
        this.cleanMode = i11;
        this.workStatus = bool;
    }

    public static /* synthetic */ RobotCleanMode copy$default(RobotCleanMode robotCleanMode, int i11, Boolean bool, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotCleanMode.cleanMode;
        }
        if ((i12 & 2) != 0) {
            bool = robotCleanMode.workStatus;
        }
        return robotCleanMode.copy(i11, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCleanMode() {
        return this.cleanMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getWorkStatus() {
        return this.workStatus;
    }

    public final RobotCleanMode copy(int cleanMode, Boolean workStatus) {
        return new RobotCleanMode(cleanMode, workStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanMode)) {
            return false;
        }
        RobotCleanMode robotCleanMode = (RobotCleanMode) other;
        return this.cleanMode == robotCleanMode.cleanMode && j.c(this.workStatus, robotCleanMode.workStatus);
    }

    public final int getCleanMode() {
        return this.cleanMode;
    }

    public final Boolean getWorkStatus() {
        return this.workStatus;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.cleanMode) * 31;
        Boolean bool = this.workStatus;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "RobotCleanMode(cleanMode=" + this.cleanMode + ", workStatus=" + this.workStatus + ')';
    }

    public /* synthetic */ RobotCleanMode(int i11, Boolean bool, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? Boolean.FALSE : bool);
    }
}
