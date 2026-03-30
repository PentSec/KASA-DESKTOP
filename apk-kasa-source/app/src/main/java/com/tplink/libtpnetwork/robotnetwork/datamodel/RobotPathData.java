package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003JP\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "", "pathId", "", "startPos", "pointCounts", "posLen", "posLz4Len", "posArray", "", "(IIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getPathId", "()I", "getPointCounts", "getPosArray", "()Ljava/lang/String;", "getPosLen", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPosLz4Len", "getStartPos", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotPathData {

    @c("path_id")
    private final int pathId;

    @c("point_counts")
    private final int pointCounts;

    @c("pos_array")
    private final String posArray;

    @c("pos_len")
    private final Integer posLen;

    @c("pos_lz4len")
    private final Integer posLz4Len;

    @c("start_pos")
    private final int startPos;

    public RobotPathData(int i11, int i12, int i13, Integer num, Integer num2, String str) {
        this.pathId = i11;
        this.startPos = i12;
        this.pointCounts = i13;
        this.posLen = num;
        this.posLz4Len = num2;
        this.posArray = str;
    }

    public static /* synthetic */ RobotPathData copy$default(RobotPathData robotPathData, int i11, int i12, int i13, Integer num, Integer num2, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = robotPathData.pathId;
        }
        if ((i14 & 2) != 0) {
            i12 = robotPathData.startPos;
        }
        int i15 = i12;
        if ((i14 & 4) != 0) {
            i13 = robotPathData.pointCounts;
        }
        int i16 = i13;
        if ((i14 & 8) != 0) {
            num = robotPathData.posLen;
        }
        Integer num3 = num;
        if ((i14 & 16) != 0) {
            num2 = robotPathData.posLz4Len;
        }
        Integer num4 = num2;
        if ((i14 & 32) != 0) {
            str = robotPathData.posArray;
        }
        return robotPathData.copy(i11, i15, i16, num3, num4, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPathId() {
        return this.pathId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartPos() {
        return this.startPos;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPointCounts() {
        return this.pointCounts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPosLen() {
        return this.posLen;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPosLz4Len() {
        return this.posLz4Len;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPosArray() {
        return this.posArray;
    }

    public final RobotPathData copy(int pathId, int startPos, int pointCounts, Integer posLen, Integer posLz4Len, String posArray) {
        return new RobotPathData(pathId, startPos, pointCounts, posLen, posLz4Len, posArray);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotPathData)) {
            return false;
        }
        RobotPathData robotPathData = (RobotPathData) other;
        return this.pathId == robotPathData.pathId && this.startPos == robotPathData.startPos && this.pointCounts == robotPathData.pointCounts && j.c(this.posLen, robotPathData.posLen) && j.c(this.posLz4Len, robotPathData.posLz4Len) && j.c(this.posArray, robotPathData.posArray);
    }

    public final int getPathId() {
        return this.pathId;
    }

    public final int getPointCounts() {
        return this.pointCounts;
    }

    public final String getPosArray() {
        return this.posArray;
    }

    public final Integer getPosLen() {
        return this.posLen;
    }

    public final Integer getPosLz4Len() {
        return this.posLz4Len;
    }

    public final int getStartPos() {
        return this.startPos;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.pathId) * 31) + Integer.hashCode(this.startPos)) * 31) + Integer.hashCode(this.pointCounts)) * 31;
        Integer num = this.posLen;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.posLz4Len;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.posArray;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RobotPathData(pathId=" + this.pathId + ", startPos=" + this.startPos + ", pointCounts=" + this.pointCounts + ", posLen=" + this.posLen + ", posLz4Len=" + this.posLz4Len + ", posArray=" + this.posArray + ')';
    }

    public /* synthetic */ RobotPathData(int i11, int i12, int i13, Integer num, Integer num2, String str, int i14, f fVar) {
        this(i11, (i14 & 2) != 0 ? 0 : i12, (i14 & 4) == 0 ? i13 : 0, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : num2, (i14 & 32) == 0 ? str : null);
    }
}
