package com.tplink.libtpnetwork.IoTNetwork.bean.ths.result;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: THSHistoryData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\t\u0012\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\t¢\u0006\u0002\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J\u0019\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\tHÆ\u0003J\u0019\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\tHÆ\u0003J\u0085\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\t2\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\fHÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R&\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0007j\b\u0012\u0004\u0012\u00020\f`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R&\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSLocalHistoryData;", "", "localTime", "", "tempUnit", "", "past24hTemp", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "past24hTempException", "past24hHumidity", "", "past24hHumidityException", "(JLjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getLocalTime", "()J", "getPast24hHumidity", "()Ljava/util/ArrayList;", "getPast24hHumidityException", "getPast24hTemp", "getPast24hTempException", "getTempUnit", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class THSLocalHistoryData {

    @c("local_time")
    private final long localTime;

    @c("past24h_humidity")
    private final ArrayList<Integer> past24hHumidity;

    @c("past24h_humidity_exception")
    private final ArrayList<Integer> past24hHumidityException;

    @c("past24h_temp")
    private final ArrayList<Float> past24hTemp;

    @c("past24h_temp_exception")
    private final ArrayList<Float> past24hTempException;

    @c("temp_unit")
    private final String tempUnit;

    public THSLocalHistoryData(long j11, String tempUnit, ArrayList<Float> past24hTemp, ArrayList<Float> past24hTempException, ArrayList<Integer> past24hHumidity, ArrayList<Integer> past24hHumidityException) {
        j.h(tempUnit, "tempUnit");
        j.h(past24hTemp, "past24hTemp");
        j.h(past24hTempException, "past24hTempException");
        j.h(past24hHumidity, "past24hHumidity");
        j.h(past24hHumidityException, "past24hHumidityException");
        this.localTime = j11;
        this.tempUnit = tempUnit;
        this.past24hTemp = past24hTemp;
        this.past24hTempException = past24hTempException;
        this.past24hHumidity = past24hHumidity;
        this.past24hHumidityException = past24hHumidityException;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLocalTime() {
        return this.localTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTempUnit() {
        return this.tempUnit;
    }

    public final ArrayList<Float> component3() {
        return this.past24hTemp;
    }

    public final ArrayList<Float> component4() {
        return this.past24hTempException;
    }

    public final ArrayList<Integer> component5() {
        return this.past24hHumidity;
    }

    public final ArrayList<Integer> component6() {
        return this.past24hHumidityException;
    }

    public final THSLocalHistoryData copy(long localTime, String tempUnit, ArrayList<Float> past24hTemp, ArrayList<Float> past24hTempException, ArrayList<Integer> past24hHumidity, ArrayList<Integer> past24hHumidityException) {
        j.h(tempUnit, "tempUnit");
        j.h(past24hTemp, "past24hTemp");
        j.h(past24hTempException, "past24hTempException");
        j.h(past24hHumidity, "past24hHumidity");
        j.h(past24hHumidityException, "past24hHumidityException");
        return new THSLocalHistoryData(localTime, tempUnit, past24hTemp, past24hTempException, past24hHumidity, past24hHumidityException);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof THSLocalHistoryData)) {
            return false;
        }
        THSLocalHistoryData tHSLocalHistoryData = (THSLocalHistoryData) other;
        return this.localTime == tHSLocalHistoryData.localTime && j.c(this.tempUnit, tHSLocalHistoryData.tempUnit) && j.c(this.past24hTemp, tHSLocalHistoryData.past24hTemp) && j.c(this.past24hTempException, tHSLocalHistoryData.past24hTempException) && j.c(this.past24hHumidity, tHSLocalHistoryData.past24hHumidity) && j.c(this.past24hHumidityException, tHSLocalHistoryData.past24hHumidityException);
    }

    public final long getLocalTime() {
        return this.localTime;
    }

    public final ArrayList<Integer> getPast24hHumidity() {
        return this.past24hHumidity;
    }

    public final ArrayList<Integer> getPast24hHumidityException() {
        return this.past24hHumidityException;
    }

    public final ArrayList<Float> getPast24hTemp() {
        return this.past24hTemp;
    }

    public final ArrayList<Float> getPast24hTempException() {
        return this.past24hTempException;
    }

    public final String getTempUnit() {
        return this.tempUnit;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.localTime) * 31) + this.tempUnit.hashCode()) * 31) + this.past24hTemp.hashCode()) * 31) + this.past24hTempException.hashCode()) * 31) + this.past24hHumidity.hashCode()) * 31) + this.past24hHumidityException.hashCode();
    }

    public String toString() {
        return "THSLocalHistoryData(localTime=" + this.localTime + ", tempUnit=" + this.tempUnit + ", past24hTemp=" + this.past24hTemp + ", past24hTempException=" + this.past24hTempException + ", past24hHumidity=" + this.past24hHumidity + ", past24hHumidityException=" + this.past24hHumidityException + ')';
    }
}
