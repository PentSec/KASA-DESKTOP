package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PreFlag;", "", "relayNormalFlag", "", "relayRefactorFlag", "(ZZ)V", "getRelayNormalFlag", "()Z", "setRelayNormalFlag", "(Z)V", "getRelayRefactorFlag", "setRelayRefactorFlag", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PreFlag {
    private boolean relayNormalFlag;
    private boolean relayRefactorFlag;

    /* JADX WARN: Illegal instructions before constructor call */
    public PreFlag() {
        boolean z11 = false;
        this(z11, z11, 3, null);
    }

    public static /* synthetic */ PreFlag copy$default(PreFlag preFlag, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = preFlag.relayNormalFlag;
        }
        if ((i11 & 2) != 0) {
            z12 = preFlag.relayRefactorFlag;
        }
        return preFlag.copy(z11, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRelayNormalFlag() {
        return this.relayNormalFlag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRelayRefactorFlag() {
        return this.relayRefactorFlag;
    }

    public final PreFlag copy(boolean relayNormalFlag, boolean relayRefactorFlag) {
        return new PreFlag(relayNormalFlag, relayRefactorFlag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreFlag)) {
            return false;
        }
        PreFlag preFlag = (PreFlag) other;
        return this.relayNormalFlag == preFlag.relayNormalFlag && this.relayRefactorFlag == preFlag.relayRefactorFlag;
    }

    public final boolean getRelayNormalFlag() {
        return this.relayNormalFlag;
    }

    public final boolean getRelayRefactorFlag() {
        return this.relayRefactorFlag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z11 = this.relayNormalFlag;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        boolean z12 = this.relayRefactorFlag;
        return i11 + (z12 ? 1 : z12);
    }

    public final void setRelayNormalFlag(boolean z11) {
        this.relayNormalFlag = z11;
    }

    public final void setRelayRefactorFlag(boolean z11) {
        this.relayRefactorFlag = z11;
    }

    public String toString() {
        return "PreFlag(relayNormalFlag=" + this.relayNormalFlag + ", relayRefactorFlag=" + this.relayRefactorFlag + ')';
    }

    public PreFlag(boolean z11, boolean z12) {
        this.relayNormalFlag = z11;
        this.relayRefactorFlag = z12;
    }

    public /* synthetic */ PreFlag(boolean z11, boolean z12, int i11, f fVar) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12);
    }
}
