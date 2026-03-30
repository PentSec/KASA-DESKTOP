package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.iot.cloud.bean.thing.result.DetailReportsResult;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TRVCacheDataBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TRVCacheDataBean;", "", "date", "", "detailReports", "Lcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;", "(JLcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;)V", "getDate", "()J", "setDate", "(J)V", "getDetailReports", "()Lcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;", "setDetailReports", "(Lcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TRVCacheDataBean {
    private long date;
    private DetailReportsResult detailReports;

    public TRVCacheDataBean(long j11, DetailReportsResult detailReports) {
        j.h(detailReports, "detailReports");
        this.date = j11;
        this.detailReports = detailReports;
    }

    public static /* synthetic */ TRVCacheDataBean copy$default(TRVCacheDataBean tRVCacheDataBean, long j11, DetailReportsResult detailReportsResult, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = tRVCacheDataBean.date;
        }
        if ((i11 & 2) != 0) {
            detailReportsResult = tRVCacheDataBean.detailReports;
        }
        return tRVCacheDataBean.copy(j11, detailReportsResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DetailReportsResult getDetailReports() {
        return this.detailReports;
    }

    public final TRVCacheDataBean copy(long date, DetailReportsResult detailReports) {
        j.h(detailReports, "detailReports");
        return new TRVCacheDataBean(date, detailReports);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TRVCacheDataBean)) {
            return false;
        }
        TRVCacheDataBean tRVCacheDataBean = (TRVCacheDataBean) other;
        return this.date == tRVCacheDataBean.date && j.c(this.detailReports, tRVCacheDataBean.detailReports);
    }

    public final long getDate() {
        return this.date;
    }

    public final DetailReportsResult getDetailReports() {
        return this.detailReports;
    }

    public int hashCode() {
        return (Long.hashCode(this.date) * 31) + this.detailReports.hashCode();
    }

    public final void setDate(long j11) {
        this.date = j11;
    }

    public final void setDetailReports(DetailReportsResult detailReportsResult) {
        j.h(detailReportsResult, "<set-?>");
        this.detailReports = detailReportsResult;
    }

    public String toString() {
        return "TRVCacheDataBean(date=" + this.date + ", detailReports=" + this.detailReports + ')';
    }
}
