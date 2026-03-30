package kd0;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwitchWidgetUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\b"}, d2 = {"Lkd0/a;", "", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "a", "<init>", "()V", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f80774a = new a();

    private a() {
    }

    public final List<BaseALIoTDevice> a(List<? extends BaseALIoTDevice> devices) {
        j.h(devices, "devices");
        ArrayList arrayList = new ArrayList();
        int size = devices.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (devices.get(i11).isTapoProtocolSwitch()) {
                Object localIoTDevice = devices.get(i11).getLocalIoTDevice();
                j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
                if (((IoTWiFiSwitchDevice) localIoTDevice).isSupportFan()) {
                    arrayList.add(devices.get(i11));
                }
            }
        }
        return arrayList;
    }
}
