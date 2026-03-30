package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DetectEventState;", "", "isVideoReady", "", "isEventFinish", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DetectEventState {

    @z3.c("is_event_finish")
    private final boolean isEventFinish;

    @z3.c("is_video_ready")
    private final boolean isVideoReady;

    public DetectEventState(boolean z11, boolean z12) {
        this.isVideoReady = z11;
        this.isEventFinish = z12;
    }

    public static /* synthetic */ DetectEventState copy$default(DetectEventState detectEventState, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = detectEventState.isVideoReady;
        }
        if ((i11 & 2) != 0) {
            z12 = detectEventState.isEventFinish;
        }
        return detectEventState.copy(z11, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsVideoReady() {
        return this.isVideoReady;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEventFinish() {
        return this.isEventFinish;
    }

    public final DetectEventState copy(boolean isVideoReady, boolean isEventFinish) {
        return new DetectEventState(isVideoReady, isEventFinish);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectEventState)) {
            return false;
        }
        DetectEventState detectEventState = (DetectEventState) other;
        return this.isVideoReady == detectEventState.isVideoReady && this.isEventFinish == detectEventState.isEventFinish;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z11 = this.isVideoReady;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        boolean z12 = this.isEventFinish;
        return i11 + (z12 ? 1 : z12);
    }

    public final boolean isEventFinish() {
        return this.isEventFinish;
    }

    public final boolean isVideoReady() {
        return this.isVideoReady;
    }

    public String toString() {
        return "DetectEventState(isVideoReady=" + this.isVideoReady + ", isEventFinish=" + this.isEventFinish + ')';
    }
}
