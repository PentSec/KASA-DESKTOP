package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanErrorInfo;", "", "posX", "", "posy", "errorList", "", "(IILjava/util/List;)V", "getErrorList", "()Ljava/util/List;", "getPosX", "()I", "getPosy", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CleanErrorInfo {
    private final List<Integer> errorList;
    private final int posX;
    private final int posy;

    public CleanErrorInfo(int i11, int i12, List<Integer> list) {
        this.posX = i11;
        this.posy = i12;
        this.errorList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CleanErrorInfo copy$default(CleanErrorInfo cleanErrorInfo, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = cleanErrorInfo.posX;
        }
        if ((i13 & 2) != 0) {
            i12 = cleanErrorInfo.posy;
        }
        if ((i13 & 4) != 0) {
            list = cleanErrorInfo.errorList;
        }
        return cleanErrorInfo.copy(i11, i12, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPosX() {
        return this.posX;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPosy() {
        return this.posy;
    }

    public final List<Integer> component3() {
        return this.errorList;
    }

    public final CleanErrorInfo copy(int posX, int posy, List<Integer> errorList) {
        return new CleanErrorInfo(posX, posy, errorList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanErrorInfo)) {
            return false;
        }
        CleanErrorInfo cleanErrorInfo = (CleanErrorInfo) other;
        return this.posX == cleanErrorInfo.posX && this.posy == cleanErrorInfo.posy && j.c(this.errorList, cleanErrorInfo.errorList);
    }

    public final List<Integer> getErrorList() {
        return this.errorList;
    }

    public final int getPosX() {
        return this.posX;
    }

    public final int getPosy() {
        return this.posy;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.posX) * 31) + Integer.hashCode(this.posy)) * 31;
        List<Integer> list = this.errorList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "CleanErrorInfo(posX=" + this.posX + ", posy=" + this.posy + ", errorList=" + this.errorList + ')';
    }
}
