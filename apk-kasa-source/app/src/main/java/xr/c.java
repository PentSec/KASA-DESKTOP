package xr;

import android.content.Context;
import com.tplink.iot.kasaapprating.tracking.Event;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: EventTrackingConditionManager.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f92898b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f92899a;

    protected c(Context context) {
        this.f92899a = context;
    }

    private boolean a() {
        try {
            for (BaseALIoTDevice baseALIoTDevice : ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).Q0().getValue()) {
                if (baseALIoTDevice != null && baseALIoTDevice.getDeviceState() == EnumIoTDeviceState.ONLINE) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean b() {
        Long l11 = (Long) b.d(this.f92899a, Event.DEVICE_INSTALL_DATE_EVENT.getTrackingKey());
        if (l11 == null || l11.longValue() <= 0) {
            return false;
        }
        return d.a(l11.longValue(), 3);
    }

    void c(boolean z11) {
        f92898b = z11;
    }

    boolean d() {
        return b() && a() && f92898b;
    }
}
