package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import com.tplinkra.iot.devices.camera.impl.EventTriggerType;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.a, reason: from toString */
/* JADX INFO: compiled from: CVREventItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\rR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "J", "b", "()J", "startTime", "endTime", "Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;", "c", "Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;", "()Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;", "triggerType", "d", "Z", "()Z", "isSelected", "<init>", "(JJLcom/tplinkra/iot/devices/camera/impl/EventTriggerType;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CVREventItemViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long startTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long endTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final EventTriggerType triggerType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    public CVREventItemViewModel(long j11, long j12, EventTriggerType triggerType, boolean z11) {
        j.h(triggerType, "triggerType");
        this.startTime = j11;
        this.endTime = j12;
        this.triggerType = triggerType;
        this.isSelected = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EventTriggerType getTriggerType() {
        return this.triggerType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CVREventItemViewModel)) {
            return false;
        }
        CVREventItemViewModel cVREventItemViewModel = (CVREventItemViewModel) other;
        return this.startTime == cVREventItemViewModel.startTime && this.endTime == cVREventItemViewModel.endTime && this.triggerType == cVREventItemViewModel.triggerType && this.isSelected == cVREventItemViewModel.isSelected;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31) + this.triggerType.hashCode()) * 31;
        boolean z11 = this.isSelected;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return "CVREventItemViewModel(startTime=" + this.startTime + ", endTime=" + this.endTime + ", triggerType=" + this.triggerType + ", isSelected=" + this.isSelected + ')';
    }

    public /* synthetic */ CVREventItemViewModel(long j11, long j12, EventTriggerType eventTriggerType, boolean z11, int i11, kotlin.jvm.internal.f fVar) {
        this(j11, j12, eventTriggerType, (i11 & 8) != 0 ? false : z11);
    }
}
