package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPromptStatus;", "", "promptCode", "", "promptId", "", "(IJ)V", "getPromptCode", "()I", "getPromptId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotPromptStatus {

    @c("code")
    private final int promptCode;

    @c("id")
    private final long promptId;

    public RobotPromptStatus(int i11, long j11) {
        this.promptCode = i11;
        this.promptId = j11;
    }

    public static /* synthetic */ RobotPromptStatus copy$default(RobotPromptStatus robotPromptStatus, int i11, long j11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotPromptStatus.promptCode;
        }
        if ((i12 & 2) != 0) {
            j11 = robotPromptStatus.promptId;
        }
        return robotPromptStatus.copy(i11, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPromptCode() {
        return this.promptCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPromptId() {
        return this.promptId;
    }

    public final RobotPromptStatus copy(int promptCode, long promptId) {
        return new RobotPromptStatus(promptCode, promptId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotPromptStatus)) {
            return false;
        }
        RobotPromptStatus robotPromptStatus = (RobotPromptStatus) other;
        return this.promptCode == robotPromptStatus.promptCode && this.promptId == robotPromptStatus.promptId;
    }

    public final int getPromptCode() {
        return this.promptCode;
    }

    public final long getPromptId() {
        return this.promptId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.promptCode) * 31) + Long.hashCode(this.promptId);
    }

    public String toString() {
        return "RobotPromptStatus(promptCode=" + this.promptCode + ", promptId=" + this.promptId + ')';
    }
}
