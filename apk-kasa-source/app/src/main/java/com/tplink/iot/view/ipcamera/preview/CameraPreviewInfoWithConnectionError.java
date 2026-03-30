package com.tplink.iot.view.ipcamera.preview;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.e0, reason: from toString */
/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/e0;", "", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "a", "", "b", "", "toString", "", "hashCode", "other", "equals", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "d", "()Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "f", "(Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;)V", "info", "Z", "c", "()Z", "e", "(Z)V", "connectionError", "<init>", "(Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CameraPreviewInfoWithConnectionError {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private CameraPreviewInfo info;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean connectionError;

    public CameraPreviewInfoWithConnectionError(CameraPreviewInfo info, boolean z11) {
        kotlin.jvm.internal.j.h(info, "info");
        this.info = info;
        this.connectionError = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CameraPreviewInfo getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getConnectionError() {
        return this.connectionError;
    }

    public final boolean c() {
        return this.connectionError;
    }

    public final CameraPreviewInfo d() {
        return this.info;
    }

    public final void e(boolean z11) {
        this.connectionError = z11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraPreviewInfoWithConnectionError)) {
            return false;
        }
        CameraPreviewInfoWithConnectionError cameraPreviewInfoWithConnectionError = (CameraPreviewInfoWithConnectionError) other;
        return kotlin.jvm.internal.j.c(this.info, cameraPreviewInfoWithConnectionError.info) && this.connectionError == cameraPreviewInfoWithConnectionError.connectionError;
    }

    public final void f(CameraPreviewInfo cameraPreviewInfo) {
        kotlin.jvm.internal.j.h(cameraPreviewInfo, "<set-?>");
        this.info = cameraPreviewInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.info.hashCode() * 31;
        boolean z11 = this.connectionError;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return "CameraPreviewInfoWithConnectionError(info=" + this.info + ", connectionError=" + this.connectionError + ')';
    }
}
