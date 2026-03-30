package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJV\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EditRoomDataExtraParam;", "", "splitRoomId", "", "splitPoint1", "", "splitPoint2", "mergeRoomId1", "mergeRoomId2", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getMergeRoomId1", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMergeRoomId2", "getSplitPoint1", "()Ljava/util/List;", "getSplitPoint2", "getSplitRoomId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EditRoomDataExtraParam;", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EditRoomDataExtraParam {

    @c("pixel1")
    private final Integer mergeRoomId1;

    @c("pixel2")
    private final Integer mergeRoomId2;

    @c("p1")
    private final List<Integer> splitPoint1;

    @c("p2")
    private final List<Integer> splitPoint2;

    @c("pixel")
    private final Integer splitRoomId;

    public EditRoomDataExtraParam() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EditRoomDataExtraParam copy$default(EditRoomDataExtraParam editRoomDataExtraParam, Integer num, List list, List list2, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = editRoomDataExtraParam.splitRoomId;
        }
        if ((i11 & 2) != 0) {
            list = editRoomDataExtraParam.splitPoint1;
        }
        List list3 = list;
        if ((i11 & 4) != 0) {
            list2 = editRoomDataExtraParam.splitPoint2;
        }
        List list4 = list2;
        if ((i11 & 8) != 0) {
            num2 = editRoomDataExtraParam.mergeRoomId1;
        }
        Integer num4 = num2;
        if ((i11 & 16) != 0) {
            num3 = editRoomDataExtraParam.mergeRoomId2;
        }
        return editRoomDataExtraParam.copy(num, list3, list4, num4, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSplitRoomId() {
        return this.splitRoomId;
    }

    public final List<Integer> component2() {
        return this.splitPoint1;
    }

    public final List<Integer> component3() {
        return this.splitPoint2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMergeRoomId1() {
        return this.mergeRoomId1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMergeRoomId2() {
        return this.mergeRoomId2;
    }

    public final EditRoomDataExtraParam copy(Integer splitRoomId, List<Integer> splitPoint1, List<Integer> splitPoint2, Integer mergeRoomId1, Integer mergeRoomId2) {
        return new EditRoomDataExtraParam(splitRoomId, splitPoint1, splitPoint2, mergeRoomId1, mergeRoomId2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditRoomDataExtraParam)) {
            return false;
        }
        EditRoomDataExtraParam editRoomDataExtraParam = (EditRoomDataExtraParam) other;
        return j.c(this.splitRoomId, editRoomDataExtraParam.splitRoomId) && j.c(this.splitPoint1, editRoomDataExtraParam.splitPoint1) && j.c(this.splitPoint2, editRoomDataExtraParam.splitPoint2) && j.c(this.mergeRoomId1, editRoomDataExtraParam.mergeRoomId1) && j.c(this.mergeRoomId2, editRoomDataExtraParam.mergeRoomId2);
    }

    public final Integer getMergeRoomId1() {
        return this.mergeRoomId1;
    }

    public final Integer getMergeRoomId2() {
        return this.mergeRoomId2;
    }

    public final List<Integer> getSplitPoint1() {
        return this.splitPoint1;
    }

    public final List<Integer> getSplitPoint2() {
        return this.splitPoint2;
    }

    public final Integer getSplitRoomId() {
        return this.splitRoomId;
    }

    public int hashCode() {
        Integer num = this.splitRoomId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.splitPoint1;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.splitPoint2;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.mergeRoomId1;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.mergeRoomId2;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "EditRoomDataExtraParam(splitRoomId=" + this.splitRoomId + ", splitPoint1=" + this.splitPoint1 + ", splitPoint2=" + this.splitPoint2 + ", mergeRoomId1=" + this.mergeRoomId1 + ", mergeRoomId2=" + this.mergeRoomId2 + ')';
    }

    public EditRoomDataExtraParam(Integer num, List<Integer> list, List<Integer> list2, Integer num2, Integer num3) {
        this.splitRoomId = num;
        this.splitPoint1 = list;
        this.splitPoint2 = list2;
        this.mergeRoomId1 = num2;
        this.mergeRoomId2 = num3;
    }

    public /* synthetic */ EditRoomDataExtraParam(Integer num, List list, List list2, Integer num2, Integer num3, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : list2, (i11 & 8) != 0 ? null : num2, (i11 & 16) != 0 ? null : num3);
    }
}
