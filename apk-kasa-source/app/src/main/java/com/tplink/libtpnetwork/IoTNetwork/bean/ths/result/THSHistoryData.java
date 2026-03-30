package com.tplink.libtpnetwork.IoTNetwork.bean.ths.result;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: THSHistoryData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005¢\u0006\u0002\u0010\tJ\u001d\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005HÆ\u0003Jc\u0010\u0011\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00052\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R*\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR*\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryData;", "", "day", "Ljava/util/ArrayList;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataDayBean;", "Lkotlin/collections/ArrayList;", "month", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataMonthYearBean;", "year", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getDay", "()Ljava/util/ArrayList;", "getMonth", "getYear", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class THSHistoryData {

    @c("day")
    private final ArrayList<THSHistoryDataDayBean> day;

    @c("month")
    private final ArrayList<THSHistoryDataMonthYearBean> month;

    @c("year")
    private final ArrayList<THSHistoryDataMonthYearBean> year;

    public THSHistoryData(ArrayList<THSHistoryDataDayBean> arrayList, ArrayList<THSHistoryDataMonthYearBean> arrayList2, ArrayList<THSHistoryDataMonthYearBean> arrayList3) {
        this.day = arrayList;
        this.month = arrayList2;
        this.year = arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ THSHistoryData copy$default(THSHistoryData tHSHistoryData, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = tHSHistoryData.day;
        }
        if ((i11 & 2) != 0) {
            arrayList2 = tHSHistoryData.month;
        }
        if ((i11 & 4) != 0) {
            arrayList3 = tHSHistoryData.year;
        }
        return tHSHistoryData.copy(arrayList, arrayList2, arrayList3);
    }

    public final ArrayList<THSHistoryDataDayBean> component1() {
        return this.day;
    }

    public final ArrayList<THSHistoryDataMonthYearBean> component2() {
        return this.month;
    }

    public final ArrayList<THSHistoryDataMonthYearBean> component3() {
        return this.year;
    }

    public final THSHistoryData copy(ArrayList<THSHistoryDataDayBean> day, ArrayList<THSHistoryDataMonthYearBean> month, ArrayList<THSHistoryDataMonthYearBean> year) {
        return new THSHistoryData(day, month, year);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof THSHistoryData)) {
            return false;
        }
        THSHistoryData tHSHistoryData = (THSHistoryData) other;
        return j.c(this.day, tHSHistoryData.day) && j.c(this.month, tHSHistoryData.month) && j.c(this.year, tHSHistoryData.year);
    }

    public final ArrayList<THSHistoryDataDayBean> getDay() {
        return this.day;
    }

    public final ArrayList<THSHistoryDataMonthYearBean> getMonth() {
        return this.month;
    }

    public final ArrayList<THSHistoryDataMonthYearBean> getYear() {
        return this.year;
    }

    public int hashCode() {
        ArrayList<THSHistoryDataDayBean> arrayList = this.day;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<THSHistoryDataMonthYearBean> arrayList2 = this.month;
        int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<THSHistoryDataMonthYearBean> arrayList3 = this.year;
        return iHashCode2 + (arrayList3 != null ? arrayList3.hashCode() : 0);
    }

    public String toString() {
        return "THSHistoryData(day=" + this.day + ", month=" + this.month + ", year=" + this.year + ')';
    }
}
