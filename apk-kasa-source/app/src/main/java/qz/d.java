package qz;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007\u001a$\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u001a\u0014\u0010\n\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b\u001a\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0002\u001a\u001a\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u001a\u001c\u0010\u0010\u001a\u00020\u00052\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002\u001a\u0014\u0010\u0011\u001a\u00020\u00052\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0000\u001a\u0006\u0010\u0015\u001a\u00020\u0005\u001a\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0006\u0010\u0017\u001a\u00020\u0005\u001a\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0000\" \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, d2 = {"", FirebaseAnalytics.Param.METHOD, "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "deviceContext", "extraMsg", "Lpf0/j;", "f", "", "throwable", "d", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "i", "a", "h", "n", "o", "deviceIdMD5", "Lqz/c;", "c", "j", "k", "l", DefaultStatesBean.KEY_STATE, "m", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "mDeviceOfflineReasonMap", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, c> f87395a = new ConcurrentHashMap<>();

    private static final String a(BaseALIoTDevice baseALIoTDevice) {
        return "    DeviceName=" + baseALIoTDevice.getDeviceName() + ", \n    DeviceId=" + baseALIoTDevice.getDeviceId() + ", \n    DeviceType=" + baseALIoTDevice.getDeviceType() + ", DeviceModel=" + baseALIoTDevice.getDeviceModel() + ", isDataFromThing=" + baseALIoTDevice.isDataFromThing() + "\n    isSupportKeepAlive=" + baseALIoTDevice.isSupportKeepAliveTTL() + ", cloudTTL=" + baseALIoTDevice.getCloudTTL();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.String b(com.tplink.libbasenetwork.base.TPBaseDeviceContext<?> r6) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qz.d.b(com.tplink.libbasenetwork.base.TPBaseDeviceContext):java.lang.String");
    }

    public static final c c(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        return f87395a.get(deviceIdMD5);
    }

    public static final void d(String method, Throwable throwable, TPBaseDeviceContext<?> tPBaseDeviceContext) {
        j.h(method, "method");
        j.h(throwable, "throwable");
        if (tPBaseDeviceContext == null) {
            return;
        }
        qb0.a.g("DeviceStateRefreshLog", throwable, "log Device Offline: DeviceId=[" + tPBaseDeviceContext.getDeviceId() + "] method=" + method + "\nDeviceInfo: {\n" + b(tPBaseDeviceContext) + "\n}\n", new Object[0]);
        n(tPBaseDeviceContext, throwable);
    }

    public static final void e(String method, TPBaseDeviceContext<?> deviceContext) {
        j.h(method, "method");
        j.h(deviceContext, "deviceContext");
        g(method, deviceContext, null, 4, null);
    }

    public static final void f(String method, TPBaseDeviceContext<?> deviceContext, String str) {
        j.h(method, "method");
        j.h(deviceContext, "deviceContext");
        qb0.a.d("DeviceStateRefreshLog", "log Device Online: DeviceId=[" + deviceContext.getDeviceId() + "] method=" + method + "\nDeviceInfo: {\n" + b(deviceContext) + "\n}\nOnline Extra Message: " + str + '\n');
        o(deviceContext);
    }

    public static /* synthetic */ void g(String str, TPBaseDeviceContext tPBaseDeviceContext, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        f(str, tPBaseDeviceContext, str2);
    }

    public static final void h(String method, TPBaseDeviceContext<?> deviceContext) {
        j.h(method, "method");
        j.h(deviceContext, "deviceContext");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("logDeviceReduceCloudTTL: DeviceId=[");
        sb2.append(deviceContext.getDeviceId());
        sb2.append("] CloudTTL=");
        BaseALIoTDevice ioTDevice = deviceContext.getIoTDevice();
        sb2.append(ioTDevice != null ? Integer.valueOf(ioTDevice.getCloudTTL()) : null);
        sb2.append(" method=");
        sb2.append(method);
        qb0.a.d("DeviceStateRefreshLog", sb2.toString());
    }

    public static final void i(String method, BaseALIoTDevice baseALIoTDevice) {
        j.h(method, "method");
        j.h(baseALIoTDevice, "baseALIoTDevice");
        qb0.a.d("DeviceStateRefreshLog", "logDeviceState: DeviceState=" + baseALIoTDevice.getDeviceState() + " DeviceId=[" + baseALIoTDevice.getDeviceId() + "](LogState) method=" + method + "\nDeviceInfo: {\n" + a(baseALIoTDevice) + "\n}\n");
    }

    public static final void j() {
        qb0.a.d("DeviceStateRefreshLog", "logHomeRefreshByUser");
    }

    public static final void k(String method) {
        j.h(method, "method");
        qb0.a.d("DeviceStateRefreshLog", "logHomeRefreshMethodEntrance: method=" + method);
    }

    public static final void l() {
        qb0.a.d("DeviceStateRefreshLog", "logRobotRefreshInfoByUser");
    }

    public static final void m(String state) {
        j.h(state, "state");
        qb0.a.d("DeviceStateRefreshLog", "logRobotRefreshInfoWhenPageStateChanged state=" + state);
    }

    private static final void n(TPBaseDeviceContext<?> tPBaseDeviceContext, Throwable th2) {
        String deviceIdMD5 = tPBaseDeviceContext.getDeviceIdMD5();
        if (deviceIdMD5 != null) {
            f87395a.put(deviceIdMD5, new c(th2));
        }
    }

    private static final void o(TPBaseDeviceContext<?> tPBaseDeviceContext) {
        String deviceIdMD5 = tPBaseDeviceContext.getDeviceIdMD5();
        if (deviceIdMD5 != null) {
            f87395a.remove(deviceIdMD5);
        }
    }
}
