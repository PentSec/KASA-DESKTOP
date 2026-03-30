package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import z3.c;

/* JADX INFO: compiled from: TRVCacheTemp.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TRVCacheTemp;", "", "currentTemp", "", "targetTemp", "minControlTemp", "maxControlTemp", "(FFFF)V", "getCurrentTemp", "()F", "setCurrentTemp", "(F)V", "getMaxControlTemp", "setMaxControlTemp", "getMinControlTemp", "setMinControlTemp", "getTargetTemp", "setTargetTemp", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TRVCacheTemp {

    @c("current_temp")
    private float currentTemp;

    @c("max_control_temp")
    private float maxControlTemp;

    @c("min_control_temp")
    private float minControlTemp;

    @c("target_temp")
    private float targetTemp;

    public TRVCacheTemp() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public static /* synthetic */ TRVCacheTemp copy$default(TRVCacheTemp tRVCacheTemp, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = tRVCacheTemp.currentTemp;
        }
        if ((i11 & 2) != 0) {
            f12 = tRVCacheTemp.targetTemp;
        }
        if ((i11 & 4) != 0) {
            f13 = tRVCacheTemp.minControlTemp;
        }
        if ((i11 & 8) != 0) {
            f14 = tRVCacheTemp.maxControlTemp;
        }
        return tRVCacheTemp.copy(f11, f12, f13, f14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getCurrentTemp() {
        return this.currentTemp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTargetTemp() {
        return this.targetTemp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getMinControlTemp() {
        return this.minControlTemp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getMaxControlTemp() {
        return this.maxControlTemp;
    }

    public final TRVCacheTemp copy(float currentTemp, float targetTemp, float minControlTemp, float maxControlTemp) {
        return new TRVCacheTemp(currentTemp, targetTemp, minControlTemp, maxControlTemp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TRVCacheTemp)) {
            return false;
        }
        TRVCacheTemp tRVCacheTemp = (TRVCacheTemp) other;
        return Float.compare(this.currentTemp, tRVCacheTemp.currentTemp) == 0 && Float.compare(this.targetTemp, tRVCacheTemp.targetTemp) == 0 && Float.compare(this.minControlTemp, tRVCacheTemp.minControlTemp) == 0 && Float.compare(this.maxControlTemp, tRVCacheTemp.maxControlTemp) == 0;
    }

    public final float getCurrentTemp() {
        return this.currentTemp;
    }

    public final float getMaxControlTemp() {
        return this.maxControlTemp;
    }

    public final float getMinControlTemp() {
        return this.minControlTemp;
    }

    public final float getTargetTemp() {
        return this.targetTemp;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.currentTemp) * 31) + Float.hashCode(this.targetTemp)) * 31) + Float.hashCode(this.minControlTemp)) * 31) + Float.hashCode(this.maxControlTemp);
    }

    public final void setCurrentTemp(float f11) {
        this.currentTemp = f11;
    }

    public final void setMaxControlTemp(float f11) {
        this.maxControlTemp = f11;
    }

    public final void setMinControlTemp(float f11) {
        this.minControlTemp = f11;
    }

    public final void setTargetTemp(float f11) {
        this.targetTemp = f11;
    }

    public String toString() {
        return "TRVCacheTemp(currentTemp=" + this.currentTemp + ", targetTemp=" + this.targetTemp + ", minControlTemp=" + this.minControlTemp + ", maxControlTemp=" + this.maxControlTemp + ')';
    }

    public TRVCacheTemp(float f11, float f12, float f13, float f14) {
        this.currentTemp = f11;
        this.targetTemp = f12;
        this.minControlTemp = f13;
        this.maxControlTemp = f14;
    }

    public /* synthetic */ TRVCacheTemp(float f11, float f12, float f13, float f14, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0.0f : f11, (i11 & 2) != 0 ? 0.0f : f12, (i11 & 4) != 0 ? 5.0f : f13, (i11 & 8) != 0 ? 30.0f : f14);
    }
}
