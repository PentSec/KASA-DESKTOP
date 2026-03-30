package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ReportBeans.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\nHÖ\u0001R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TempHmdtItem;", "", "temperature", "", "tempTarget", "tempException", "humidity", "hmdtException", "deviceState", "", "", "timestamp", "", "(IIIIILjava/util/List;J)V", "getDeviceState", "()Ljava/util/List;", "getHmdtException", "()I", "getHumidity", "getTempException", "getTempTarget", "getTemperature", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TempHmdtItem {

    @c("deviceState")
    private final List<String> deviceState;

    @c("hmdtException")
    private final int hmdtException;

    @c("humidity")
    private final int humidity;

    @c("tempException")
    private final int tempException;

    @c("tempTarget")
    private final int tempTarget;

    @c("temperature")
    private final int temperature;

    @c("timestamp")
    private final long timestamp;

    public TempHmdtItem(int i11, int i12, int i13, int i14, int i15, List<String> deviceState, long j11) {
        j.h(deviceState, "deviceState");
        this.temperature = i11;
        this.tempTarget = i12;
        this.tempException = i13;
        this.humidity = i14;
        this.hmdtException = i15;
        this.deviceState = deviceState;
        this.timestamp = j11;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTempTarget() {
        return this.tempTarget;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTempException() {
        return this.tempException;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHumidity() {
        return this.humidity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHmdtException() {
        return this.hmdtException;
    }

    public final List<String> component6() {
        return this.deviceState;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final TempHmdtItem copy(int temperature, int tempTarget, int tempException, int humidity, int hmdtException, List<String> deviceState, long timestamp) {
        j.h(deviceState, "deviceState");
        return new TempHmdtItem(temperature, tempTarget, tempException, humidity, hmdtException, deviceState, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TempHmdtItem)) {
            return false;
        }
        TempHmdtItem tempHmdtItem = (TempHmdtItem) other;
        return this.temperature == tempHmdtItem.temperature && this.tempTarget == tempHmdtItem.tempTarget && this.tempException == tempHmdtItem.tempException && this.humidity == tempHmdtItem.humidity && this.hmdtException == tempHmdtItem.hmdtException && j.c(this.deviceState, tempHmdtItem.deviceState) && this.timestamp == tempHmdtItem.timestamp;
    }

    public final List<String> getDeviceState() {
        return this.deviceState;
    }

    public final int getHmdtException() {
        return this.hmdtException;
    }

    public final int getHumidity() {
        return this.humidity;
    }

    public final int getTempException() {
        return this.tempException;
    }

    public final int getTempTarget() {
        return this.tempTarget;
    }

    public final int getTemperature() {
        return this.temperature;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.temperature) * 31) + Integer.hashCode(this.tempTarget)) * 31) + Integer.hashCode(this.tempException)) * 31) + Integer.hashCode(this.humidity)) * 31) + Integer.hashCode(this.hmdtException)) * 31) + this.deviceState.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "TempHmdtItem(temperature=" + this.temperature + ", tempTarget=" + this.tempTarget + ", tempException=" + this.tempException + ", humidity=" + this.humidity + ", hmdtException=" + this.hmdtException + ", deviceState=" + this.deviceState + ", timestamp=" + this.timestamp + ')';
    }
}
