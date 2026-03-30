package com.tplink.libtpnetwork.IoTNetwork.bean.trv.params;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: TemperatureOffsetParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/params/TemperatureOffsetParams;", "", "offset", "", "tempUnit", "", "(ILjava/lang/String;)V", "getOffset", "()I", "setOffset", "(I)V", "getTempUnit", "()Ljava/lang/String;", "setTempUnit", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TemperatureOffsetParams {
    private int offset;

    @c("temp_unit")
    private String tempUnit;

    public TemperatureOffsetParams(int i11, String tempUnit) {
        j.h(tempUnit, "tempUnit");
        this.offset = i11;
        this.tempUnit = tempUnit;
    }

    public static /* synthetic */ TemperatureOffsetParams copy$default(TemperatureOffsetParams temperatureOffsetParams, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = temperatureOffsetParams.offset;
        }
        if ((i12 & 2) != 0) {
            str = temperatureOffsetParams.tempUnit;
        }
        return temperatureOffsetParams.copy(i11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTempUnit() {
        return this.tempUnit;
    }

    public final TemperatureOffsetParams copy(int offset, String tempUnit) {
        j.h(tempUnit, "tempUnit");
        return new TemperatureOffsetParams(offset, tempUnit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemperatureOffsetParams)) {
            return false;
        }
        TemperatureOffsetParams temperatureOffsetParams = (TemperatureOffsetParams) other;
        return this.offset == temperatureOffsetParams.offset && j.c(this.tempUnit, temperatureOffsetParams.tempUnit);
    }

    public final int getOffset() {
        return this.offset;
    }

    public final String getTempUnit() {
        return this.tempUnit;
    }

    public int hashCode() {
        return (Integer.hashCode(this.offset) * 31) + this.tempUnit.hashCode();
    }

    public final void setOffset(int i11) {
        this.offset = i11;
    }

    public final void setTempUnit(String str) {
        j.h(str, "<set-?>");
        this.tempUnit = str;
    }

    public String toString() {
        return "TemperatureOffsetParams(offset=" + this.offset + ", tempUnit=" + this.tempUnit + ')';
    }
}
