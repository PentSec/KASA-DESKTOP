package com.tplink.libtpnetwork.IoTNetwork.bean.trv.result;

import kotlin.Metadata;

/* JADX INFO: compiled from: ProgressCalibrationInfoResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/ProgressCalibrationInfoResult;", "", "status", "", "(I)V", "getStatus", "()I", "setStatus", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ProgressCalibrationInfoResult {
    public static final int STATUS_CALIBRATION = 1;
    public static final int STATUS_DEVICE_ERROR = -1;
    public static final int STATUS_IDLE = 0;
    private int status;

    public ProgressCalibrationInfoResult(int i11) {
        this.status = i11;
    }

    public static /* synthetic */ ProgressCalibrationInfoResult copy$default(ProgressCalibrationInfoResult progressCalibrationInfoResult, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = progressCalibrationInfoResult.status;
        }
        return progressCalibrationInfoResult.copy(i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final ProgressCalibrationInfoResult copy(int status) {
        return new ProgressCalibrationInfoResult(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProgressCalibrationInfoResult) && this.status == ((ProgressCalibrationInfoResult) other).status;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.status);
    }

    public final void setStatus(int i11) {
        this.status = i11;
    }

    public String toString() {
        return "ProgressCalibrationInfoResult(status=" + this.status + ')';
    }
}
