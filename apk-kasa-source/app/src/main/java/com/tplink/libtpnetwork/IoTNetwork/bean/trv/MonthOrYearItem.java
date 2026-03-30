package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: ReportBeans.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jm\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006,"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/MonthOrYearItem;", "", "tempMax", "", "tempMin", "hmdtMax", "hmdtMin", "heatingSum", "timestamp", "", "tempMaxException", "tempMinException", "hmdtMaxException", "hmdtMinException", "(IIIIIJIIII)V", "getHeatingSum", "()I", "getHmdtMax", "getHmdtMaxException", "getHmdtMin", "getHmdtMinException", "getTempMax", "getTempMaxException", "getTempMin", "getTempMinException", "getTimestamp", "()J", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MonthOrYearItem {

    @c("heatingSum")
    private final int heatingSum;

    @c("hmdtMax")
    private final int hmdtMax;

    @c("hmdtMaxException")
    private final int hmdtMaxException;

    @c("hmdtMin")
    private final int hmdtMin;

    @c("hmdtMinException")
    private final int hmdtMinException;

    @c("tempMax")
    private final int tempMax;

    @c("tempMaxException")
    private final int tempMaxException;

    @c("tempMin")
    private final int tempMin;

    @c("tempMinException")
    private final int tempMinException;

    @c("timestamp")
    private final long timestamp;

    public MonthOrYearItem(int i11, int i12, int i13, int i14, int i15, long j11, int i16, int i17, int i18, int i19) {
        this.tempMax = i11;
        this.tempMin = i12;
        this.hmdtMax = i13;
        this.hmdtMin = i14;
        this.heatingSum = i15;
        this.timestamp = j11;
        this.tempMaxException = i16;
        this.tempMinException = i17;
        this.hmdtMaxException = i18;
        this.hmdtMinException = i19;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTempMax() {
        return this.tempMax;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getHmdtMinException() {
        return this.hmdtMinException;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTempMin() {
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
    public final int getHeatingSum() {
        return this.heatingSum;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTempMaxException() {
        return this.tempMaxException;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTempMinException() {
        return this.tempMinException;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getHmdtMaxException() {
        return this.hmdtMaxException;
    }

    public final MonthOrYearItem copy(int tempMax, int tempMin, int hmdtMax, int hmdtMin, int heatingSum, long timestamp, int tempMaxException, int tempMinException, int hmdtMaxException, int hmdtMinException) {
        return new MonthOrYearItem(tempMax, tempMin, hmdtMax, hmdtMin, heatingSum, timestamp, tempMaxException, tempMinException, hmdtMaxException, hmdtMinException);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthOrYearItem)) {
            return false;
        }
        MonthOrYearItem monthOrYearItem = (MonthOrYearItem) other;
        return this.tempMax == monthOrYearItem.tempMax && this.tempMin == monthOrYearItem.tempMin && this.hmdtMax == monthOrYearItem.hmdtMax && this.hmdtMin == monthOrYearItem.hmdtMin && this.heatingSum == monthOrYearItem.heatingSum && this.timestamp == monthOrYearItem.timestamp && this.tempMaxException == monthOrYearItem.tempMaxException && this.tempMinException == monthOrYearItem.tempMinException && this.hmdtMaxException == monthOrYearItem.hmdtMaxException && this.hmdtMinException == monthOrYearItem.hmdtMinException;
    }

    public final int getHeatingSum() {
        return this.heatingSum;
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

    public final int getTempMax() {
        return this.tempMax;
    }

    public final int getTempMaxException() {
        return this.tempMaxException;
    }

    public final int getTempMin() {
        return this.tempMin;
    }

    public final int getTempMinException() {
        return this.tempMinException;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.tempMax) * 31) + Integer.hashCode(this.tempMin)) * 31) + Integer.hashCode(this.hmdtMax)) * 31) + Integer.hashCode(this.hmdtMin)) * 31) + Integer.hashCode(this.heatingSum)) * 31) + Long.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.tempMaxException)) * 31) + Integer.hashCode(this.tempMinException)) * 31) + Integer.hashCode(this.hmdtMaxException)) * 31) + Integer.hashCode(this.hmdtMinException);
    }

    public String toString() {
        return "MonthOrYearItem(tempMax=" + this.tempMax + ", tempMin=" + this.tempMin + ", hmdtMax=" + this.hmdtMax + ", hmdtMin=" + this.hmdtMin + ", heatingSum=" + this.heatingSum + ", timestamp=" + this.timestamp + ", tempMaxException=" + this.tempMaxException + ", tempMinException=" + this.tempMinException + ", hmdtMaxException=" + this.hmdtMaxException + ", hmdtMinException=" + this.hmdtMinException + ')';
    }
}
