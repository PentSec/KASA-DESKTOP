package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanTimes;", "", "cleanTimes", "", "(I)V", "getCleanTimes", "()I", "setCleanTimes", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotCleanTimes {

    @c(RobotCleanConfig.CLEAN_NUMBER)
    private int cleanTimes;

    public RobotCleanTimes(int i11) {
        this.cleanTimes = i11;
    }

    public static /* synthetic */ RobotCleanTimes copy$default(RobotCleanTimes robotCleanTimes, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotCleanTimes.cleanTimes;
        }
        return robotCleanTimes.copy(i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    public final RobotCleanTimes copy(int cleanTimes) {
        return new RobotCleanTimes(cleanTimes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RobotCleanTimes) && this.cleanTimes == ((RobotCleanTimes) other).cleanTimes;
    }

    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    public int hashCode() {
        return Integer.hashCode(this.cleanTimes);
    }

    public final void setCleanTimes(int i11) {
        this.cleanTimes = i11;
    }

    public String toString() {
        return "RobotCleanTimes(cleanTimes=" + this.cleanTimes + ')';
    }
}
