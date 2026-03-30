package od;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;

/* JADX INFO: compiled from: TapoAddDeviceViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lod/k;", "Lld/a;", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "", "a", "b", "g", "e", "c", "", "Ljava/lang/String;", "f", "()Ljava/lang/String;", Device.DEVICE_MODEL, "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "d", "()Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "<init>", "(Ljava/lang/String;Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class k implements ld.a<AddDeviceViewType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AddDeviceViewType addDeviceViewType;

    public k(String deviceModel, AddDeviceViewType addDeviceViewType) {
        kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
        kotlin.jvm.internal.j.h(addDeviceViewType, "addDeviceViewType");
        this.deviceModel = deviceModel;
        this.addDeviceViewType = addDeviceViewType;
    }

    @Override // ld.a
    public int a() {
        return this.addDeviceViewType.getPrimaryImageResId();
    }

    @Override // ld.a
    public int b() {
        return 0;
    }

    @Override // ld.a
    public int c() {
        return j.INSTANCE.e();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final AddDeviceViewType getAddDeviceViewType() {
        return this.addDeviceViewType;
    }

    @Override // ld.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AddDeviceViewType getData() {
        return this.addDeviceViewType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public int g() {
        return u7.h.ic_add_device_arrow;
    }
}
