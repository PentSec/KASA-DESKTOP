package kq;

import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.devicefeature.autodiscovery.model.DiscoveryType;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AutoDiscoveryDeviceBaseItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lkq/d;", "Lkq/a;", "", "a", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "b", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "c", "()Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "provisioneeInfo", "<init>", "(Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeviceProvisioneeInfoResult provisioneeInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(DeviceProvisioneeInfoResult provisioneeInfo) {
        super(DiscoveryType.TSS, null);
        j.h(provisioneeInfo, "provisioneeInfo");
        this.provisioneeInfo = provisioneeInfo;
    }

    @Override // kq.a
    public String a() {
        String deviceId = this.provisioneeInfo.getDeviceId();
        j.g(deviceId, "provisioneeInfo.deviceId");
        return deviceId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DeviceProvisioneeInfoResult getProvisioneeInfo() {
        return this.provisioneeInfo;
    }
}
