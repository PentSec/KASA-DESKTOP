package re;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: re.c, reason: from toString */
/* JADX INFO: compiled from: DeviceScheduleListViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\n\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001b"}, d2 = {"Lre/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplinkra/iot/devices/common/Schedule;", "a", "Lcom/tplinkra/iot/devices/common/Schedule;", "b", "()Lcom/tplinkra/iot/devices/common/Schedule;", "setSchedule", "(Lcom/tplinkra/iot/devices/common/Schedule;)V", "schedule", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "c", "I", "()I", "viewType", "<init>", "(Lcom/tplinkra/iot/devices/common/Schedule;Lcom/tplinkra/iot/devices/DeviceContext;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DeviceScheduleListViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private Schedule schedule;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int viewType;

    public DeviceScheduleListViewModel(Schedule schedule, DeviceContext deviceContext, int i11) {
        j.h(schedule, "schedule");
        j.h(deviceContext, "deviceContext");
        this.schedule = schedule;
        this.deviceContext = deviceContext;
        this.viewType = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Schedule getSchedule() {
        return this.schedule;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceScheduleListViewModel)) {
            return false;
        }
        DeviceScheduleListViewModel deviceScheduleListViewModel = (DeviceScheduleListViewModel) other;
        return j.c(this.schedule, deviceScheduleListViewModel.schedule) && j.c(this.deviceContext, deviceScheduleListViewModel.deviceContext) && this.viewType == deviceScheduleListViewModel.viewType;
    }

    public int hashCode() {
        return (((this.schedule.hashCode() * 31) + this.deviceContext.hashCode()) * 31) + Integer.hashCode(this.viewType);
    }

    public String toString() {
        return "DeviceScheduleListViewModel(schedule=" + this.schedule + ", deviceContext=" + this.deviceContext + ", viewType=" + this.viewType + ')';
    }
}
