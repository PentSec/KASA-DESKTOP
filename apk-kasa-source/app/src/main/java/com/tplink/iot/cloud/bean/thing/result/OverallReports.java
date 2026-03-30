package com.tplink.iot.cloud.bean.thing.result;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J:\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/OverallReports;", "", "startIndex", "", "sum", "reportList", "", "Lcom/tplink/iot/cloud/bean/thing/result/OverallReport;", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getReportList", "()Ljava/util/List;", "setReportList", "(Ljava/util/List;)V", "getStartIndex", "()Ljava/lang/Integer;", "setStartIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSum", "setSum", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/iot/cloud/bean/thing/result/OverallReports;", "equals", "", "other", "hashCode", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OverallReports {
    private List<OverallReport> reportList;
    private Integer startIndex;
    private Integer sum;

    public OverallReports(Integer num, Integer num2, List<OverallReport> list) {
        this.startIndex = num;
        this.sum = num2;
        this.reportList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OverallReports copy$default(OverallReports overallReports, Integer num, Integer num2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = overallReports.startIndex;
        }
        if ((i11 & 2) != 0) {
            num2 = overallReports.sum;
        }
        if ((i11 & 4) != 0) {
            list = overallReports.reportList;
        }
        return overallReports.copy(num, num2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSum() {
        return this.sum;
    }

    public final List<OverallReport> component3() {
        return this.reportList;
    }

    public final OverallReports copy(Integer startIndex, Integer sum, List<OverallReport> reportList) {
        return new OverallReports(startIndex, sum, reportList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverallReports)) {
            return false;
        }
        OverallReports overallReports = (OverallReports) other;
        return j.c(this.startIndex, overallReports.startIndex) && j.c(this.sum, overallReports.sum) && j.c(this.reportList, overallReports.reportList);
    }

    public final List<OverallReport> getReportList() {
        return this.reportList;
    }

    public final Integer getStartIndex() {
        return this.startIndex;
    }

    public final Integer getSum() {
        return this.sum;
    }

    public int hashCode() {
        Integer num = this.startIndex;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.sum;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<OverallReport> list = this.reportList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setReportList(List<OverallReport> list) {
        this.reportList = list;
    }

    public final void setStartIndex(Integer num) {
        this.startIndex = num;
    }

    public final void setSum(Integer num) {
        this.sum = num;
    }

    public String toString() {
        return "OverallReports(startIndex=" + this.startIndex + ", sum=" + this.sum + ", reportList=" + this.reportList + ')';
    }
}
