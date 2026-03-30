package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: TemperatureCorrectionBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006 "}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "", "useOtherTempSensor", "", "offset", "", "tempSensorID", "", "usingOtherTempSensor", "(ZILjava/lang/String;Z)V", "getOffset", "()I", "setOffset", "(I)V", "getTempSensorID", "()Ljava/lang/String;", "setTempSensorID", "(Ljava/lang/String;)V", "getUseOtherTempSensor", "()Z", "setUseOtherTempSensor", "(Z)V", "getUsingOtherTempSensor", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TemperatureCorrectionBean {

    @c("offset")
    private int offset;

    @c("temp_sensor_device_id")
    private String tempSensorID;

    @c("use_other_temp_sensor")
    private boolean useOtherTempSensor;

    @c("using_other_temp_sensor")
    private final boolean usingOtherTempSensor;

    public TemperatureCorrectionBean(boolean z11, int i11, String tempSensorID, boolean z12) {
        j.h(tempSensorID, "tempSensorID");
        this.useOtherTempSensor = z11;
        this.offset = i11;
        this.tempSensorID = tempSensorID;
        this.usingOtherTempSensor = z12;
    }

    public static /* synthetic */ TemperatureCorrectionBean copy$default(TemperatureCorrectionBean temperatureCorrectionBean, boolean z11, int i11, String str, boolean z12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z11 = temperatureCorrectionBean.useOtherTempSensor;
        }
        if ((i12 & 2) != 0) {
            i11 = temperatureCorrectionBean.offset;
        }
        if ((i12 & 4) != 0) {
            str = temperatureCorrectionBean.tempSensorID;
        }
        if ((i12 & 8) != 0) {
            z12 = temperatureCorrectionBean.usingOtherTempSensor;
        }
        return temperatureCorrectionBean.copy(z11, i11, str, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUseOtherTempSensor() {
        return this.useOtherTempSensor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTempSensorID() {
        return this.tempSensorID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUsingOtherTempSensor() {
        return this.usingOtherTempSensor;
    }

    public final TemperatureCorrectionBean copy(boolean useOtherTempSensor, int offset, String tempSensorID, boolean usingOtherTempSensor) {
        j.h(tempSensorID, "tempSensorID");
        return new TemperatureCorrectionBean(useOtherTempSensor, offset, tempSensorID, usingOtherTempSensor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemperatureCorrectionBean)) {
            return false;
        }
        TemperatureCorrectionBean temperatureCorrectionBean = (TemperatureCorrectionBean) other;
        return this.useOtherTempSensor == temperatureCorrectionBean.useOtherTempSensor && this.offset == temperatureCorrectionBean.offset && j.c(this.tempSensorID, temperatureCorrectionBean.tempSensorID) && this.usingOtherTempSensor == temperatureCorrectionBean.usingOtherTempSensor;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final String getTempSensorID() {
        return this.tempSensorID;
    }

    public final boolean getUseOtherTempSensor() {
        return this.useOtherTempSensor;
    }

    public final boolean getUsingOtherTempSensor() {
        return this.usingOtherTempSensor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z11 = this.useOtherTempSensor;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int iHashCode = ((((r02 * 31) + Integer.hashCode(this.offset)) * 31) + this.tempSensorID.hashCode()) * 31;
        boolean z12 = this.usingOtherTempSensor;
        return iHashCode + (z12 ? 1 : z12);
    }

    public final void setOffset(int i11) {
        this.offset = i11;
    }

    public final void setTempSensorID(String str) {
        j.h(str, "<set-?>");
        this.tempSensorID = str;
    }

    public final void setUseOtherTempSensor(boolean z11) {
        this.useOtherTempSensor = z11;
    }

    public String toString() {
        return "TemperatureCorrectionBean(useOtherTempSensor=" + this.useOtherTempSensor + ", offset=" + this.offset + ", tempSensorID=" + this.tempSensorID + ", usingOtherTempSensor=" + this.usingOtherTempSensor + ')';
    }

    public /* synthetic */ TemperatureCorrectionBean(boolean z11, int i11, String str, boolean z12, int i12, f fVar) {
        this(z11, i11, str, (i12 & 8) != 0 ? false : z12);
    }
}
