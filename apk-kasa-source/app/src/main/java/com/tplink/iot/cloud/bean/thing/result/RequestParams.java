package com.tplink.iot.cloud.bean.thing.result;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/RequestParams;", "", "startIndex", "", "lastRefreshTime", "", "(Ljava/lang/Integer;Ljava/lang/Long;)V", "getLastRefreshTime", "()Ljava/lang/Long;", "setLastRefreshTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getStartIndex", "()Ljava/lang/Integer;", "setStartIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;)Lcom/tplink/iot/cloud/bean/thing/result/RequestParams;", "equals", "", "other", "hashCode", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RequestParams {
    private Long lastRefreshTime;
    private Integer startIndex;

    public RequestParams(Integer num, Long l11) {
        this.startIndex = num;
        this.lastRefreshTime = l11;
    }

    public static /* synthetic */ RequestParams copy$default(RequestParams requestParams, Integer num, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = requestParams.startIndex;
        }
        if ((i11 & 2) != 0) {
            l11 = requestParams.lastRefreshTime;
        }
        return requestParams.copy(num, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getLastRefreshTime() {
        return this.lastRefreshTime;
    }

    public final RequestParams copy(Integer startIndex, Long lastRefreshTime) {
        return new RequestParams(startIndex, lastRefreshTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestParams)) {
            return false;
        }
        RequestParams requestParams = (RequestParams) other;
        return j.c(this.startIndex, requestParams.startIndex) && j.c(this.lastRefreshTime, requestParams.lastRefreshTime);
    }

    public final Long getLastRefreshTime() {
        return this.lastRefreshTime;
    }

    public final Integer getStartIndex() {
        return this.startIndex;
    }

    public int hashCode() {
        Integer num = this.startIndex;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l11 = this.lastRefreshTime;
        return iHashCode + (l11 != null ? l11.hashCode() : 0);
    }

    public final void setLastRefreshTime(Long l11) {
        this.lastRefreshTime = l11;
    }

    public final void setStartIndex(Integer num) {
        this.startIndex = num;
    }

    public String toString() {
        return "RequestParams(startIndex=" + this.startIndex + ", lastRefreshTime=" + this.lastRefreshTime + ')';
    }
}
