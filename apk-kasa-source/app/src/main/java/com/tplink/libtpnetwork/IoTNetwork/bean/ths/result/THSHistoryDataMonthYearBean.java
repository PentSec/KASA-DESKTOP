package com.tplink.libtpnetwork.IoTNetwork.bean.ths.result;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: THSHistoryData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0002\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003Jc\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataMonthYearBean;", "", "tempMax", "", "tempMin", "hmdtMax", "", "hmdtMin", "timeStamp", "", "tempMaxException", "tempMinException", "hmdtMaxException", "hmdtMinException", "(FFIIJFFII)V", "getHmdtMax", "()I", "getHmdtMaxException", "getHmdtMin", "getHmdtMinException", "getTempMax", "()F", "setTempMax", "(F)V", "getTempMaxException", "setTempMaxException", "getTempMin", "setTempMin", "getTempMinException", "setTempMinException", "getTimeStamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class THSHistoryDataMonthYearBean {

    @c("hmdtMax")
    private final int hmdtMax;

    @c("hmdtMaxException")
    private final int hmdtMaxException;

    @c("hmdtMin")
    private final int hmdtMin;

    @c("hmdtMinException")
    private final int hmdtMinException;

    @c("tempMax")
    private float tempMax;

    @c("tempMaxException")
    private float tempMaxException;

    @c("tempMin")
    private float tempMin;

    @c("tempMinException")
    private float tempMinException;

    @c("timestamp")
    private final long timeStamp;

    public THSHistoryDataMonthYearBean(float f11, float f12, int i11, int i12, long j11, float f13, float f14, int i13, int i14) {
        this.tempMax = f11;
        this.tempMin = f12;
        this.hmdtMax = i11;
        this.hmdtMin = i12;
        this.timeStamp = j11;
        this.tempMaxException = f13;
        this.tempMinException = f14;
        this.hmdtMaxException = i13;
        this.hmdtMinException = i14;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTempMax() {
        return this.tempMax;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTempMin() {
        return this.tempMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHmdtMax() {
        return this.hmdtMax;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHmdtMin() {
        return this.hmdtMin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getTempMaxException() {
        return this.tempMaxException;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getTempMinException() {
        return this.tempMinException;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getHmdtMaxException() {
        return this.hmdtMaxException;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getHmdtMinException() {
        return this.hmdtMinException;
    }

    public final THSHistoryDataMonthYearBean copy(float tempMax, float tempMin, int hmdtMax, int hmdtMin, long timeStamp, float tempMaxException, float tempMinException, int hmdtMaxException, int hmdtMinException) {
        return new THSHistoryDataMonthYearBean(tempMax, tempMin, hmdtMax, hmdtMin, timeStamp, tempMaxException, tempMinException, hmdtMaxException, hmdtMinException);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof THSHistoryDataMonthYearBean)) {
            return false;
        }
        THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean = (THSHistoryDataMonthYearBean) other;
        return Float.compare(this.tempMax, tHSHistoryDataMonthYearBean.tempMax) == 0 && Float.compare(this.tempMin, tHSHistoryDataMonthYearBean.tempMin) == 0 && this.hmdtMax == tHSHistoryDataMonthYearBean.hmdtMax && this.hmdtMin == tHSHistoryDataMonthYearBean.hmdtMin && this.timeStamp == tHSHistoryDataMonthYearBean.timeStamp && Float.compare(this.tempMaxException, tHSHistoryDataMonthYearBean.tempMaxException) == 0 && Float.compare(this.tempMinException, tHSHistoryDataMonthYearBean.tempMinException) == 0 && this.hmdtMaxException == tHSHistoryDataMonthYearBean.hmdtMaxException && this.hmdtMinException == tHSHistoryDataMonthYearBean.hmdtMinException;
    }

    public final int getHmdtMax() {
        return this.hmdtMax;
    }

    public final int getHmdtMaxException() {
        return this.hmdtMaxException;
    }

    public final int getHmdtMin() {
        return this.hmdtMin;
    }

    public final int getHmdtMinException() {
        return this.hmdtMinException;
    }

    public final float getTempMax() {
        return this.tempMax;
    }

    public final float getTempMaxException() {
        return this.tempMaxException;
    }

    public final float getTempMin() {
        return this.tempMin;
    }

    public final float getTempMinException() {
        return this.tempMinException;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        return (((((((((((((((Float.hashCode(this.tempMax) * 31) + Float.hashCode(this.tempMin)) * 31) + Integer.hashCode(this.hmdtMax)) * 31) + Integer.hashCode(this.hmdtMin)) * 31) + Long.hashCode(this.timeStamp)) * 31) + Float.hashCode(this.tempMaxException)) * 31) + Float.hashCode(this.tempMinException)) * 31) + Integer.hashCode(this.hmdtMaxException)) * 31) + Integer.hashCode(this.hmdtMinException);
    }

    public final void setTempMax(float f11) {
        this.tempMax = f11;
    }

    public final void setTempMaxException(float f11) {
        this.tempMaxException = f11;
    }

    public final void setTempMin(float f11) {
        this.tempMin = f11;
    }

    public final void setTempMinException(float f11) {
        this.tempMinException = f11;
    }

    public String toString() {
        return "THSHistoryDataMonthYearBean(tempMax=" + this.tempMax + ", tempMin=" + this.tempMin + ", hmdtMax=" + this.hmdtMax + ", hmdtMin=" + this.hmdtMin + ", timeStamp=" + this.timeStamp + ", tempMaxException=" + this.tempMaxException + ", tempMinException=" + this.tempMinException + ", hmdtMaxException=" + this.hmdtMaxException + ", hmdtMinException=" + this.hmdtMinException + ')';
    }
}
