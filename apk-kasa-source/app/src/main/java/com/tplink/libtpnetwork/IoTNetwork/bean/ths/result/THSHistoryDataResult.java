package com.tplink.libtpnetwork.IoTNetwork.bean.ths.result;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: THSHistoryData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataResult;", "", "timeStamp", "", "data", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryData;", "(JLcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryData;)V", "getData", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryData;", "getTimeStamp", "()J", "setTimeStamp", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class THSHistoryDataResult {
    private final THSHistoryData data;
    private long timeStamp;

    public THSHistoryDataResult(long j11, THSHistoryData data) {
        j.h(data, "data");
        this.timeStamp = j11;
        this.data = data;
    }

    public static /* synthetic */ THSHistoryDataResult copy$default(THSHistoryDataResult tHSHistoryDataResult, long j11, THSHistoryData tHSHistoryData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = tHSHistoryDataResult.timeStamp;
        }
        if ((i11 & 2) != 0) {
            tHSHistoryData = tHSHistoryDataResult.data;
        }
        return tHSHistoryDataResult.copy(j11, tHSHistoryData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final THSHistoryData getData() {
        return this.data;
    }

    public final THSHistoryDataResult copy(long timeStamp, THSHistoryData data) {
        j.h(data, "data");
        return new THSHistoryDataResult(timeStamp, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof THSHistoryDataResult)) {
            return false;
        }
        THSHistoryDataResult tHSHistoryDataResult = (THSHistoryDataResult) other;
        return this.timeStamp == tHSHistoryDataResult.timeStamp && j.c(this.data, tHSHistoryDataResult.data);
    }

    public final THSHistoryData getData() {
        return this.data;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        return (Long.hashCode(this.timeStamp) * 31) + this.data.hashCode();
    }

    public final void setTimeStamp(long j11) {
        this.timeStamp = j11;
    }

    public String toString() {
        return "THSHistoryDataResult(timeStamp=" + this.timeStamp + ", data=" + this.data + ')';
    }
}
