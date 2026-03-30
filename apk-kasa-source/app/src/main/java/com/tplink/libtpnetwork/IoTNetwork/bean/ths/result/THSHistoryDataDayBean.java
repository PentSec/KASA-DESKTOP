package com.tplink.libtpnetwork.IoTNetwork.bean.ths.result;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: THSHistoryData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataDayBean;", "", "temperature", "", "tempException", "humidity", "", "hmdtException", "timeStamp", "", "(FFIIJ)V", "getHmdtException", "()I", "getHumidity", "getTempException", "()F", "setTempException", "(F)V", "getTemperature", "setTemperature", "getTimeStamp", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class THSHistoryDataDayBean {

    @c("hmdtException")
    private final int hmdtException;

    @c("humidity")
    private final int humidity;

    @c("tempException")
    private float tempException;

    @c("temperature")
    private float temperature;

    @c("timestamp")
    private final long timeStamp;

    public THSHistoryDataDayBean(float f11, float f12, int i11, int i12, long j11) {
        this.temperature = f11;
        this.tempException = f12;
        this.humidity = i11;
        this.hmdtException = i12;
        this.timeStamp = j11;
    }

    public static /* synthetic */ THSHistoryDataDayBean copy$default(THSHistoryDataDayBean tHSHistoryDataDayBean, float f11, float f12, int i11, int i12, long j11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            f11 = tHSHistoryDataDayBean.temperature;
        }
        if ((i13 & 2) != 0) {
            f12 = tHSHistoryDataDayBean.tempException;
        }
        float f13 = f12;
        if ((i13 & 4) != 0) {
            i11 = tHSHistoryDataDayBean.humidity;
        }
        int i14 = i11;
        if ((i13 & 8) != 0) {
            i12 = tHSHistoryDataDayBean.hmdtException;
        }
        int i15 = i12;
        if ((i13 & 16) != 0) {
            j11 = tHSHistoryDataDayBean.timeStamp;
        }
        return tHSHistoryDataDayBean.copy(f11, f13, i14, i15, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTempException() {
        return this.tempException;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHumidity() {
        return this.humidity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHmdtException() {
        return this.hmdtException;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final THSHistoryDataDayBean copy(float temperature, float tempException, int humidity, int hmdtException, long timeStamp) {
        return new THSHistoryDataDayBean(temperature, tempException, humidity, hmdtException, timeStamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof THSHistoryDataDayBean)) {
            return false;
        }
        THSHistoryDataDayBean tHSHistoryDataDayBean = (THSHistoryDataDayBean) other;
        return Float.compare(this.temperature, tHSHistoryDataDayBean.temperature) == 0 && Float.compare(this.tempException, tHSHistoryDataDayBean.tempException) == 0 && this.humidity == tHSHistoryDataDayBean.humidity && this.hmdtException == tHSHistoryDataDayBean.hmdtException && this.timeStamp == tHSHistoryDataDayBean.timeStamp;
    }

    public final int getHmdtException() {
        return this.hmdtException;
    }

    public final int getHumidity() {
        return this.humidity;
    }

    public final float getTempException() {
        return this.tempException;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.temperature) * 31) + Float.hashCode(this.tempException)) * 31) + Integer.hashCode(this.humidity)) * 31) + Integer.hashCode(this.hmdtException)) * 31) + Long.hashCode(this.timeStamp);
    }

    public final void setTempException(float f11) {
        this.tempException = f11;
    }

    public final void setTemperature(float f11) {
        this.temperature = f11;
    }

    public String toString() {
        return "THSHistoryDataDayBean(temperature=" + this.temperature + ", tempException=" + this.tempException + ", humidity=" + this.humidity + ", hmdtException=" + this.hmdtException + ", timeStamp=" + this.timeStamp + ')';
    }
}
