package com.tplink.libtpnetwork.IoTNetwork.bean.sub.result;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: BatteryDetectInfoResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0005\"\u0004\b\u0006\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/BatteryDetectInfoResult;", "", "isLow", "", "(Z)V", "()Z", "setLow", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryDetectInfoResult {

    @c("is_low")
    private boolean isLow;

    public BatteryDetectInfoResult(boolean z11) {
        this.isLow = z11;
    }

    public static /* synthetic */ BatteryDetectInfoResult copy$default(BatteryDetectInfoResult batteryDetectInfoResult, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = batteryDetectInfoResult.isLow;
        }
        return batteryDetectInfoResult.copy(z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLow() {
        return this.isLow;
    }

    public final BatteryDetectInfoResult copy(boolean isLow) {
        return new BatteryDetectInfoResult(isLow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BatteryDetectInfoResult) && this.isLow == ((BatteryDetectInfoResult) other).isLow;
    }

    public int hashCode() {
        boolean z11 = this.isLow;
        if (z11) {
            return 1;
        }
        return z11 ? 1 : 0;
    }

    public final boolean isLow() {
        return this.isLow;
    }

    public final void setLow(boolean z11) {
        this.isLow = z11;
    }

    public String toString() {
        return "BatteryDetectInfoResult(isLow=" + this.isLow + ')';
    }
}
