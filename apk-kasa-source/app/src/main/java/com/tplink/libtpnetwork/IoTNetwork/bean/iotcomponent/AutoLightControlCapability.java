package com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent;

import kotlin.Metadata;

/* JADX INFO: compiled from: AutoLightControlModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "", "max", "", "min", "(II)V", "getMax", "()I", "getMin", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AutoLightControlCapability {
    private final int max;
    private final int min;

    public AutoLightControlCapability(int i11, int i12) {
        this.max = i11;
        this.min = i12;
    }

    public static /* synthetic */ AutoLightControlCapability copy$default(AutoLightControlCapability autoLightControlCapability, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = autoLightControlCapability.max;
        }
        if ((i13 & 2) != 0) {
            i12 = autoLightControlCapability.min;
        }
        return autoLightControlCapability.copy(i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    public final AutoLightControlCapability copy(int max, int min) {
        return new AutoLightControlCapability(max, min);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoLightControlCapability)) {
            return false;
        }
        AutoLightControlCapability autoLightControlCapability = (AutoLightControlCapability) other;
        return this.max == autoLightControlCapability.max && this.min == autoLightControlCapability.min;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public int hashCode() {
        return (Integer.hashCode(this.max) * 31) + Integer.hashCode(this.min);
    }

    public String toString() {
        return "AutoLightControlCapability(max=" + this.max + ", min=" + this.min + ')';
    }
}
