package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ReportBeans.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J=\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/KE110HistoryData;", "", "day", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/DayHistoryData;", "monthHistoryData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/MonthOrYearItem;", "yearHistoryData", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDay", "()Ljava/util/List;", "getMonthHistoryData", "getYearHistoryData", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class KE110HistoryData {

    @c("day")
    private final List<DayHistoryData> day;

    @c("month")
    private final List<MonthOrYearItem> monthHistoryData;

    @c("year")
    private final List<MonthOrYearItem> yearHistoryData;

    public KE110HistoryData(List<DayHistoryData> day, List<MonthOrYearItem> list, List<MonthOrYearItem> list2) {
        j.h(day, "day");
        this.day = day;
        this.monthHistoryData = list;
        this.yearHistoryData = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KE110HistoryData copy$default(KE110HistoryData kE110HistoryData, List list, List list2, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = kE110HistoryData.day;
        }
        if ((i11 & 2) != 0) {
            list2 = kE110HistoryData.monthHistoryData;
        }
        if ((i11 & 4) != 0) {
            list3 = kE110HistoryData.yearHistoryData;
        }
        return kE110HistoryData.copy(list, list2, list3);
    }

    public final List<DayHistoryData> component1() {
        return this.day;
    }

    public final List<MonthOrYearItem> component2() {
        return this.monthHistoryData;
    }

    public final List<MonthOrYearItem> component3() {
        return this.yearHistoryData;
    }

    public final KE110HistoryData copy(List<DayHistoryData> day, List<MonthOrYearItem> monthHistoryData, List<MonthOrYearItem> yearHistoryData) {
        j.h(day, "day");
        return new KE110HistoryData(day, monthHistoryData, yearHistoryData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KE110HistoryData)) {
            return false;
        }
        KE110HistoryData kE110HistoryData = (KE110HistoryData) other;
        return j.c(this.day, kE110HistoryData.day) && j.c(this.monthHistoryData, kE110HistoryData.monthHistoryData) && j.c(this.yearHistoryData, kE110HistoryData.yearHistoryData);
    }

    public final List<DayHistoryData> getDay() {
        return this.day;
    }

    public final List<MonthOrYearItem> getMonthHistoryData() {
        return this.monthHistoryData;
    }

    public final List<MonthOrYearItem> getYearHistoryData() {
        return this.yearHistoryData;
    }

    public int hashCode() {
        int iHashCode = this.day.hashCode() * 31;
        List<MonthOrYearItem> list = this.monthHistoryData;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<MonthOrYearItem> list2 = this.yearHistoryData;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "KE110HistoryData(day=" + this.day + ", monthHistoryData=" + this.monthHistoryData + ", yearHistoryData=" + this.yearHistoryData + ')';
    }
}
