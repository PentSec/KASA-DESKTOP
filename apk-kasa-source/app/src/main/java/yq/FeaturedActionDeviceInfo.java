package yq;

import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: yq.c, reason: from toString */
/* JADX INFO: compiled from: FeaturedActionDeviceInfo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lyq/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "b", "Z", "c", "()Z", "setSupport", "(Z)V", "isSupport", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "getFirmware", "()Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "d", "(Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;)V", "firmware", "isNeedToUpgrade", "<init>", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;ZLcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class FeaturedActionDeviceInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final BaseALIoTDevice device;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isSupport;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private ThingFirmware firmware;

    public FeaturedActionDeviceInfo(BaseALIoTDevice device, boolean z11, ThingFirmware thingFirmware) {
        j.h(device, "device");
        this.device = device;
        this.isSupport = z11;
        this.firmware = thingFirmware;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final BaseALIoTDevice getDevice() {
        return this.device;
    }

    public final boolean b() {
        ThingFirmware thingFirmware = this.firmware;
        return thingFirmware != null && thingFirmware.isNeedToUpgrade();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsSupport() {
        return this.isSupport;
    }

    public final void d(ThingFirmware thingFirmware) {
        this.firmware = thingFirmware;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedActionDeviceInfo)) {
            return false;
        }
        FeaturedActionDeviceInfo featuredActionDeviceInfo = (FeaturedActionDeviceInfo) other;
        return j.c(this.device, featuredActionDeviceInfo.device) && this.isSupport == featuredActionDeviceInfo.isSupport && j.c(this.firmware, featuredActionDeviceInfo.firmware);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.device.hashCode() * 31;
        boolean z11 = this.isSupport;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode + r12) * 31;
        ThingFirmware thingFirmware = this.firmware;
        return i11 + (thingFirmware == null ? 0 : thingFirmware.hashCode());
    }

    public String toString() {
        return "FeaturedActionDeviceInfo(device=" + this.device + ", isSupport=" + this.isSupport + ", firmware=" + this.firmware + ')';
    }

    public /* synthetic */ FeaturedActionDeviceInfo(BaseALIoTDevice baseALIoTDevice, boolean z11, ThingFirmware thingFirmware, int i11, f fVar) {
        this(baseALIoTDevice, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : thingFirmware);
    }
}
