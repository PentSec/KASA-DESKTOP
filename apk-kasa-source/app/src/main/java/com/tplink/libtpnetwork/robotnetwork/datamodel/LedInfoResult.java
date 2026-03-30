package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/LedInfoResult;", "", "buttonLed", "", "statusLed", "(ZZ)V", AbstractCamera.getButtonLed, "()Z", "getStatusLed", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LedInfoResult {

    @c("button_led")
    private final boolean buttonLed;

    @c("status_led")
    private final boolean statusLed;

    public LedInfoResult(boolean z11, boolean z12) {
        this.buttonLed = z11;
        this.statusLed = z12;
    }

    public static /* synthetic */ LedInfoResult copy$default(LedInfoResult ledInfoResult, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = ledInfoResult.buttonLed;
        }
        if ((i11 & 2) != 0) {
            z12 = ledInfoResult.statusLed;
        }
        return ledInfoResult.copy(z11, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getButtonLed() {
        return this.buttonLed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getStatusLed() {
        return this.statusLed;
    }

    public final LedInfoResult copy(boolean buttonLed, boolean statusLed) {
        return new LedInfoResult(buttonLed, statusLed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LedInfoResult)) {
            return false;
        }
        LedInfoResult ledInfoResult = (LedInfoResult) other;
        return this.buttonLed == ledInfoResult.buttonLed && this.statusLed == ledInfoResult.statusLed;
    }

    public final boolean getButtonLed() {
        return this.buttonLed;
    }

    public final boolean getStatusLed() {
        return this.statusLed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z11 = this.buttonLed;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        boolean z12 = this.statusLed;
        return i11 + (z12 ? 1 : z12);
    }

    public String toString() {
        return "LedInfoResult(buttonLed=" + this.buttonLed + ", statusLed=" + this.statusLed + ')';
    }
}
