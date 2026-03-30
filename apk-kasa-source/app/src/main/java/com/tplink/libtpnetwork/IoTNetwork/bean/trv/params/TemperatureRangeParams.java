package com.tplink.libtpnetwork.IoTNetwork.bean.trv.params;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: TemperatureRangeParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/params/TemperatureRangeParams;", "", "minControlTemp", "", "maxControlTemp", "tempUnit", "", "(IILjava/lang/String;)V", "getMaxControlTemp", "()I", "setMaxControlTemp", "(I)V", "getMinControlTemp", "setMinControlTemp", "getTempUnit", "()Ljava/lang/String;", "setTempUnit", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TemperatureRangeParams {

    @c("max_control_temp")
    private int maxControlTemp;

    @c("min_control_temp")
    private int minControlTemp;

    @c("temp_unit")
    private String tempUnit;

    public TemperatureRangeParams(int i11, int i12, String tempUnit) {
        j.h(tempUnit, "tempUnit");
        this.minControlTemp = i11;
        this.maxControlTemp = i12;
        this.tempUnit = tempUnit;
    }

    public static /* synthetic */ TemperatureRangeParams copy$default(TemperatureRangeParams temperatureRangeParams, int i11, int i12, String str, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = temperatureRangeParams.minControlTemp;
        }
        if ((i13 & 2) != 0) {
            i12 = temperatureRangeParams.maxControlTemp;
        }
        if ((i13 & 4) != 0) {
            str = temperatureRangeParams.tempUnit;
        }
        return temperatureRangeParams.copy(i11, i12, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinControlTemp() {
        return this.minControlTemp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxControlTemp() {
        return this.maxControlTemp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTempUnit() {
        return this.tempUnit;
    }

    public final TemperatureRangeParams copy(int minControlTemp, int maxControlTemp, String tempUnit) {
        j.h(tempUnit, "tempUnit");
        return new TemperatureRangeParams(minControlTemp, maxControlTemp, tempUnit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemperatureRangeParams)) {
            return false;
        }
        TemperatureRangeParams temperatureRangeParams = (TemperatureRangeParams) other;
        return this.minControlTemp == temperatureRangeParams.minControlTemp && this.maxControlTemp == temperatureRangeParams.maxControlTemp && j.c(this.tempUnit, temperatureRangeParams.tempUnit);
    }

    public final int getMaxControlTemp() {
        return this.maxControlTemp;
    }

    public final int getMinControlTemp() {
        return this.minControlTemp;
    }

    public final String getTempUnit() {
        return this.tempUnit;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.minControlTemp) * 31) + Integer.hashCode(this.maxControlTemp)) * 31) + this.tempUnit.hashCode();
    }

    public final void setMaxControlTemp(int i11) {
        this.maxControlTemp = i11;
    }

    public final void setMinControlTemp(int i11) {
        this.minControlTemp = i11;
    }

    public final void setTempUnit(String str) {
        j.h(str, "<set-?>");
        this.tempUnit = str;
    }

    public String toString() {
        return "TemperatureRangeParams(minControlTemp=" + this.minControlTemp + ", maxControlTemp=" + this.maxControlTemp + ", tempUnit=" + this.tempUnit + ')';
    }
}
