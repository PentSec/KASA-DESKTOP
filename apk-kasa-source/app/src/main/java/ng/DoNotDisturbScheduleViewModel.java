package ng;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;

/* JADX INFO: renamed from: ng.o, reason: from toString */
/* JADX INFO: compiled from: DoNotDisturbScheduleViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lng/o;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplinkra/iot/devices/common/Schedule;", "a", "Lcom/tplinkra/iot/devices/common/Schedule;", "()Lcom/tplinkra/iot/devices/common/Schedule;", "setSchedule", "(Lcom/tplinkra/iot/devices/common/Schedule;)V", "schedule", "Lcom/tplinkra/iot/devices/DeviceContext;", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/common/Schedule;Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DoNotDisturbScheduleViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private Schedule schedule;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeviceContext deviceContext;

    public DoNotDisturbScheduleViewModel(Schedule schedule, DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(schedule, "schedule");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.schedule = schedule;
        this.deviceContext = deviceContext;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Schedule getSchedule() {
        return this.schedule;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoNotDisturbScheduleViewModel)) {
            return false;
        }
        DoNotDisturbScheduleViewModel doNotDisturbScheduleViewModel = (DoNotDisturbScheduleViewModel) other;
        return kotlin.jvm.internal.j.c(this.schedule, doNotDisturbScheduleViewModel.schedule) && kotlin.jvm.internal.j.c(this.deviceContext, doNotDisturbScheduleViewModel.deviceContext);
    }

    public int hashCode() {
        return (this.schedule.hashCode() * 31) + this.deviceContext.hashCode();
    }

    public String toString() {
        return "DoNotDisturbScheduleViewModel(schedule=" + this.schedule + ", deviceContext=" + this.deviceContext + ')';
    }
}
