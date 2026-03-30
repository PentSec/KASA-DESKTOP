package com.tplink.hellotp.features.activitycenterold.list.items.camerabatteryitem;

import com.tplinkra.iot.devices.DeviceContext;
import fa.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.list.items.camerabatteryitem.a, reason: from toString */
/* JADX INFO: compiled from: CameraBatteryItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0010\u0012\u0006\u0010#\u001a\u00020\u001f\u0012\u0006\u0010'\u001a\u00020\u0007\u0012\u0006\u0010)\u001a\u00020\u0005¢\u0006\u0004\b*\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010'\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010$¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/items/camerabatteryitem/a;", "Lfa/b;", "", "g", "f", "", "getTimestamp", "", "c", "isSelected", "Lpf0/j;", "b", "d", "isSelectable", "e", "toString", "", "hashCode", "", "other", "equals", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "getEventId", "eventId", "I", "()I", "batteryLevel", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "h", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Z", "getLowBattery", "()Z", "lowBattery", "J", "viewModelTimeStamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/tplinkra/iot/devices/DeviceContext;ZJ)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CameraBatteryItemViewModel implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String eventId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int batteryLevel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean lowBattery;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final long viewModelTimeStamp;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isSelected;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectable;

    public CameraBatteryItemViewModel(String id2, String eventId, int i11, DeviceContext deviceContext, boolean z11, long j11) {
        j.h(id2, "id");
        j.h(eventId, "eventId");
        j.h(deviceContext, "deviceContext");
        this.id = id2;
        this.eventId = eventId;
        this.batteryLevel = i11;
        this.deviceContext = deviceContext;
        this.lowBattery = z11;
        this.viewModelTimeStamp = j11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.isSelected = z11;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsSelectable() {
        return this.isSelectable;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.isSelectable = z11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraBatteryItemViewModel)) {
            return false;
        }
        CameraBatteryItemViewModel cameraBatteryItemViewModel = (CameraBatteryItemViewModel) other;
        return j.c(this.id, cameraBatteryItemViewModel.id) && j.c(this.eventId, cameraBatteryItemViewModel.eventId) && this.batteryLevel == cameraBatteryItemViewModel.batteryLevel && j.c(this.deviceContext, cameraBatteryItemViewModel.deviceContext) && this.lowBattery == cameraBatteryItemViewModel.lowBattery && this.viewModelTimeStamp == cameraBatteryItemViewModel.viewModelTimeStamp;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getEventId() {
        return this.eventId;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: getTimestamp, reason: from getter */
    public long getViewModelTimeStamp() {
        return this.viewModelTimeStamp;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.eventId.hashCode()) * 31) + Integer.hashCode(this.batteryLevel)) * 31) + this.deviceContext.hashCode()) * 31;
        boolean z11 = this.lowBattery;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((iHashCode + r12) * 31) + Long.hashCode(this.viewModelTimeStamp);
    }

    public String toString() {
        return "CameraBatteryItemViewModel(id=" + this.id + ", eventId=" + this.eventId + ", batteryLevel=" + this.batteryLevel + ", deviceContext=" + this.deviceContext + ", lowBattery=" + this.lowBattery + ", viewModelTimeStamp=" + this.viewModelTimeStamp + ')';
    }
}
