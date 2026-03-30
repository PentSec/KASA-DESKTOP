package com.tplink.iot.cloud.bean.thing.result;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003JF\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/DetailReports;", "", "startIndex", "", "sum", "reportList", "", "Lcom/tplink/iot/cloud/bean/thing/result/Report;", "timestamp", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Number;)V", "getReportList", "()Ljava/util/List;", "setReportList", "(Ljava/util/List;)V", "getStartIndex", "()Ljava/lang/Integer;", "setStartIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSum", "setSum", "getTimestamp", "()Ljava/lang/Number;", "setTimestamp", "(Ljava/lang/Number;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Number;)Lcom/tplink/iot/cloud/bean/thing/result/DetailReports;", "equals", "", "other", "hashCode", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DetailReports {
    private List<Report> reportList;
    private Integer startIndex;
    private Integer sum;
    private Number timestamp;

    public DetailReports(Integer num, Integer num2, List<Report> list, Number number) {
        this.startIndex = num;
        this.sum = num2;
        this.reportList = list;
        this.timestamp = number;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailReports copy$default(DetailReports detailReports, Integer num, Integer num2, List list, Number number, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = detailReports.startIndex;
        }
        if ((i11 & 2) != 0) {
            num2 = detailReports.sum;
        }
        if ((i11 & 4) != 0) {
            list = detailReports.reportList;
        }
        if ((i11 & 8) != 0) {
            number = detailReports.timestamp;
        }
        return detailReports.copy(num, num2, list, number);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSum() {
        return this.sum;
    }

    public final List<Report> component3() {
        return this.reportList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Number getTimestamp() {
        return this.timestamp;
    }

    public final DetailReports copy(Integer startIndex, Integer sum, List<Report> reportList, Number timestamp) {
        return new DetailReports(startIndex, sum, reportList, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailReports)) {
            return false;
        }
        DetailReports detailReports = (DetailReports) other;
        return j.c(this.startIndex, detailReports.startIndex) && j.c(this.sum, detailReports.sum) && j.c(this.reportList, detailReports.reportList) && j.c(this.timestamp, detailReports.timestamp);
    }

    public final List<Report> getReportList() {
        return this.reportList;
    }

    public final Integer getStartIndex() {
        return this.startIndex;
    }

    public final Integer getSum() {
        return this.sum;
    }

    public final Number getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        Integer num = this.startIndex;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.sum;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Report> list = this.reportList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Number number = this.timestamp;
        return iHashCode3 + (number != null ? number.hashCode() : 0);
    }

    public final void setReportList(List<Report> list) {
        this.reportList = list;
    }

    public final void setStartIndex(Integer num) {
        this.startIndex = num;
    }

    public final void setSum(Integer num) {
        this.sum = num;
    }

    public final void setTimestamp(Number number) {
        this.timestamp = number;
    }

    public String toString() {
        return "DetailReports(startIndex=" + this.startIndex + ", sum=" + this.sum + ", reportList=" + this.reportList + ", timestamp=" + this.timestamp + ')';
    }
}
