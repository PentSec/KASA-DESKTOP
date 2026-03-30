package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.g, reason: from toString */
/* JADX INFO: compiled from: PreconfiguredDevicesViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0003B!\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/g;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "b", "I", "()I", "viewType", "c", "getItemCount", "itemCount", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;II)V", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class PreconfiguredDevicesViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int viewType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int itemCount;

    public PreconfiguredDevicesViewModel(DeviceContext deviceContext, int i11, int i12) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        this.viewType = i11;
        this.itemCount = i12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreconfiguredDevicesViewModel)) {
            return false;
        }
        PreconfiguredDevicesViewModel preconfiguredDevicesViewModel = (PreconfiguredDevicesViewModel) other;
        return j.c(this.deviceContext, preconfiguredDevicesViewModel.deviceContext) && this.viewType == preconfiguredDevicesViewModel.viewType && this.itemCount == preconfiguredDevicesViewModel.itemCount;
    }

    public int hashCode() {
        return (((this.deviceContext.hashCode() * 31) + Integer.hashCode(this.viewType)) * 31) + Integer.hashCode(this.itemCount);
    }

    public String toString() {
        return "PreconfiguredDevicesViewModel(deviceContext=" + this.deviceContext + ", viewType=" + this.viewType + ", itemCount=" + this.itemCount + ')';
    }

    public /* synthetic */ PreconfiguredDevicesViewModel(DeviceContext deviceContext, int i11, int i12, int i13, kotlin.jvm.internal.f fVar) {
        this(deviceContext, i11, (i13 & 4) != 0 ? 1 : i12);
    }
}
