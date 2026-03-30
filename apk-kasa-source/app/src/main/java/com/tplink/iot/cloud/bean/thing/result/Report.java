package com.tplink.iot.cloud.bean.thing.result;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003JB\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/Report;", "", FirebaseAnalytics.Param.INDEX, "", "tempList", "", "Lcom/tplink/iot/cloud/bean/thing/result/Temp;", "eventList", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "getEventList", "()Ljava/util/List;", "setEventList", "(Ljava/util/List;)V", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTempList", "setTempList", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lcom/tplink/iot/cloud/bean/thing/result/Report;", "equals", "", "other", "hashCode", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Report {
    private List<Temp> eventList;
    private Integer index;
    private List<Temp> tempList;

    public Report(Integer num, List<Temp> list, List<Temp> list2) {
        this.index = num;
        this.tempList = list;
        this.eventList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Report copy$default(Report report, Integer num, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = report.index;
        }
        if ((i11 & 2) != 0) {
            list = report.tempList;
        }
        if ((i11 & 4) != 0) {
            list2 = report.eventList;
        }
        return report.copy(num, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    public final List<Temp> component2() {
        return this.tempList;
    }

    public final List<Temp> component3() {
        return this.eventList;
    }

    public final Report copy(Integer index, List<Temp> tempList, List<Temp> eventList) {
        return new Report(index, tempList, eventList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Report)) {
            return false;
        }
        Report report = (Report) other;
        return j.c(this.index, report.index) && j.c(this.tempList, report.tempList) && j.c(this.eventList, report.eventList);
    }

    public final List<Temp> getEventList() {
        return this.eventList;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final List<Temp> getTempList() {
        return this.tempList;
    }

    public int hashCode() {
        Integer num = this.index;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Temp> list = this.tempList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Temp> list2 = this.eventList;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setEventList(List<Temp> list) {
        this.eventList = list;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setTempList(List<Temp> list) {
        this.tempList = list;
    }

    public String toString() {
        return "Report(index=" + this.index + ", tempList=" + this.tempList + ", eventList=" + this.eventList + ')';
    }
}
