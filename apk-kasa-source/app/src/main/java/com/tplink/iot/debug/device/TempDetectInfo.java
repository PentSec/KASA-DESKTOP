package com.tplink.iot.debug.device;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/debug/device/TempDetectInfo;", "", "slotId", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "(ILjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getSlotId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TempDetectInfo {
    private final String name;

    @z3.c("slot_id")
    private final int slotId;

    public TempDetectInfo(int i11, String name) {
        kotlin.jvm.internal.j.h(name, "name");
        this.slotId = i11;
        this.name = name;
    }

    public static /* synthetic */ TempDetectInfo copy$default(TempDetectInfo tempDetectInfo, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = tempDetectInfo.slotId;
        }
        if ((i12 & 2) != 0) {
            str = tempDetectInfo.name;
        }
        return tempDetectInfo.copy(i11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSlotId() {
        return this.slotId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final TempDetectInfo copy(int slotId, String name) {
        kotlin.jvm.internal.j.h(name, "name");
        return new TempDetectInfo(slotId, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TempDetectInfo)) {
            return false;
        }
        TempDetectInfo tempDetectInfo = (TempDetectInfo) other;
        return this.slotId == tempDetectInfo.slotId && kotlin.jvm.internal.j.c(this.name, tempDetectInfo.name);
    }

    public final String getName() {
        return this.name;
    }

    public final int getSlotId() {
        return this.slotId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.slotId) * 31) + this.name.hashCode();
    }

    public String toString() {
        return "TempDetectInfo(slotId=" + this.slotId + ", name=" + this.name + ')';
    }
}
