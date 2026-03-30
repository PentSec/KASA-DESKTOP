package com.tplink.libtpnetwork.robotnetwork.datamodel;

import androidx.databinding.library.baseAdapters.BR;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetCleanRecordParams;", "", "recordIndex", "", "error", "cleanTime", "cleanArea", "dustCollection", "", "taskType", "startType", "(IIIIZII)V", "getCleanArea", "()I", "getCleanTime", "getDustCollection", "()Z", "getError", "getRecordIndex", "getStartType", "getTaskType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SetCleanRecordParams {

    @c(RobotCleanInfo.CLEAN_AREA)
    private final int cleanArea;

    @c(RobotCleanInfo.CLEAN_TIME)
    private final int cleanTime;

    @c("dust_collection")
    private final boolean dustCollection;
    private final int error;

    @c("record_index")
    private final int recordIndex;

    @c("start_type")
    private final int startType;

    @c("task_type")
    private final int taskType;

    public SetCleanRecordParams() {
        this(0, 0, 0, 0, false, 0, 0, BR.liveTagVisible, null);
    }

    public static /* synthetic */ SetCleanRecordParams copy$default(SetCleanRecordParams setCleanRecordParams, int i11, int i12, int i13, int i14, boolean z11, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i11 = setCleanRecordParams.recordIndex;
        }
        if ((i17 & 2) != 0) {
            i12 = setCleanRecordParams.error;
        }
        int i18 = i12;
        if ((i17 & 4) != 0) {
            i13 = setCleanRecordParams.cleanTime;
        }
        int i19 = i13;
        if ((i17 & 8) != 0) {
            i14 = setCleanRecordParams.cleanArea;
        }
        int i21 = i14;
        if ((i17 & 16) != 0) {
            z11 = setCleanRecordParams.dustCollection;
        }
        boolean z12 = z11;
        if ((i17 & 32) != 0) {
            i15 = setCleanRecordParams.taskType;
        }
        int i22 = i15;
        if ((i17 & 64) != 0) {
            i16 = setCleanRecordParams.startType;
        }
        return setCleanRecordParams.copy(i11, i18, i19, i21, z12, i22, i16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRecordIndex() {
        return this.recordIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCleanTime() {
        return this.cleanTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCleanArea() {
        return this.cleanArea;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDustCollection() {
        return this.dustCollection;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStartType() {
        return this.startType;
    }

    public final SetCleanRecordParams copy(int recordIndex, int error, int cleanTime, int cleanArea, boolean dustCollection, int taskType, int startType) {
        return new SetCleanRecordParams(recordIndex, error, cleanTime, cleanArea, dustCollection, taskType, startType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetCleanRecordParams)) {
            return false;
        }
        SetCleanRecordParams setCleanRecordParams = (SetCleanRecordParams) other;
        return this.recordIndex == setCleanRecordParams.recordIndex && this.error == setCleanRecordParams.error && this.cleanTime == setCleanRecordParams.cleanTime && this.cleanArea == setCleanRecordParams.cleanArea && this.dustCollection == setCleanRecordParams.dustCollection && this.taskType == setCleanRecordParams.taskType && this.startType == setCleanRecordParams.startType;
    }

    public final int getCleanArea() {
        return this.cleanArea;
    }

    public final int getCleanTime() {
        return this.cleanTime;
    }

    public final boolean getDustCollection() {
        return this.dustCollection;
    }

    public final int getError() {
        return this.error;
    }

    public final int getRecordIndex() {
        return this.recordIndex;
    }

    public final int getStartType() {
        return this.startType;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.recordIndex) * 31) + Integer.hashCode(this.error)) * 31) + Integer.hashCode(this.cleanTime)) * 31) + Integer.hashCode(this.cleanArea)) * 31;
        boolean z11 = this.dustCollection;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((((iHashCode + r12) * 31) + Integer.hashCode(this.taskType)) * 31) + Integer.hashCode(this.startType);
    }

    public String toString() {
        return "SetCleanRecordParams(recordIndex=" + this.recordIndex + ", error=" + this.error + ", cleanTime=" + this.cleanTime + ", cleanArea=" + this.cleanArea + ", dustCollection=" + this.dustCollection + ", taskType=" + this.taskType + ", startType=" + this.startType + ')';
    }

    public SetCleanRecordParams(int i11, int i12, int i13, int i14, boolean z11, int i15, int i16) {
        this.recordIndex = i11;
        this.error = i12;
        this.cleanTime = i13;
        this.cleanArea = i14;
        this.dustCollection = z11;
        this.taskType = i15;
        this.startType = i16;
    }

    public /* synthetic */ SetCleanRecordParams(int i11, int i12, int i13, int i14, boolean z11, int i15, int i16, int i17, f fVar) {
        this((i17 & 1) != 0 ? 1223 : i11, (i17 & 2) != 0 ? 0 : i12, (i17 & 4) == 0 ? i13 : 1223, (i17 & 8) != 0 ? 1225 : i14, (i17 & 16) != 0 ? true : z11, (i17 & 32) != 0 ? 1 : i15, (i17 & 64) != 0 ? 1 : i16);
    }
}
