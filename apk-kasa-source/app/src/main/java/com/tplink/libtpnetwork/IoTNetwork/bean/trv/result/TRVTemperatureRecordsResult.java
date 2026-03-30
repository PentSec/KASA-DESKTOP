package com.tplink.libtpnetwork.IoTNetwork.bean.trv.result;

import com.tplink.iot.cloud.bean.thing.common.ThingTemperatureRecords;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: TRVTemperatureRecordsResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BU\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003Je\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u000bHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006'"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/TRVTemperatureRecordsResult;", "", "temperatureRecords", "Lcom/tplink/iot/cloud/bean/thing/common/ThingTemperatureRecords;", "(Lcom/tplink/iot/cloud/bean/thing/common/ThingTemperatureRecords;)V", "localTime", "", "currentTemp", "", "today", "", "", "todayStatus", "yesterday", "yesterdayStatus", "(JFLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCurrentTemp", "()F", "getLocalTime", "()J", "getToday", "()Ljava/util/List;", "getTodayStatus", "getYesterday", "getYesterdayStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TRVTemperatureRecordsResult {
    public static final int INVALID_VAL = -200;
    public static final int STATUS_HEATING = 2;
    public static final int STATUS_OFF = 0;
    public static final int STATUS_WORKING = 1;

    @c("current_temp")
    private final float currentTemp;

    @c("local_time")
    private final long localTime;
    private final List<Integer> today;

    @c("today_status")
    private final List<Integer> todayStatus;
    private final List<Integer> yesterday;

    @c("yesterday_status")
    private final List<Integer> yesterdayStatus;

    public TRVTemperatureRecordsResult(long j11, float f11, List<Integer> list, List<Integer> list2, List<Integer> list3, List<Integer> list4) {
        this.localTime = j11;
        this.currentTemp = f11;
        this.today = list;
        this.todayStatus = list2;
        this.yesterday = list3;
        this.yesterdayStatus = list4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLocalTime() {
        return this.localTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getCurrentTemp() {
        return this.currentTemp;
    }

    public final List<Integer> component3() {
        return this.today;
    }

    public final List<Integer> component4() {
        return this.todayStatus;
    }

    public final List<Integer> component5() {
        return this.yesterday;
    }

    public final List<Integer> component6() {
        return this.yesterdayStatus;
    }

    public final TRVTemperatureRecordsResult copy(long localTime, float currentTemp, List<Integer> today, List<Integer> todayStatus, List<Integer> yesterday, List<Integer> yesterdayStatus) {
        return new TRVTemperatureRecordsResult(localTime, currentTemp, today, todayStatus, yesterday, yesterdayStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TRVTemperatureRecordsResult)) {
            return false;
        }
        TRVTemperatureRecordsResult tRVTemperatureRecordsResult = (TRVTemperatureRecordsResult) other;
        return this.localTime == tRVTemperatureRecordsResult.localTime && Float.compare(this.currentTemp, tRVTemperatureRecordsResult.currentTemp) == 0 && j.c(this.today, tRVTemperatureRecordsResult.today) && j.c(this.todayStatus, tRVTemperatureRecordsResult.todayStatus) && j.c(this.yesterday, tRVTemperatureRecordsResult.yesterday) && j.c(this.yesterdayStatus, tRVTemperatureRecordsResult.yesterdayStatus);
    }

    public final float getCurrentTemp() {
        return this.currentTemp;
    }

    public final long getLocalTime() {
        return this.localTime;
    }

    public final List<Integer> getToday() {
        return this.today;
    }

    public final List<Integer> getTodayStatus() {
        return this.todayStatus;
    }

    public final List<Integer> getYesterday() {
        return this.yesterday;
    }

    public final List<Integer> getYesterdayStatus() {
        return this.yesterdayStatus;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.localTime) * 31) + Float.hashCode(this.currentTemp)) * 31;
        List<Integer> list = this.today;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.todayStatus;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.yesterday;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.yesterdayStatus;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "TRVTemperatureRecordsResult(localTime=" + this.localTime + ", currentTemp=" + this.currentTemp + ", today=" + this.today + ", todayStatus=" + this.todayStatus + ", yesterday=" + this.yesterday + ", yesterdayStatus=" + this.yesterdayStatus + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TRVTemperatureRecordsResult(ThingTemperatureRecords temperatureRecords) {
        this(temperatureRecords.getLocalTime(), temperatureRecords.getCurrentTemp(), temperatureRecords.getToday(), temperatureRecords.getTodayStatus(), temperatureRecords.getYesterday(), temperatureRecords.getYesterdayStatus());
        j.h(temperatureRecords, "temperatureRecords");
    }
}
