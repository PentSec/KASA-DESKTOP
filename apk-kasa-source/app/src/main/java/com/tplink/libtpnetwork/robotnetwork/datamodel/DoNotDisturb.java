package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DoNotDisturb;", "", "doNotDisturb", "", "startMin", "", "endMin", "(ZII)V", "getDoNotDisturb", "()Z", "getEndMin", "()I", "getStartMin", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DoNotDisturb {

    @c("do_not_disturb")
    private final boolean doNotDisturb;

    @c("e_min")
    private final int endMin;

    @c("s_min")
    private final int startMin;

    public DoNotDisturb(boolean z11, int i11, int i12) {
        this.doNotDisturb = z11;
        this.startMin = i11;
        this.endMin = i12;
    }

    public static /* synthetic */ DoNotDisturb copy$default(DoNotDisturb doNotDisturb, boolean z11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z11 = doNotDisturb.doNotDisturb;
        }
        if ((i13 & 2) != 0) {
            i11 = doNotDisturb.startMin;
        }
        if ((i13 & 4) != 0) {
            i12 = doNotDisturb.endMin;
        }
        return doNotDisturb.copy(z11, i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDoNotDisturb() {
        return this.doNotDisturb;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartMin() {
        return this.startMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEndMin() {
        return this.endMin;
    }

    public final DoNotDisturb copy(boolean doNotDisturb, int startMin, int endMin) {
        return new DoNotDisturb(doNotDisturb, startMin, endMin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoNotDisturb)) {
            return false;
        }
        DoNotDisturb doNotDisturb = (DoNotDisturb) other;
        return this.doNotDisturb == doNotDisturb.doNotDisturb && this.startMin == doNotDisturb.startMin && this.endMin == doNotDisturb.endMin;
    }

    public final boolean getDoNotDisturb() {
        return this.doNotDisturb;
    }

    public final int getEndMin() {
        return this.endMin;
    }

    public final int getStartMin() {
        return this.startMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z11 = this.doNotDisturb;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (((r02 * 31) + Integer.hashCode(this.startMin)) * 31) + Integer.hashCode(this.endMin);
    }

    public String toString() {
        return "DoNotDisturb(doNotDisturb=" + this.doNotDisturb + ", startMin=" + this.startMin + ", endMin=" + this.endMin + ')';
    }

    public /* synthetic */ DoNotDisturb(boolean z11, int i11, int i12, int i13, f fVar) {
        this((i13 & 1) != 0 ? true : z11, i11, i12);
    }
}
