package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ReportBeans.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EventItem;", "", "deviceState", "", "", "timestamp", "", "(Ljava/util/List;J)V", "getDeviceState", "()Ljava/util/List;", "getTimestamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EventItem {

    @c("deviceState")
    private final List<String> deviceState;

    @c("timestamp")
    private final long timestamp;

    public EventItem(List<String> deviceState, long j11) {
        j.h(deviceState, "deviceState");
        this.deviceState = deviceState;
        this.timestamp = j11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventItem copy$default(EventItem eventItem, List list, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = eventItem.deviceState;
        }
        if ((i11 & 2) != 0) {
            j11 = eventItem.timestamp;
        }
        return eventItem.copy(list, j11);
    }

    public final List<String> component1() {
        return this.deviceState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final EventItem copy(List<String> deviceState, long timestamp) {
        j.h(deviceState, "deviceState");
        return new EventItem(deviceState, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventItem)) {
            return false;
        }
        EventItem eventItem = (EventItem) other;
        return j.c(this.deviceState, eventItem.deviceState) && this.timestamp == eventItem.timestamp;
    }

    public final List<String> getDeviceState() {
        return this.deviceState;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (this.deviceState.hashCode() * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "EventItem(deviceState=" + this.deviceState + ", timestamp=" + this.timestamp + ')';
    }
}
