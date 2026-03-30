package com.tplink.libtpnetwork.robotnetwork.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b8\u00109J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\u0002HÆ\u0003J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\t\u0010\r\u001a\u00020\u0002HÆ\u0003Jc\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0019\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0002HÖ\u0001J\u0019\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0002HÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b,\u0010&R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b-\u0010&R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010$\u001a\u0004\b.\u0010&\"\u0004\b/\u00100R\u001a\u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b4\u0010&R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b5\u0010&R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010$\u001a\u0004\b6\u0010&\"\u0004\b7\u00100¨\u0006:"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "Landroid/os/Parcelable;", "", "component1", "", "component2", "component3", "component4", "component5", "", "component6", "component7", "component8", "component9", "recordIndex", "timestamp", "error", "cleanTime", "cleanArea", "dustCollection", "taskType", "startType", "areaUnit", "copy", "", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lpf0/j;", "writeToParcel", "I", "getRecordIndex", "()I", "J", "getTimestamp", "()J", "setTimestamp", "(J)V", "getError", "getCleanTime", "getCleanArea", "setCleanArea", "(I)V", "Z", "getDustCollection", "()Z", "getTaskType", "getStartType", "getAreaUnit", "setAreaUnit", "<init>", "(IJIIIZIII)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CleanRecord implements Parcelable {
    public static final Parcelable.Creator<CleanRecord> CREATOR = new Creator();
    private int areaUnit;

    @c(RobotCleanInfo.CLEAN_AREA)
    private int cleanArea;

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
    private long timestamp;

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CleanRecord> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CleanRecord createFromParcel(Parcel parcel) {
            j.h(parcel, "parcel");
            return new CleanRecord(parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CleanRecord[] newArray(int i11) {
            return new CleanRecord[i11];
        }
    }

    public CleanRecord(int i11, long j11, int i12, int i13, int i14, boolean z11, int i15, int i16, int i17) {
        this.recordIndex = i11;
        this.timestamp = j11;
        this.error = i12;
        this.cleanTime = i13;
        this.cleanArea = i14;
        this.dustCollection = z11;
        this.taskType = i15;
        this.startType = i16;
        this.areaUnit = i17;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRecordIndex() {
        return this.recordIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCleanTime() {
        return this.cleanTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCleanArea() {
        return this.cleanArea;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getDustCollection() {
        return this.dustCollection;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStartType() {
        return this.startType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAreaUnit() {
        return this.areaUnit;
    }

    public final CleanRecord copy(int recordIndex, long timestamp, int error, int cleanTime, int cleanArea, boolean dustCollection, int taskType, int startType, int areaUnit) {
        return new CleanRecord(recordIndex, timestamp, error, cleanTime, cleanArea, dustCollection, taskType, startType, areaUnit);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanRecord)) {
            return false;
        }
        CleanRecord cleanRecord = (CleanRecord) other;
        return this.recordIndex == cleanRecord.recordIndex && this.timestamp == cleanRecord.timestamp && this.error == cleanRecord.error && this.cleanTime == cleanRecord.cleanTime && this.cleanArea == cleanRecord.cleanArea && this.dustCollection == cleanRecord.dustCollection && this.taskType == cleanRecord.taskType && this.startType == cleanRecord.startType && this.areaUnit == cleanRecord.areaUnit;
    }

    public final int getAreaUnit() {
        return this.areaUnit;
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

    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.recordIndex) * 31) + Long.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.error)) * 31) + Integer.hashCode(this.cleanTime)) * 31) + Integer.hashCode(this.cleanArea)) * 31;
        boolean z11 = this.dustCollection;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((((((iHashCode + r12) * 31) + Integer.hashCode(this.taskType)) * 31) + Integer.hashCode(this.startType)) * 31) + Integer.hashCode(this.areaUnit);
    }

    public final void setAreaUnit(int i11) {
        this.areaUnit = i11;
    }

    public final void setCleanArea(int i11) {
        this.cleanArea = i11;
    }

    public final void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public String toString() {
        return "CleanRecord(recordIndex=" + this.recordIndex + ", timestamp=" + this.timestamp + ", error=" + this.error + ", cleanTime=" + this.cleanTime + ", cleanArea=" + this.cleanArea + ", dustCollection=" + this.dustCollection + ", taskType=" + this.taskType + ", startType=" + this.startType + ", areaUnit=" + this.areaUnit + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i11) {
        j.h(out, "out");
        out.writeInt(this.recordIndex);
        out.writeLong(this.timestamp);
        out.writeInt(this.error);
        out.writeInt(this.cleanTime);
        out.writeInt(this.cleanArea);
        out.writeInt(this.dustCollection ? 1 : 0);
        out.writeInt(this.taskType);
        out.writeInt(this.startType);
        out.writeInt(this.areaUnit);
    }

    public /* synthetic */ CleanRecord(int i11, long j11, int i12, int i13, int i14, boolean z11, int i15, int i16, int i17, int i18, f fVar) {
        this(i11, j11, i12, i13, i14, z11, i15, i16, (i18 & 256) != 0 ? 0 : i17);
    }
}
