package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ReportBeans.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/DayHistoryData;", "", FirebaseAnalytics.Param.INDEX, "", "tempHmdtList", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TempHmdtItem;", "eventList", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EventItem;", "(ILjava/util/List;Ljava/util/List;)V", "getEventList", "()Ljava/util/List;", "getIndex", "()I", "getTempHmdtList", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DayHistoryData {

    @c("eventList")
    private final List<EventItem> eventList;

    @c(FirebaseAnalytics.Param.INDEX)
    private final int index;

    @c("tempHmdtHeatList")
    private final List<TempHmdtItem> tempHmdtList;

    public DayHistoryData(int i11, List<TempHmdtItem> list, List<EventItem> list2) {
        this.index = i11;
        this.tempHmdtList = list;
        this.eventList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DayHistoryData copy$default(DayHistoryData dayHistoryData, int i11, List list, List list2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = dayHistoryData.index;
        }
        if ((i12 & 2) != 0) {
            list = dayHistoryData.tempHmdtList;
        }
        if ((i12 & 4) != 0) {
            list2 = dayHistoryData.eventList;
        }
        return dayHistoryData.copy(i11, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final List<TempHmdtItem> component2() {
        return this.tempHmdtList;
    }

    public final List<EventItem> component3() {
        return this.eventList;
    }

    public final DayHistoryData copy(int index, List<TempHmdtItem> tempHmdtList, List<EventItem> eventList) {
        return new DayHistoryData(index, tempHmdtList, eventList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayHistoryData)) {
            return false;
        }
        DayHistoryData dayHistoryData = (DayHistoryData) other;
        return this.index == dayHistoryData.index && j.c(this.tempHmdtList, dayHistoryData.tempHmdtList) && j.c(this.eventList, dayHistoryData.eventList);
    }

    public final List<EventItem> getEventList() {
        return this.eventList;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List<TempHmdtItem> getTempHmdtList() {
        return this.tempHmdtList;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.index) * 31;
        List<TempHmdtItem> list = this.tempHmdtList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<EventItem> list2 = this.eventList;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "DayHistoryData(index=" + this.index + ", tempHmdtList=" + this.tempHmdtList + ", eventList=" + this.eventList + ')';
    }
}
