package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J8\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "", "barrierValue", "", "spaceValue", "roomValue", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getBarrierValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRoomValue", "()Ljava/util/List;", "getSpaceValue", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotMapDataValue {

    @c("barrier")
    private final Integer barrierValue;

    @c("auto_area")
    private final List<Integer> roomValue;

    @c("clean")
    private final Integer spaceValue;

    public RobotMapDataValue() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotMapDataValue copy$default(RobotMapDataValue robotMapDataValue, Integer num, Integer num2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = robotMapDataValue.barrierValue;
        }
        if ((i11 & 2) != 0) {
            num2 = robotMapDataValue.spaceValue;
        }
        if ((i11 & 4) != 0) {
            list = robotMapDataValue.roomValue;
        }
        return robotMapDataValue.copy(num, num2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getBarrierValue() {
        return this.barrierValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSpaceValue() {
        return this.spaceValue;
    }

    public final List<Integer> component3() {
        return this.roomValue;
    }

    public final RobotMapDataValue copy(Integer barrierValue, Integer spaceValue, List<Integer> roomValue) {
        return new RobotMapDataValue(barrierValue, spaceValue, roomValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapDataValue)) {
            return false;
        }
        RobotMapDataValue robotMapDataValue = (RobotMapDataValue) other;
        return j.c(this.barrierValue, robotMapDataValue.barrierValue) && j.c(this.spaceValue, robotMapDataValue.spaceValue) && j.c(this.roomValue, robotMapDataValue.roomValue);
    }

    public final Integer getBarrierValue() {
        return this.barrierValue;
    }

    public final List<Integer> getRoomValue() {
        return this.roomValue;
    }

    public final Integer getSpaceValue() {
        return this.spaceValue;
    }

    public int hashCode() {
        Integer num = this.barrierValue;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.spaceValue;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Integer> list = this.roomValue;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "RobotMapDataValue(barrierValue=" + this.barrierValue + ", spaceValue=" + this.spaceValue + ", roomValue=" + this.roomValue + ')';
    }

    public RobotMapDataValue(Integer num, Integer num2, List<Integer> list) {
        this.barrierValue = num;
        this.spaceValue = num2;
        this.roomValue = list;
    }

    public /* synthetic */ RobotMapDataValue(Integer num, Integer num2, List list, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? 255 : num2, (i11 & 4) != 0 ? null : list);
    }
}
