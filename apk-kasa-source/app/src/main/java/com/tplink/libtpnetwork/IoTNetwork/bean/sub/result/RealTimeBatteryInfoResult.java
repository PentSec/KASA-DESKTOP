package com.tplink.libtpnetwork.IoTNetwork.bean.sub.result;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: RealTimeBatteryInfoResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/RealTimeBatteryInfoResult;", "", "()V", "allowUpgrade", "", "(Z)V", "getAllowUpgrade", "()Z", "setAllowUpgrade", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RealTimeBatteryInfoResult {

    @c("allow_upgrade")
    private boolean allowUpgrade;

    public RealTimeBatteryInfoResult(boolean z11) {
        this.allowUpgrade = z11;
    }

    public static /* synthetic */ RealTimeBatteryInfoResult copy$default(RealTimeBatteryInfoResult realTimeBatteryInfoResult, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = realTimeBatteryInfoResult.allowUpgrade;
        }
        return realTimeBatteryInfoResult.copy(z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAllowUpgrade() {
        return this.allowUpgrade;
    }

    public final RealTimeBatteryInfoResult copy(boolean allowUpgrade) {
        return new RealTimeBatteryInfoResult(allowUpgrade);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RealTimeBatteryInfoResult) && this.allowUpgrade == ((RealTimeBatteryInfoResult) other).allowUpgrade;
    }

    public final boolean getAllowUpgrade() {
        return this.allowUpgrade;
    }

    public int hashCode() {
        boolean z11 = this.allowUpgrade;
        if (z11) {
            return 1;
        }
        return z11 ? 1 : 0;
    }

    public final void setAllowUpgrade(boolean z11) {
        this.allowUpgrade = z11;
    }

    public String toString() {
        return "RealTimeBatteryInfoResult(allowUpgrade=" + this.allowUpgrade + ')';
    }

    public RealTimeBatteryInfoResult() {
        this(false);
    }
}
