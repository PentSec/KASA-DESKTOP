package com.tplink.libtpnetwork.IoTNetwork.bean.hub.params;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: HubAlarmLogsParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/params/HubRemoveAlarmLogsParams;", "", "removeAll", "", "logs", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/params/HubRemoveAlarmLogsParams$RemoveAlarmLogBean;", "(ZLjava/util/List;)V", "getLogs", "()Ljava/util/List;", "setLogs", "(Ljava/util/List;)V", "getRemoveAll", "()Z", "setRemoveAll", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RemoveAlarmLogBean", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubRemoveAlarmLogsParams {
    private List<RemoveAlarmLogBean> logs;

    @c("remove_all")
    private boolean removeAll;

    /* JADX INFO: compiled from: HubAlarmLogsParams.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/params/HubRemoveAlarmLogsParams$RemoveAlarmLogBean;", "", "id", "", "(I)V", "getId", "()I", "setId", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class RemoveAlarmLogBean {
        private int id;

        public RemoveAlarmLogBean(int i11) {
            this.id = i11;
        }

        public static /* synthetic */ RemoveAlarmLogBean copy$default(RemoveAlarmLogBean removeAlarmLogBean, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = removeAlarmLogBean.id;
            }
            return removeAlarmLogBean.copy(i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final RemoveAlarmLogBean copy(int id2) {
            return new RemoveAlarmLogBean(id2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RemoveAlarmLogBean) && this.id == ((RemoveAlarmLogBean) other).id;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            return Integer.hashCode(this.id);
        }

        public final void setId(int i11) {
            this.id = i11;
        }

        public String toString() {
            return "RemoveAlarmLogBean(id=" + this.id + ')';
        }
    }

    public HubRemoveAlarmLogsParams(boolean z11, List<RemoveAlarmLogBean> list) {
        this.removeAll = z11;
        this.logs = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HubRemoveAlarmLogsParams copy$default(HubRemoveAlarmLogsParams hubRemoveAlarmLogsParams, boolean z11, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = hubRemoveAlarmLogsParams.removeAll;
        }
        if ((i11 & 2) != 0) {
            list = hubRemoveAlarmLogsParams.logs;
        }
        return hubRemoveAlarmLogsParams.copy(z11, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRemoveAll() {
        return this.removeAll;
    }

    public final List<RemoveAlarmLogBean> component2() {
        return this.logs;
    }

    public final HubRemoveAlarmLogsParams copy(boolean removeAll, List<RemoveAlarmLogBean> logs) {
        return new HubRemoveAlarmLogsParams(removeAll, logs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubRemoveAlarmLogsParams)) {
            return false;
        }
        HubRemoveAlarmLogsParams hubRemoveAlarmLogsParams = (HubRemoveAlarmLogsParams) other;
        return this.removeAll == hubRemoveAlarmLogsParams.removeAll && j.c(this.logs, hubRemoveAlarmLogsParams.logs);
    }

    public final List<RemoveAlarmLogBean> getLogs() {
        return this.logs;
    }

    public final boolean getRemoveAll() {
        return this.removeAll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.removeAll;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        List<RemoveAlarmLogBean> list = this.logs;
        return i11 + (list == null ? 0 : list.hashCode());
    }

    public final void setLogs(List<RemoveAlarmLogBean> list) {
        this.logs = list;
    }

    public final void setRemoveAll(boolean z11) {
        this.removeAll = z11;
    }

    public String toString() {
        return "HubRemoveAlarmLogsParams(removeAll=" + this.removeAll + ", logs=" + this.logs + ')';
    }
}
