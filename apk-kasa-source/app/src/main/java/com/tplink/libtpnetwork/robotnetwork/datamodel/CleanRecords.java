package com.tplink.libtpnetwork.robotnetwork.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\u0002HÆ\u0003JM\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0002HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b#\u0010!R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010&R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b,\u0010!\"\u0004\b-\u0010&¨\u00060"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "Landroid/os/Parcelable;", "", "component1", "component2", "component3", "component4", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "component5", "component6", "totalTime", "totalArea", "totalNumber", "recordListNum", "recordList", "areaUnit", "copy", "", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lpf0/j;", "writeToParcel", "I", "getTotalTime", "()I", "getTotalArea", "getTotalNumber", "getRecordListNum", "setRecordListNum", "(I)V", "Ljava/util/List;", "getRecordList", "()Ljava/util/List;", "setRecordList", "(Ljava/util/List;)V", "getAreaUnit", "setAreaUnit", "<init>", "(IIIILjava/util/List;I)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CleanRecords implements Parcelable {
    public static final Parcelable.Creator<CleanRecords> CREATOR = new Creator();
    private int areaUnit;

    @c("record_list")
    private List<CleanRecord> recordList;

    @c("record_list_num")
    private int recordListNum;

    @c("total_area")
    private final int totalArea;

    @c("total_number")
    private final int totalNumber;

    @c("total_time")
    private final int totalTime;

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CleanRecords> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CleanRecords createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            j.h(parcel, "parcel");
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            int i13 = parcel.readInt();
            int i14 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList2.add(CleanRecord.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new CleanRecords(i11, i12, i13, i14, arrayList, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CleanRecords[] newArray(int i11) {
            return new CleanRecords[i11];
        }
    }

    public CleanRecords(int i11, int i12, int i13, int i14, List<CleanRecord> list, int i15) {
        this.totalTime = i11;
        this.totalArea = i12;
        this.totalNumber = i13;
        this.recordListNum = i14;
        this.recordList = list;
        this.areaUnit = i15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CleanRecords copy$default(CleanRecords cleanRecords, int i11, int i12, int i13, int i14, List list, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i11 = cleanRecords.totalTime;
        }
        if ((i16 & 2) != 0) {
            i12 = cleanRecords.totalArea;
        }
        int i17 = i12;
        if ((i16 & 4) != 0) {
            i13 = cleanRecords.totalNumber;
        }
        int i18 = i13;
        if ((i16 & 8) != 0) {
            i14 = cleanRecords.recordListNum;
        }
        int i19 = i14;
        if ((i16 & 16) != 0) {
            list = cleanRecords.recordList;
        }
        List list2 = list;
        if ((i16 & 32) != 0) {
            i15 = cleanRecords.areaUnit;
        }
        return cleanRecords.copy(i11, i17, i18, i19, list2, i15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalTime() {
        return this.totalTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalArea() {
        return this.totalArea;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalNumber() {
        return this.totalNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRecordListNum() {
        return this.recordListNum;
    }

    public final List<CleanRecord> component5() {
        return this.recordList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAreaUnit() {
        return this.areaUnit;
    }

    public final CleanRecords copy(int totalTime, int totalArea, int totalNumber, int recordListNum, List<CleanRecord> recordList, int areaUnit) {
        return new CleanRecords(totalTime, totalArea, totalNumber, recordListNum, recordList, areaUnit);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanRecords)) {
            return false;
        }
        CleanRecords cleanRecords = (CleanRecords) other;
        return this.totalTime == cleanRecords.totalTime && this.totalArea == cleanRecords.totalArea && this.totalNumber == cleanRecords.totalNumber && this.recordListNum == cleanRecords.recordListNum && j.c(this.recordList, cleanRecords.recordList) && this.areaUnit == cleanRecords.areaUnit;
    }

    public final int getAreaUnit() {
        return this.areaUnit;
    }

    public final List<CleanRecord> getRecordList() {
        return this.recordList;
    }

    public final int getRecordListNum() {
        return this.recordListNum;
    }

    public final int getTotalArea() {
        return this.totalArea;
    }

    public final int getTotalNumber() {
        return this.totalNumber;
    }

    public final int getTotalTime() {
        return this.totalTime;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.totalTime) * 31) + Integer.hashCode(this.totalArea)) * 31) + Integer.hashCode(this.totalNumber)) * 31) + Integer.hashCode(this.recordListNum)) * 31;
        List<CleanRecord> list = this.recordList;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.areaUnit);
    }

    public final void setAreaUnit(int i11) {
        this.areaUnit = i11;
    }

    public final void setRecordList(List<CleanRecord> list) {
        this.recordList = list;
    }

    public final void setRecordListNum(int i11) {
        this.recordListNum = i11;
    }

    public String toString() {
        return "CleanRecords(totalTime=" + this.totalTime + ", totalArea=" + this.totalArea + ", totalNumber=" + this.totalNumber + ", recordListNum=" + this.recordListNum + ", recordList=" + this.recordList + ", areaUnit=" + this.areaUnit + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i11) {
        j.h(out, "out");
        out.writeInt(this.totalTime);
        out.writeInt(this.totalArea);
        out.writeInt(this.totalNumber);
        out.writeInt(this.recordListNum);
        List<CleanRecord> list = this.recordList;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator<CleanRecord> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(out, i11);
            }
        }
        out.writeInt(this.areaUnit);
    }

    public /* synthetic */ CleanRecords(int i11, int i12, int i13, int i14, List list, int i15, int i16, f fVar) {
        this(i11, i12, i13, i14, list, (i16 & 32) != 0 ? 0 : i15);
    }
}
