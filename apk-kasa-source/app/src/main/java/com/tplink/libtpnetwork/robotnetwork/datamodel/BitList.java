package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/BitList;", "", "barrier", "", "none", "clean", "(III)V", "getBarrier", "()I", "getClean", "getNone", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BitList {
    private final int barrier;
    private final int clean;
    private final int none;

    public BitList(int i11, int i12, int i13) {
        this.barrier = i11;
        this.none = i12;
        this.clean = i13;
    }

    public static /* synthetic */ BitList copy$default(BitList bitList, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = bitList.barrier;
        }
        if ((i14 & 2) != 0) {
            i12 = bitList.none;
        }
        if ((i14 & 4) != 0) {
            i13 = bitList.clean;
        }
        return bitList.copy(i11, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBarrier() {
        return this.barrier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNone() {
        return this.none;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getClean() {
        return this.clean;
    }

    public final BitList copy(int barrier, int none, int clean) {
        return new BitList(barrier, none, clean);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitList)) {
            return false;
        }
        BitList bitList = (BitList) other;
        return this.barrier == bitList.barrier && this.none == bitList.none && this.clean == bitList.clean;
    }

    public final int getBarrier() {
        return this.barrier;
    }

    public final int getClean() {
        return this.clean;
    }

    public final int getNone() {
        return this.none;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.barrier) * 31) + Integer.hashCode(this.none)) * 31) + Integer.hashCode(this.clean);
    }

    public String toString() {
        return "BitList(barrier=" + this.barrier + ", none=" + this.none + ", clean=" + this.clean + ')';
    }
}
