package com.tplink.libtpnetwork.IoTNetwork.bean.hub.params;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: HubAlarmLogsParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/params/HubAlarmLogsParams;", "", "startId", "", "pageSize", "(II)V", "getPageSize", "()I", "setPageSize", "(I)V", "getStartId", "setStartId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubAlarmLogsParams {

    @c("page_size")
    private int pageSize;

    @c("start_id")
    private int startId;

    public HubAlarmLogsParams(int i11, int i12) {
        this.startId = i11;
        this.pageSize = i12;
    }

    public static /* synthetic */ HubAlarmLogsParams copy$default(HubAlarmLogsParams hubAlarmLogsParams, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = hubAlarmLogsParams.startId;
        }
        if ((i13 & 2) != 0) {
            i12 = hubAlarmLogsParams.pageSize;
        }
        return hubAlarmLogsParams.copy(i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartId() {
        return this.startId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    public final HubAlarmLogsParams copy(int startId, int pageSize) {
        return new HubAlarmLogsParams(startId, pageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubAlarmLogsParams)) {
            return false;
        }
        HubAlarmLogsParams hubAlarmLogsParams = (HubAlarmLogsParams) other;
        return this.startId == hubAlarmLogsParams.startId && this.pageSize == hubAlarmLogsParams.pageSize;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getStartId() {
        return this.startId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.startId) * 31) + Integer.hashCode(this.pageSize);
    }

    public final void setPageSize(int i11) {
        this.pageSize = i11;
    }

    public final void setStartId(int i11) {
        this.startId = i11;
    }

    public String toString() {
        return "HubAlarmLogsParams(startId=" + this.startId + ", pageSize=" + this.pageSize + ')';
    }
}
