package com.tplink.libtpnetwork.IoTNetwork.bean.sub.params;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: TempHumidityParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;", "", "tempUnit", "", "minTemp", "", "maxTemp", StreamControlType.NOTIFICATION, "", "(Ljava/lang/String;FFZ)V", "getMaxTemp", "()F", "setMaxTemp", "(F)V", "getMinTemp", "setMinTemp", "getNotification", "()Z", "setNotification", "(Z)V", "getTempUnit", "()Ljava/lang/String;", "setTempUnit", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ComfortTempConfigParams {

    @c("max_temp")
    private float maxTemp;

    @c("min_temp")
    private float minTemp;

    @c(StreamControlType.NOTIFICATION)
    private boolean notification;

    @c("temp_unit")
    private String tempUnit;

    public ComfortTempConfigParams(String tempUnit, float f11, float f12, boolean z11) {
        j.h(tempUnit, "tempUnit");
        this.tempUnit = tempUnit;
        this.minTemp = f11;
        this.maxTemp = f12;
        this.notification = z11;
    }

    public static /* synthetic */ ComfortTempConfigParams copy$default(ComfortTempConfigParams comfortTempConfigParams, String str, float f11, float f12, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = comfortTempConfigParams.tempUnit;
        }
        if ((i11 & 2) != 0) {
            f11 = comfortTempConfigParams.minTemp;
        }
        if ((i11 & 4) != 0) {
            f12 = comfortTempConfigParams.maxTemp;
        }
        if ((i11 & 8) != 0) {
            z11 = comfortTempConfigParams.notification;
        }
        return comfortTempConfigParams.copy(str, f11, f12, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTempUnit() {
        return this.tempUnit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getMinTemp() {
        return this.minTemp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getMaxTemp() {
        return this.maxTemp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNotification() {
        return this.notification;
    }

    public final ComfortTempConfigParams copy(String tempUnit, float minTemp, float maxTemp, boolean notification) {
        j.h(tempUnit, "tempUnit");
        return new ComfortTempConfigParams(tempUnit, minTemp, maxTemp, notification);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComfortTempConfigParams)) {
            return false;
        }
        ComfortTempConfigParams comfortTempConfigParams = (ComfortTempConfigParams) other;
        return j.c(this.tempUnit, comfortTempConfigParams.tempUnit) && Float.compare(this.minTemp, comfortTempConfigParams.minTemp) == 0 && Float.compare(this.maxTemp, comfortTempConfigParams.maxTemp) == 0 && this.notification == comfortTempConfigParams.notification;
    }

    public final float getMaxTemp() {
        return this.maxTemp;
    }

    public final float getMinTemp() {
        return this.minTemp;
    }

    public final boolean getNotification() {
        return this.notification;
    }

    public final String getTempUnit() {
        return this.tempUnit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.tempUnit.hashCode() * 31) + Float.hashCode(this.minTemp)) * 31) + Float.hashCode(this.maxTemp)) * 31;
        boolean z11 = this.notification;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final void setMaxTemp(float f11) {
        this.maxTemp = f11;
    }

    public final void setMinTemp(float f11) {
        this.minTemp = f11;
    }

    public final void setNotification(boolean z11) {
        this.notification = z11;
    }

    public final void setTempUnit(String str) {
        j.h(str, "<set-?>");
        this.tempUnit = str;
    }

    public String toString() {
        return "ComfortTempConfigParams(tempUnit=" + this.tempUnit + ", minTemp=" + this.minTemp + ", maxTemp=" + this.maxTemp + ", notification=" + this.notification + ')';
    }
}
