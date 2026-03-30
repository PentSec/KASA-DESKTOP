package com.tplink.iot.adapter.iotsensor;

import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.iot.adapter.iotsensor.a, reason: from toString */
/* JADX INFO: compiled from: SensorTriggerLogAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001\tB'\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\"\u0010#J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\t\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010!\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006%"}, d2 = {"Lcom/tplink/iot/adapter/iotsensor/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "getType", "()I", "type", "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "timestamp", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "setTriggerLog", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;)V", "triggerLog", "d", "Z", "()Z", "isDate", "e", "isLog", "<init>", "(ILjava/lang/Long;Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;)V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class SensorTriggerLogItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private Long timestamp;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private TriggerLog triggerLog;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isDate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isLog;

    public SensorTriggerLogItem(int i11, Long l11, TriggerLog triggerLog) {
        this.type = i11;
        this.timestamp = l11;
        this.triggerLog = triggerLog;
        this.isDate = i11 == 1;
        this.isLog = i11 == 2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TriggerLog getTriggerLog() {
        return this.triggerLog;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsDate() {
        return this.isDate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsLog() {
        return this.isLog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorTriggerLogItem)) {
            return false;
        }
        SensorTriggerLogItem sensorTriggerLogItem = (SensorTriggerLogItem) other;
        return this.type == sensorTriggerLogItem.type && j.c(this.timestamp, sensorTriggerLogItem.timestamp) && j.c(this.triggerLog, sensorTriggerLogItem.triggerLog);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        Long l11 = this.timestamp;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        TriggerLog triggerLog = this.triggerLog;
        return iHashCode2 + (triggerLog != null ? triggerLog.hashCode() : 0);
    }

    public String toString() {
        return "SensorTriggerLogItem(type=" + this.type + ", timestamp=" + this.timestamp + ", triggerLog=" + this.triggerLog + ')';
    }

    public /* synthetic */ SensorTriggerLogItem(int i11, Long l11, TriggerLog triggerLog, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? null : l11, (i12 & 4) != 0 ? null : triggerLog);
    }
}
