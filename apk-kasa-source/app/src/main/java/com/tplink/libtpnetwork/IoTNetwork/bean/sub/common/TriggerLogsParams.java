package com.tplink.libtpnetwork.IoTNetwork.bean.sub.common;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: TriggerLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLogsParams;", "", "deviceId", "", "startId", "", "pageSize", "(Ljava/lang/String;II)V", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getPageSize", "()I", "setPageSize", "(I)V", "getStartId", "setStartId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TriggerLogsParams {

    @c("device_id")
    private String deviceId;

    @c("page_size")
    private int pageSize;

    @c("start_id")
    private int startId;

    public TriggerLogsParams(String deviceId, int i11, int i12) {
        j.h(deviceId, "deviceId");
        this.deviceId = deviceId;
        this.startId = i11;
        this.pageSize = i12;
    }

    public static /* synthetic */ TriggerLogsParams copy$default(TriggerLogsParams triggerLogsParams, String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = triggerLogsParams.deviceId;
        }
        if ((i13 & 2) != 0) {
            i11 = triggerLogsParams.startId;
        }
        if ((i13 & 4) != 0) {
            i12 = triggerLogsParams.pageSize;
        }
        return triggerLogsParams.copy(str, i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartId() {
        return this.startId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    public final TriggerLogsParams copy(String deviceId, int startId, int pageSize) {
        j.h(deviceId, "deviceId");
        return new TriggerLogsParams(deviceId, startId, pageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerLogsParams)) {
            return false;
        }
        TriggerLogsParams triggerLogsParams = (TriggerLogsParams) other;
        return j.c(this.deviceId, triggerLogsParams.deviceId) && this.startId == triggerLogsParams.startId && this.pageSize == triggerLogsParams.pageSize;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getStartId() {
        return this.startId;
    }

    public int hashCode() {
        return (((this.deviceId.hashCode() * 31) + Integer.hashCode(this.startId)) * 31) + Integer.hashCode(this.pageSize);
    }

    public final void setDeviceId(String str) {
        j.h(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setPageSize(int i11) {
        this.pageSize = i11;
    }

    public final void setStartId(int i11) {
        this.startId = i11;
    }

    public String toString() {
        return "TriggerLogsParams(deviceId=" + this.deviceId + ", startId=" + this.startId + ", pageSize=" + this.pageSize + ')';
    }
}
