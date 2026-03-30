package com.tplink.iot.adapter.iothub;

import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.iot.adapter.iothub.a, reason: from toString */
/* JADX INFO: compiled from: HubEventLogAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001\tB'\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\t\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/iot/adapter/iothub/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "getType", "()I", "type", "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "timestamp", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "c", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "()Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "setEventLog", "(Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;)V", "eventLog", "()Z", "isDate", "<init>", "(ILjava/lang/Long;Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;)V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class HubEventLogItemBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private Long timestamp;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private ThingEventLog eventLog;

    public HubEventLogItemBean(int i11, Long l11, ThingEventLog thingEventLog) {
        this.type = i11;
        this.timestamp = l11;
        this.eventLog = thingEventLog;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ThingEventLog getEventLog() {
        return this.eventLog;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final boolean c() {
        return this.type == 1;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubEventLogItemBean)) {
            return false;
        }
        HubEventLogItemBean hubEventLogItemBean = (HubEventLogItemBean) other;
        return this.type == hubEventLogItemBean.type && j.c(this.timestamp, hubEventLogItemBean.timestamp) && j.c(this.eventLog, hubEventLogItemBean.eventLog);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        Long l11 = this.timestamp;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        ThingEventLog thingEventLog = this.eventLog;
        return iHashCode2 + (thingEventLog != null ? thingEventLog.hashCode() : 0);
    }

    public String toString() {
        return "HubEventLogItemBean(type=" + this.type + ", timestamp=" + this.timestamp + ", eventLog=" + this.eventLog + ')';
    }

    public /* synthetic */ HubEventLogItemBean(int i11, Long l11, ThingEventLog thingEventLog, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? null : l11, (i12 & 4) != 0 ? null : thingEventLog);
    }
}
