package com.tplink.libtpnetwork.IoTNetwork.bean.sub.common;

import androidx.core.app.NotificationCompat;
import com.tplink.iot.cloud.bean.smart.common.RelatedSmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TriggerLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BO\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0017\u00100\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010HÆ\u0003J_\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0006HÖ\u0001J\t\u00108\u001a\u00020\nHÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00069"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "", "thingEventLog", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "(Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;)V", "id", "", "timestamp", "", NotificationCompat.CATEGORY_EVENT, "", "params", "", "sourceSmart", "Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;", "triggerSmartList", "", "(IJLjava/lang/String;Ljava/util/Map;Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;Ljava/util/List;)V", "getEvent", "()Ljava/lang/String;", "setEvent", "(Ljava/lang/String;)V", "eventId", "getEventId", "setEventId", "getId", "()I", "setId", "(I)V", "getParams", "()Ljava/util/Map;", "setParams", "(Ljava/util/Map;)V", "getSourceSmart", "()Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;", "setSourceSmart", "(Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;)V", "getTimestamp", "()J", "setTimestamp", "(J)V", "getTriggerSmartList", "()Ljava/util/List;", "setTriggerSmartList", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TriggerLog {
    private String event;
    private String eventId;
    private int id;
    private Map<String, ? extends Object> params;
    private RelatedSmartInfo sourceSmart;
    private long timestamp;
    private List<? extends RelatedSmartInfo> triggerSmartList;

    public TriggerLog(int i11, long j11, String str, Map<String, ? extends Object> map, RelatedSmartInfo relatedSmartInfo, List<? extends RelatedSmartInfo> list) {
        this.id = i11;
        this.timestamp = j11;
        this.event = str;
        this.params = map;
        this.sourceSmart = relatedSmartInfo;
        this.triggerSmartList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TriggerLog copy$default(TriggerLog triggerLog, int i11, long j11, String str, Map map, RelatedSmartInfo relatedSmartInfo, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = triggerLog.id;
        }
        if ((i12 & 2) != 0) {
            j11 = triggerLog.timestamp;
        }
        long j12 = j11;
        if ((i12 & 4) != 0) {
            str = triggerLog.event;
        }
        String str2 = str;
        if ((i12 & 8) != 0) {
            map = triggerLog.params;
        }
        Map map2 = map;
        if ((i12 & 16) != 0) {
            relatedSmartInfo = triggerLog.sourceSmart;
        }
        RelatedSmartInfo relatedSmartInfo2 = relatedSmartInfo;
        if ((i12 & 32) != 0) {
            list = triggerLog.triggerSmartList;
        }
        return triggerLog.copy(i11, j12, str2, map2, relatedSmartInfo2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    public final Map<String, Object> component4() {
        return this.params;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RelatedSmartInfo getSourceSmart() {
        return this.sourceSmart;
    }

    public final List<RelatedSmartInfo> component6() {
        return this.triggerSmartList;
    }

    public final TriggerLog copy(int id2, long timestamp, String event, Map<String, ? extends Object> params, RelatedSmartInfo sourceSmart, List<? extends RelatedSmartInfo> triggerSmartList) {
        return new TriggerLog(id2, timestamp, event, params, sourceSmart, triggerSmartList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerLog)) {
            return false;
        }
        TriggerLog triggerLog = (TriggerLog) other;
        return this.id == triggerLog.id && this.timestamp == triggerLog.timestamp && j.c(this.event, triggerLog.event) && j.c(this.params, triggerLog.params) && j.c(this.sourceSmart, triggerLog.sourceSmart) && j.c(this.triggerSmartList, triggerLog.triggerSmartList);
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final int getId() {
        return this.id;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final RelatedSmartInfo getSourceSmart() {
        return this.sourceSmart;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final List<RelatedSmartInfo> getTriggerSmartList() {
        return this.triggerSmartList;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.id) * 31) + Long.hashCode(this.timestamp)) * 31;
        String str = this.event;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, ? extends Object> map = this.params;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        RelatedSmartInfo relatedSmartInfo = this.sourceSmart;
        int iHashCode4 = (iHashCode3 + (relatedSmartInfo == null ? 0 : relatedSmartInfo.hashCode())) * 31;
        List<? extends RelatedSmartInfo> list = this.triggerSmartList;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final void setEvent(String str) {
        this.event = str;
    }

    public final void setEventId(String str) {
        this.eventId = str;
    }

    public final void setId(int i11) {
        this.id = i11;
    }

    public final void setParams(Map<String, ? extends Object> map) {
        this.params = map;
    }

    public final void setSourceSmart(RelatedSmartInfo relatedSmartInfo) {
        this.sourceSmart = relatedSmartInfo;
    }

    public final void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public final void setTriggerSmartList(List<? extends RelatedSmartInfo> list) {
        this.triggerSmartList = list;
    }

    public String toString() {
        return "TriggerLog(id=" + this.id + ", timestamp=" + this.timestamp + ", event=" + this.event + ", params=" + this.params + ", sourceSmart=" + this.sourceSmart + ", triggerSmartList=" + this.triggerSmartList + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TriggerLog(ThingEventLog thingEventLog) {
        j.h(thingEventLog, "thingEventLog");
        Integer logId = thingEventLog.getLogId();
        this(logId == null ? 0 : logId.intValue(), thingEventLog.getTimestamp(), thingEventLog.getName(), thingEventLog.getParams(), thingEventLog.getSourceSmart(), thingEventLog.getTriggerSmartList());
        this.eventId = thingEventLog.getEventId();
    }
}
