package com.tplink.iot.cloud.bean.thing.result;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016JF\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0007HÖ\u0001R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/Temp;", "", "insideTemp", "", "targetTemp", "deviceState", "", "", "timestamp", "", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/lang/Long;)V", "getDeviceState", "()Ljava/util/List;", "setDeviceState", "(Ljava/util/List;)V", "getInsideTemp", "()Ljava/lang/Number;", "setInsideTemp", "(Ljava/lang/Number;)V", "getTargetTemp", "setTargetTemp", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/lang/Long;)Lcom/tplink/iot/cloud/bean/thing/result/Temp;", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Temp {
    public static final String DEVICE_NOT_HEATING = "device_not_heating";
    public static final String DEVICE_NO_DATA = "device_no_data";
    public static final float INVALID_TEMPERATURE = -2000.0f;
    private List<String> deviceState;
    private Number insideTemp;
    private Number targetTemp;
    private Long timestamp;

    public Temp(Number number, Number number2, List<String> list, Long l11) {
        this.insideTemp = number;
        this.targetTemp = number2;
        this.deviceState = list;
        this.timestamp = l11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Temp copy$default(Temp temp, Number number, Number number2, List list, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            number = temp.insideTemp;
        }
        if ((i11 & 2) != 0) {
            number2 = temp.targetTemp;
        }
        if ((i11 & 4) != 0) {
            list = temp.deviceState;
        }
        if ((i11 & 8) != 0) {
            l11 = temp.timestamp;
        }
        return temp.copy(number, number2, list, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Number getInsideTemp() {
        return this.insideTemp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Number getTargetTemp() {
        return this.targetTemp;
    }

    public final List<String> component3() {
        return this.deviceState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final Temp copy(Number insideTemp, Number targetTemp, List<String> deviceState, Long timestamp) {
        return new Temp(insideTemp, targetTemp, deviceState, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Temp)) {
            return false;
        }
        Temp temp = (Temp) other;
        return j.c(this.insideTemp, temp.insideTemp) && j.c(this.targetTemp, temp.targetTemp) && j.c(this.deviceState, temp.deviceState) && j.c(this.timestamp, temp.timestamp);
    }

    public final List<String> getDeviceState() {
        return this.deviceState;
    }

    public final Number getInsideTemp() {
        return this.insideTemp;
    }

    public final Number getTargetTemp() {
        return this.targetTemp;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        Number number = this.insideTemp;
        int iHashCode = (number == null ? 0 : number.hashCode()) * 31;
        Number number2 = this.targetTemp;
        int iHashCode2 = (iHashCode + (number2 == null ? 0 : number2.hashCode())) * 31;
        List<String> list = this.deviceState;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l11 = this.timestamp;
        return iHashCode3 + (l11 != null ? l11.hashCode() : 0);
    }

    public final void setDeviceState(List<String> list) {
        this.deviceState = list;
    }

    public final void setInsideTemp(Number number) {
        this.insideTemp = number;
    }

    public final void setTargetTemp(Number number) {
        this.targetTemp = number;
    }

    public final void setTimestamp(Long l11) {
        this.timestamp = l11;
    }

    public String toString() {
        return "Temp(insideTemp=" + this.insideTemp + ", targetTemp=" + this.targetTemp + ", deviceState=" + this.deviceState + ", timestamp=" + this.timestamp + ')';
    }
}
