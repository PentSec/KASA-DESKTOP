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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u0000 52\u00020\u0001:\u00015BU\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b3\u00104J\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J^\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0016\u001a\u00020\tHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001J\u0019\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u0006R(\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)R\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b/\u0010,\"\u0004\b0\u0010.R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.¨\u00066"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "Landroid/os/Parcelable;", "Lcom/tplink/iot/cloud/bean/robot/RobotCleanItemParams;", "toCloudModel", "", "component1", "()Ljava/lang/Integer;", "", "component2", "", "component3", "component4", "component5", "component6", "id", "vertexes", "type", "cleanTimes", "sweepLevel", "mopLevel", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;III)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lpf0/j;", "writeToParcel", "Ljava/lang/Integer;", "getId", "Ljava/util/List;", "getVertexes", "()Ljava/util/List;", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "I", "getCleanTimes", "()I", "setCleanTimes", "(I)V", "getSweepLevel", "setSweepLevel", "getMopLevel", "setMopLevel", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;III)V", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotCleanItemParams implements Parcelable {

    @c(RobotCleanConfig.CLEAN_NUMBER)
    private int cleanTimes;

    @c("id")
    private final Integer id;

    @c(RobotCleanConfig.CISTERN)
    private int mopLevel;

    @c(RobotCleanConfig.SUCTION)
    private int sweepLevel;

    @c("type")
    private final String type;

    @c("vertexs")
    private final List<List<Integer>> vertexes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<RobotCleanItemParams> CREATOR = new Creator();

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams$Companion;", "", "()V", "createFromCloudModel", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "cloudParams", "Lcom/tplink/iot/cloud/bean/robot/RobotCleanItemParams;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotCleanItemParams createFromCloudModel(com.tplink.iot.cloud.bean.robot.RobotCleanItemParams cloudParams) {
            j.h(cloudParams, "cloudParams");
            return new RobotCleanItemParams(cloudParams.getId(), cloudParams.getVertexes(), cloudParams.getType(), cloudParams.getCleanTimes(), cloudParams.getSweepLevel(), cloudParams.getMopLevel());
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RobotCleanItemParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RobotCleanItemParams createFromParcel(Parcel parcel) {
            j.h(parcel, "parcel");
            ArrayList arrayList = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    int i13 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i13);
                    for (int i14 = 0; i14 != i13; i14++) {
                        arrayList2.add(Integer.valueOf(parcel.readInt()));
                    }
                    arrayList.add(arrayList2);
                }
            }
            return new RobotCleanItemParams(numValueOf, arrayList, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RobotCleanItemParams[] newArray(int i11) {
            return new RobotCleanItemParams[i11];
        }
    }

    public RobotCleanItemParams() {
        this(null, null, null, 0, 0, 0, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotCleanItemParams copy$default(RobotCleanItemParams robotCleanItemParams, Integer num, List list, String str, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = robotCleanItemParams.id;
        }
        if ((i14 & 2) != 0) {
            list = robotCleanItemParams.vertexes;
        }
        List list2 = list;
        if ((i14 & 4) != 0) {
            str = robotCleanItemParams.type;
        }
        String str2 = str;
        if ((i14 & 8) != 0) {
            i11 = robotCleanItemParams.cleanTimes;
        }
        int i15 = i11;
        if ((i14 & 16) != 0) {
            i12 = robotCleanItemParams.sweepLevel;
        }
        int i16 = i12;
        if ((i14 & 32) != 0) {
            i13 = robotCleanItemParams.mopLevel;
        }
        return robotCleanItemParams.copy(num, list2, str2, i15, i16, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    public final List<List<Integer>> component2() {
        return this.vertexes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSweepLevel() {
        return this.sweepLevel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMopLevel() {
        return this.mopLevel;
    }

    public final RobotCleanItemParams copy(Integer id2, List<? extends List<Integer>> vertexes, String type, int cleanTimes, int sweepLevel, int mopLevel) {
        return new RobotCleanItemParams(id2, vertexes, type, cleanTimes, sweepLevel, mopLevel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanItemParams)) {
            return false;
        }
        RobotCleanItemParams robotCleanItemParams = (RobotCleanItemParams) other;
        return j.c(this.id, robotCleanItemParams.id) && j.c(this.vertexes, robotCleanItemParams.vertexes) && j.c(this.type, robotCleanItemParams.type) && this.cleanTimes == robotCleanItemParams.cleanTimes && this.sweepLevel == robotCleanItemParams.sweepLevel && this.mopLevel == robotCleanItemParams.mopLevel;
    }

    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    public final Integer getId() {
        return this.id;
    }

    public final int getMopLevel() {
        return this.mopLevel;
    }

    public final int getSweepLevel() {
        return this.sweepLevel;
    }

    public final String getType() {
        return this.type;
    }

    public final List<List<Integer>> getVertexes() {
        return this.vertexes;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<List<Integer>> list = this.vertexes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.type;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.cleanTimes)) * 31) + Integer.hashCode(this.sweepLevel)) * 31) + Integer.hashCode(this.mopLevel);
    }

    public final void setCleanTimes(int i11) {
        this.cleanTimes = i11;
    }

    public final void setMopLevel(int i11) {
        this.mopLevel = i11;
    }

    public final void setSweepLevel(int i11) {
        this.sweepLevel = i11;
    }

    public final com.tplink.iot.cloud.bean.robot.RobotCleanItemParams toCloudModel() {
        return new com.tplink.iot.cloud.bean.robot.RobotCleanItemParams(this.id, this.vertexes, this.type, this.cleanTimes, this.sweepLevel, this.mopLevel);
    }

    public String toString() {
        return "RobotCleanItemParams(id=" + this.id + ", vertexes=" + this.vertexes + ", type=" + this.type + ", cleanTimes=" + this.cleanTimes + ", sweepLevel=" + this.sweepLevel + ", mopLevel=" + this.mopLevel + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i11) {
        j.h(out, "out");
        Integer num = this.id;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        List<List<Integer>> list = this.vertexes;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            for (List<Integer> list2 : list) {
                out.writeInt(list2.size());
                Iterator<Integer> it = list2.iterator();
                while (it.hasNext()) {
                    out.writeInt(it.next().intValue());
                }
            }
        }
        out.writeString(this.type);
        out.writeInt(this.cleanTimes);
        out.writeInt(this.sweepLevel);
        out.writeInt(this.mopLevel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RobotCleanItemParams(Integer num, List<? extends List<Integer>> list, String str, int i11, int i12, int i13) {
        this.id = num;
        this.vertexes = list;
        this.type = str;
        this.cleanTimes = i11;
        this.sweepLevel = i12;
        this.mopLevel = i13;
    }

    public /* synthetic */ RobotCleanItemParams(Integer num, List list, String str, int i11, int i12, int i13, int i14, f fVar) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) == 0 ? list : null, (i14 & 4) != 0 ? "room" : str, (i14 & 8) != 0 ? 1 : i11, (i14 & 16) != 0 ? 2 : i12, (i14 & 32) != 0 ? 2 : i13);
    }
}
