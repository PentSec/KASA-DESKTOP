package com.tplink.iot.view.iotplug.energymonitor.adapter;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.adapter.c, reason: from toString */
/* JADX INFO: compiled from: ConfiguredPlugAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\"\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/adapter/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "b", "Z", "()Z", "c", "(Z)V", "isChecked", "<init>", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ConfiguredPlugItemBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final BaseALIoTDevice device;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isChecked;

    public ConfiguredPlugItemBean(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        this.device = baseALIoTDevice;
        this.isChecked = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final BaseALIoTDevice getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void c(boolean z11) {
        this.isChecked = z11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfiguredPlugItemBean)) {
            return false;
        }
        ConfiguredPlugItemBean configuredPlugItemBean = (ConfiguredPlugItemBean) other;
        return j.c(this.device, configuredPlugItemBean.device) && this.isChecked == configuredPlugItemBean.isChecked;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        BaseALIoTDevice baseALIoTDevice = this.device;
        int iHashCode = (baseALIoTDevice == null ? 0 : baseALIoTDevice.hashCode()) * 31;
        boolean z11 = this.isChecked;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return "ConfiguredPlugItemBean(device=" + this.device + ", isChecked=" + this.isChecked + ')';
    }
}
