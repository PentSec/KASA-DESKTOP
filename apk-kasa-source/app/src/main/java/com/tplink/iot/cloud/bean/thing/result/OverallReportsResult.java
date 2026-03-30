package com.tplink.iot.cloud.bean.thing.result;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/OverallReportsResult;", "", "data", "Lcom/tplink/iot/cloud/bean/thing/result/OverallReports;", "timestamp", "", "(Lcom/tplink/iot/cloud/bean/thing/result/OverallReports;J)V", "getData", "()Lcom/tplink/iot/cloud/bean/thing/result/OverallReports;", "getTimestamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OverallReportsResult {
    private final OverallReports data;
    private final long timestamp;

    public OverallReportsResult(OverallReports data, long j11) {
        j.h(data, "data");
        this.data = data;
        this.timestamp = j11;
    }

    public static /* synthetic */ OverallReportsResult copy$default(OverallReportsResult overallReportsResult, OverallReports overallReports, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            overallReports = overallReportsResult.data;
        }
        if ((i11 & 2) != 0) {
            j11 = overallReportsResult.timestamp;
        }
        return overallReportsResult.copy(overallReports, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OverallReports getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final OverallReportsResult copy(OverallReports data, long timestamp) {
        j.h(data, "data");
        return new OverallReportsResult(data, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverallReportsResult)) {
            return false;
        }
        OverallReportsResult overallReportsResult = (OverallReportsResult) other;
        return j.c(this.data, overallReportsResult.data) && this.timestamp == overallReportsResult.timestamp;
    }

    public final OverallReports getData() {
        return this.data;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "OverallReportsResult(data=" + this.data + ", timestamp=" + this.timestamp + ')';
    }
}
