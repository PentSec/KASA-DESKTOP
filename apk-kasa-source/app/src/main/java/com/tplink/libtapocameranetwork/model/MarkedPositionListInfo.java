package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JL\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\"\u001a\u00020\u0004H\u0016J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MarkedPositionListInfo;", "", "idList", "", "", "nameList", "", "readOnlyList", "", "positionPanList", "", "positionTiltList", "([Ljava/lang/Integer;[Ljava/lang/String;[I[D[D)V", "getIdList", "()[Ljava/lang/Integer;", "[Ljava/lang/Integer;", "getNameList", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getPositionPanList", "()[D", "getPositionTiltList", "getReadOnlyList", "()[I", "component1", "component2", "component3", "component4", "component5", "copy", "([Ljava/lang/Integer;[Ljava/lang/String;[I[D[D)Lcom/tplink/libtapocameranetwork/model/MarkedPositionListInfo;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MarkedPositionListInfo {

    @z3.c("id")
    private final Integer[] idList;

    @z3.c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private final String[] nameList;

    @z3.c("position_pan")
    private final double[] positionPanList;

    @z3.c("position_tilt")
    private final double[] positionTiltList;

    @z3.c("read_only")
    private final int[] readOnlyList;

    public MarkedPositionListInfo(Integer[] idList, String[] nameList, int[] readOnlyList, double[] positionPanList, double[] positionTiltList) {
        j.h(idList, "idList");
        j.h(nameList, "nameList");
        j.h(readOnlyList, "readOnlyList");
        j.h(positionPanList, "positionPanList");
        j.h(positionTiltList, "positionTiltList");
        this.idList = idList;
        this.nameList = nameList;
        this.readOnlyList = readOnlyList;
        this.positionPanList = positionPanList;
        this.positionTiltList = positionTiltList;
    }

    public static /* synthetic */ MarkedPositionListInfo copy$default(MarkedPositionListInfo markedPositionListInfo, Integer[] numArr, String[] strArr, int[] iArr, double[] dArr, double[] dArr2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            numArr = markedPositionListInfo.idList;
        }
        if ((i11 & 2) != 0) {
            strArr = markedPositionListInfo.nameList;
        }
        String[] strArr2 = strArr;
        if ((i11 & 4) != 0) {
            iArr = markedPositionListInfo.readOnlyList;
        }
        int[] iArr2 = iArr;
        if ((i11 & 8) != 0) {
            dArr = markedPositionListInfo.positionPanList;
        }
        double[] dArr3 = dArr;
        if ((i11 & 16) != 0) {
            dArr2 = markedPositionListInfo.positionTiltList;
        }
        return markedPositionListInfo.copy(numArr, strArr2, iArr2, dArr3, dArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer[] getIdList() {
        return this.idList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getNameList() {
        return this.nameList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int[] getReadOnlyList() {
        return this.readOnlyList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double[] getPositionPanList() {
        return this.positionPanList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double[] getPositionTiltList() {
        return this.positionTiltList;
    }

    public final MarkedPositionListInfo copy(Integer[] idList, String[] nameList, int[] readOnlyList, double[] positionPanList, double[] positionTiltList) {
        j.h(idList, "idList");
        j.h(nameList, "nameList");
        j.h(readOnlyList, "readOnlyList");
        j.h(positionPanList, "positionPanList");
        j.h(positionTiltList, "positionTiltList");
        return new MarkedPositionListInfo(idList, nameList, readOnlyList, positionPanList, positionTiltList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(MarkedPositionListInfo.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.libtapocameranetwork.model.MarkedPositionListInfo");
        MarkedPositionListInfo markedPositionListInfo = (MarkedPositionListInfo) other;
        return Arrays.equals(this.idList, markedPositionListInfo.idList) && Arrays.equals(this.nameList, markedPositionListInfo.nameList) && Arrays.equals(this.readOnlyList, markedPositionListInfo.readOnlyList) && Arrays.equals(this.positionPanList, markedPositionListInfo.positionPanList) && Arrays.equals(this.positionTiltList, markedPositionListInfo.positionTiltList);
    }

    public final Integer[] getIdList() {
        return this.idList;
    }

    public final String[] getNameList() {
        return this.nameList;
    }

    public final double[] getPositionPanList() {
        return this.positionPanList;
    }

    public final double[] getPositionTiltList() {
        return this.positionTiltList;
    }

    public final int[] getReadOnlyList() {
        return this.readOnlyList;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(this.idList) * 31) + Arrays.hashCode(this.nameList)) * 31) + Arrays.hashCode(this.readOnlyList)) * 31) + Arrays.hashCode(this.positionPanList)) * 31) + Arrays.hashCode(this.positionTiltList);
    }

    public String toString() {
        return "MarkedPositionListInfo(idList=" + Arrays.toString(this.idList) + ", nameList=" + Arrays.toString(this.nameList) + ", readOnlyList=" + Arrays.toString(this.readOnlyList) + ", positionPanList=" + Arrays.toString(this.positionPanList) + ", positionTiltList=" + Arrays.toString(this.positionTiltList) + ')';
    }
}
