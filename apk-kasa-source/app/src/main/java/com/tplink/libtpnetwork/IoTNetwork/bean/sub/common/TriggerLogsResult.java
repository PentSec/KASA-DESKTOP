package com.tplink.libtpnetwork.IoTNetwork.bean.sub.common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: TriggerLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLogsResult;", "", "startId", "", "sum", "logs", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "(IILjava/util/List;)V", "getLogs", "()Ljava/util/List;", "setLogs", "(Ljava/util/List;)V", "getStartId", "()I", "setStartId", "(I)V", "getSum", "setSum", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TriggerLogsResult {
    private List<TriggerLog> logs;

    @c("start_id")
    private int startId;
    private int sum;

    public TriggerLogsResult(int i11, int i12, List<TriggerLog> logs) {
        j.h(logs, "logs");
        this.startId = i11;
        this.sum = i12;
        this.logs = logs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TriggerLogsResult copy$default(TriggerLogsResult triggerLogsResult, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = triggerLogsResult.startId;
        }
        if ((i13 & 2) != 0) {
            i12 = triggerLogsResult.sum;
        }
        if ((i13 & 4) != 0) {
            list = triggerLogsResult.logs;
        }
        return triggerLogsResult.copy(i11, i12, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartId() {
        return this.startId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSum() {
        return this.sum;
    }

    public final List<TriggerLog> component3() {
        return this.logs;
    }

    public final TriggerLogsResult copy(int startId, int sum, List<TriggerLog> logs) {
        j.h(logs, "logs");
        return new TriggerLogsResult(startId, sum, logs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerLogsResult)) {
            return false;
        }
        TriggerLogsResult triggerLogsResult = (TriggerLogsResult) other;
        return this.startId == triggerLogsResult.startId && this.sum == triggerLogsResult.sum && j.c(this.logs, triggerLogsResult.logs);
    }

    public final List<TriggerLog> getLogs() {
        return this.logs;
    }

    public final int getStartId() {
        return this.startId;
    }

    public final int getSum() {
        return this.sum;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.startId) * 31) + Integer.hashCode(this.sum)) * 31) + this.logs.hashCode();
    }

    public final void setLogs(List<TriggerLog> list) {
        j.h(list, "<set-?>");
        this.logs = list;
    }

    public final void setStartId(int i11) {
        this.startId = i11;
    }

    public final void setSum(int i11) {
        this.sum = i11;
    }

    public String toString() {
        return "TriggerLogsResult(startId=" + this.startId + ", sum=" + this.sum + ", logs=" + this.logs + ')';
    }
}
