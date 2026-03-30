package com.tplink.hellotp.features.device.detail.camera.cvr;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.cvr.g0, reason: from toString */
/* JADX INFO: compiled from: CameraCVRActivityState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\t\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/g0;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Z", "b", "()Z", "hasCVRStarted", "", "J", "()J", "currentTime", "<init>", "(ZJ)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CameraCVRActivityState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasCVRStarted;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long currentTime;

    public CameraCVRActivityState(boolean z11, long j11) {
        this.hasCVRStarted = z11;
        this.currentTime = j11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCurrentTime() {
        return this.currentTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getHasCVRStarted() {
        return this.hasCVRStarted;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraCVRActivityState)) {
            return false;
        }
        CameraCVRActivityState cameraCVRActivityState = (CameraCVRActivityState) other;
        return this.hasCVRStarted == cameraCVRActivityState.hasCVRStarted && this.currentTime == cameraCVRActivityState.currentTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.hasCVRStarted;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (r02 * 31) + Long.hashCode(this.currentTime);
    }

    public String toString() {
        return "CameraCVRActivityState(hasCVRStarted=" + this.hasCVRStarted + ", currentTime=" + this.currentTime + ')';
    }
}
