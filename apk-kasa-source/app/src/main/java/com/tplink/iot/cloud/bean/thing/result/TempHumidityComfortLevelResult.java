package com.tplink.iot.cloud.bean.thing.result;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: TempHumidityComfortLevelResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/TempHumidityComfortLevelResult;", "", "humidityComfort", "", "thermalComfort", "pmv", "", "(IIF)V", "getHumidityComfort", "()I", "getPmv", "()F", "getThermalComfort", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TempHumidityComfortLevelResult {

    @c("humidityComfort")
    private final int humidityComfort;

    @c("pmv")
    private final float pmv;

    @c("thermalComfort")
    private final int thermalComfort;

    public TempHumidityComfortLevelResult(int i11, int i12, float f11) {
        this.humidityComfort = i11;
        this.thermalComfort = i12;
        this.pmv = f11;
    }

    public static /* synthetic */ TempHumidityComfortLevelResult copy$default(TempHumidityComfortLevelResult tempHumidityComfortLevelResult, int i11, int i12, float f11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = tempHumidityComfortLevelResult.humidityComfort;
        }
        if ((i13 & 2) != 0) {
            i12 = tempHumidityComfortLevelResult.thermalComfort;
        }
        if ((i13 & 4) != 0) {
            f11 = tempHumidityComfortLevelResult.pmv;
        }
        return tempHumidityComfortLevelResult.copy(i11, i12, f11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHumidityComfort() {
        return this.humidityComfort;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getThermalComfort() {
        return this.thermalComfort;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getPmv() {
        return this.pmv;
    }

    public final TempHumidityComfortLevelResult copy(int humidityComfort, int thermalComfort, float pmv) {
        return new TempHumidityComfortLevelResult(humidityComfort, thermalComfort, pmv);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TempHumidityComfortLevelResult)) {
            return false;
        }
        TempHumidityComfortLevelResult tempHumidityComfortLevelResult = (TempHumidityComfortLevelResult) other;
        return this.humidityComfort == tempHumidityComfortLevelResult.humidityComfort && this.thermalComfort == tempHumidityComfortLevelResult.thermalComfort && Float.compare(this.pmv, tempHumidityComfortLevelResult.pmv) == 0;
    }

    public final int getHumidityComfort() {
        return this.humidityComfort;
    }

    public final float getPmv() {
        return this.pmv;
    }

    public final int getThermalComfort() {
        return this.thermalComfort;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.humidityComfort) * 31) + Integer.hashCode(this.thermalComfort)) * 31) + Float.hashCode(this.pmv);
    }

    public String toString() {
        return "TempHumidityComfortLevelResult(humidityComfort=" + this.humidityComfort + ", thermalComfort=" + this.thermalComfort + ", pmv=" + this.pmv + ')';
    }
}
