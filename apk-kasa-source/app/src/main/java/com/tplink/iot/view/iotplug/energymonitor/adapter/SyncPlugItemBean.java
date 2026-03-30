package com.tplink.iot.view.iotplug.energymonitor.adapter;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.adapter.d, reason: from toString */
/* JADX INFO: compiled from: SyncToOthersAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\nB!\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u000e\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/adapter/d;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "b", "Z", "c", "()Z", "d", "(Z)V", "isChecked", "I", "()I", "e", "(I)V", "status", "<init>", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;ZI)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class SyncPlugItemBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final BaseALIoTDevice device;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isChecked;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int status;

    public SyncPlugItemBean(BaseALIoTDevice device, boolean z11, int i11) {
        j.h(device, "device");
        this.device = device;
        this.isChecked = z11;
        this.status = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final BaseALIoTDevice getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void d(boolean z11) {
        this.isChecked = z11;
    }

    public final void e(int i11) {
        this.status = i11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncPlugItemBean)) {
            return false;
        }
        SyncPlugItemBean syncPlugItemBean = (SyncPlugItemBean) other;
        return j.c(this.device, syncPlugItemBean.device) && this.isChecked == syncPlugItemBean.isChecked && this.status == syncPlugItemBean.status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = this.device.hashCode() * 31;
        boolean z11 = this.isChecked;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((iHashCode + r12) * 31) + Integer.hashCode(this.status);
    }

    public String toString() {
        return "SyncPlugItemBean(device=" + this.device + ", isChecked=" + this.isChecked + ", status=" + this.status + ')';
    }

    public /* synthetic */ SyncPlugItemBean(BaseALIoTDevice baseALIoTDevice, boolean z11, int i11, int i12, f fVar) {
        this(baseALIoTDevice, z11, (i12 & 4) != 0 ? 3 : i11);
    }
}
