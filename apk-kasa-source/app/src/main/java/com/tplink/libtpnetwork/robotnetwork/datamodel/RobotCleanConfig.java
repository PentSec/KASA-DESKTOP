package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "Ljava/io/Serializable;", "cleanTimes", "", "sweepLevel", "mopLevel", "runningCleanConfig", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotRunningCleanConfig;", "(IIILcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotRunningCleanConfig;)V", "getCleanTimes", "()I", "setCleanTimes", "(I)V", "getMopLevel", "setMopLevel", "getRunningCleanConfig", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotRunningCleanConfig;", "setRunningCleanConfig", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotRunningCleanConfig;)V", "getSweepLevel", "setSweepLevel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotCleanConfig implements Serializable {
    public static final String CISTERN = "cistern";
    public static final String CLEAN_NUMBER = "clean_number";
    public static final int DEFAULT_CLEAN_TIMES = 1;
    public static final int DEFAULT_MOP_LEVEL = 2;
    public static final int DEFAULT_SWEEP_LEVEL = 2;
    public static final String SUCTION = "suction";

    @c(CLEAN_NUMBER)
    private int cleanTimes;

    @c(CISTERN)
    private int mopLevel;

    @c("running_info")
    private RobotRunningCleanConfig runningCleanConfig;

    @c(SUCTION)
    private int sweepLevel;

    public RobotCleanConfig() {
        this(0, 0, 0, null, 15, null);
    }

    public static /* synthetic */ RobotCleanConfig copy$default(RobotCleanConfig robotCleanConfig, int i11, int i12, int i13, RobotRunningCleanConfig robotRunningCleanConfig, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = robotCleanConfig.cleanTimes;
        }
        if ((i14 & 2) != 0) {
            i12 = robotCleanConfig.sweepLevel;
        }
        if ((i14 & 4) != 0) {
            i13 = robotCleanConfig.mopLevel;
        }
        if ((i14 & 8) != 0) {
            robotRunningCleanConfig = robotCleanConfig.runningCleanConfig;
        }
        return robotCleanConfig.copy(i11, i12, i13, robotRunningCleanConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSweepLevel() {
        return this.sweepLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMopLevel() {
        return this.mopLevel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RobotRunningCleanConfig getRunningCleanConfig() {
        return this.runningCleanConfig;
    }

    public final RobotCleanConfig copy(int cleanTimes, int sweepLevel, int mopLevel, RobotRunningCleanConfig runningCleanConfig) {
        return new RobotCleanConfig(cleanTimes, sweepLevel, mopLevel, runningCleanConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanConfig)) {
            return false;
        }
        RobotCleanConfig robotCleanConfig = (RobotCleanConfig) other;
        return this.cleanTimes == robotCleanConfig.cleanTimes && this.sweepLevel == robotCleanConfig.sweepLevel && this.mopLevel == robotCleanConfig.mopLevel && j.c(this.runningCleanConfig, robotCleanConfig.runningCleanConfig);
    }

    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    public final int getMopLevel() {
        return this.mopLevel;
    }

    public final RobotRunningCleanConfig getRunningCleanConfig() {
        return this.runningCleanConfig;
    }

    public final int getSweepLevel() {
        return this.sweepLevel;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.cleanTimes) * 31) + Integer.hashCode(this.sweepLevel)) * 31) + Integer.hashCode(this.mopLevel)) * 31;
        RobotRunningCleanConfig robotRunningCleanConfig = this.runningCleanConfig;
        return iHashCode + (robotRunningCleanConfig == null ? 0 : robotRunningCleanConfig.hashCode());
    }

    public final void setCleanTimes(int i11) {
        this.cleanTimes = i11;
    }

    public final void setMopLevel(int i11) {
        this.mopLevel = i11;
    }

    public final void setRunningCleanConfig(RobotRunningCleanConfig robotRunningCleanConfig) {
        this.runningCleanConfig = robotRunningCleanConfig;
    }

    public final void setSweepLevel(int i11) {
        this.sweepLevel = i11;
    }

    public String toString() {
        return "RobotCleanConfig(cleanTimes=" + this.cleanTimes + ", sweepLevel=" + this.sweepLevel + ", mopLevel=" + this.mopLevel + ", runningCleanConfig=" + this.runningCleanConfig + ')';
    }

    public RobotCleanConfig(int i11, int i12, int i13, RobotRunningCleanConfig robotRunningCleanConfig) {
        this.cleanTimes = i11;
        this.sweepLevel = i12;
        this.mopLevel = i13;
        this.runningCleanConfig = robotRunningCleanConfig;
    }

    public /* synthetic */ RobotCleanConfig(int i11, int i12, int i13, RobotRunningCleanConfig robotRunningCleanConfig, int i14, f fVar) {
        this((i14 & 1) != 0 ? 1 : i11, (i14 & 2) != 0 ? 2 : i12, (i14 & 4) != 0 ? 2 : i13, (i14 & 8) != 0 ? null : robotRunningCleanConfig);
    }
}
