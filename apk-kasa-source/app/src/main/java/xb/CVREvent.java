package xb;

import com.tplinkra.iot.devices.camera.impl.EventTriggerType;
import kotlin.Metadata;

/* JADX INFO: renamed from: xb.a, reason: from toString */
/* JADX INFO: compiled from: CVREvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lxb/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "J", "c", "()J", "setStartTime", "(J)V", "startTime", "b", "d", "endTime", "Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;", "Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;", "()Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;", "e", "(Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;)V", "eventTriggerType", "<init>", "(JJLcom/tplinkra/iot/devices/camera/impl/EventTriggerType;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CVREvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private long startTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private long endTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private EventTriggerType eventTriggerType;

    public CVREvent(long j11, long j12, EventTriggerType eventTriggerType) {
        this.startTime = j11;
        this.endTime = j12;
        this.eventTriggerType = eventTriggerType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EventTriggerType getEventTriggerType() {
        return this.eventTriggerType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    public final void d(long j11) {
        this.endTime = j11;
    }

    public final void e(EventTriggerType eventTriggerType) {
        this.eventTriggerType = eventTriggerType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CVREvent)) {
            return false;
        }
        CVREvent cVREvent = (CVREvent) other;
        return this.startTime == cVREvent.startTime && this.endTime == cVREvent.endTime && this.eventTriggerType == cVREvent.eventTriggerType;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31;
        EventTriggerType eventTriggerType = this.eventTriggerType;
        return iHashCode + (eventTriggerType == null ? 0 : eventTriggerType.hashCode());
    }

    public String toString() {
        return "CVREvent(startTime=" + this.startTime + ", endTime=" + this.endTime + ", eventTriggerType=" + this.eventTriggerType + ')';
    }
}
