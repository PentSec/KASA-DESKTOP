package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanInfo;", "", "cleanTime", "", "cleanArea", "unCleanArea", "(III)V", "getCleanArea", "()I", "setCleanArea", "(I)V", "getCleanTime", "setCleanTime", "getUnCleanArea", "setUnCleanArea", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotCleanInfo {
    public static final String CLEAN_AREA = "clean_area";
    public static final String CLEAN_TIME = "clean_time";
    public static final int DEFAULT_CLEAN_AREA = 0;
    public static final int DEFAULT_CLEAN_TIME = 0;
    public static final int DEFAULT_UNCLEAN_AREA = 0;
    public static final String UNCLEAN_AREA = "unclean_area";

    @c(CLEAN_AREA)
    private int cleanArea;

    @c(CLEAN_TIME)
    private int cleanTime;

    @c(UNCLEAN_AREA)
    private int unCleanArea;

    public RobotCleanInfo() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ RobotCleanInfo copy$default(RobotCleanInfo robotCleanInfo, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = robotCleanInfo.cleanTime;
        }
        if ((i14 & 2) != 0) {
            i12 = robotCleanInfo.cleanArea;
        }
        if ((i14 & 4) != 0) {
            i13 = robotCleanInfo.unCleanArea;
        }
        return robotCleanInfo.copy(i11, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCleanTime() {
        return this.cleanTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCleanArea() {
        return this.cleanArea;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUnCleanArea() {
        return this.unCleanArea;
    }

    public final RobotCleanInfo copy(int cleanTime, int cleanArea, int unCleanArea) {
        return new RobotCleanInfo(cleanTime, cleanArea, unCleanArea);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanInfo)) {
            return false;
        }
        RobotCleanInfo robotCleanInfo = (RobotCleanInfo) other;
        return this.cleanTime == robotCleanInfo.cleanTime && this.cleanArea == robotCleanInfo.cleanArea && this.unCleanArea == robotCleanInfo.unCleanArea;
    }

    public final int getCleanArea() {
        return this.cleanArea;
    }

    public final int getCleanTime() {
        return this.cleanTime;
    }

    public final int getUnCleanArea() {
        return this.unCleanArea;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.cleanTime) * 31) + Integer.hashCode(this.cleanArea)) * 31) + Integer.hashCode(this.unCleanArea);
    }

    public final void setCleanArea(int i11) {
        this.cleanArea = i11;
    }

    public final void setCleanTime(int i11) {
        this.cleanTime = i11;
    }

    public final void setUnCleanArea(int i11) {
        this.unCleanArea = i11;
    }

    public String toString() {
        return "RobotCleanInfo(cleanTime=" + this.cleanTime + ", cleanArea=" + this.cleanArea + ", unCleanArea=" + this.unCleanArea + ')';
    }

    public RobotCleanInfo(int i11, int i12, int i13) {
        this.cleanTime = i11;
        this.cleanArea = i12;
        this.unCleanArea = i13;
    }

    public /* synthetic */ RobotCleanInfo(int i11, int i12, int i13, int i14, f fVar) {
        this((i14 & 1) != 0 ? 0 : i11, (i14 & 2) != 0 ? 0 : i12, (i14 & 4) != 0 ? 0 : i13);
    }
}
