package com.tplink.iot.view.quicksetup.base;

import android.text.TextUtils;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;

/* JADX INFO: compiled from: QuickSetupRemodelDeviceCategoryResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\b\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\t\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000\"\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\"\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010\"\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u001c\u0010\u0010¨\u0006\u001e"}, d2 = {"", Device.DEVICE_MODEL, "", "d", "g", "c", "e", "f", "b", "h", "model", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "a", "", "Ljava/util/List;", "getPlugMiniModels", "()Ljava/util/List;", "PlugMiniModels", "getSwitchModels", "SwitchModels", "getDimmerSwitchModels", "DimmerSwitchModels", "getDimmerFanModels", "DimmerFanModels", "getRemodelHs200Models", "RemodelHs200Models", "getRemodelHs220Models", "RemodelHs220Models", "getTwoOutletPlugModels", "twoOutletPlugModels", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f55553a = r.l(DeviceRegistry.SmartPlug.KP125M, DeviceRegistry.SmartPlug.EP25);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f55554b = q.d(DeviceRegistry.SmartPlug.KS205);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f55555c = q.d(DeviceRegistry.SmartPlug.KS225);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f55556d = q.d(DeviceRegistry.SmartPlug.KS240);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f55557e = q.d(DeviceRegistry.SmartPlug.HS200);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f55558f = q.d(DeviceRegistry.SmartPlug.HS220);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f55559g = q.d(DeviceRegistry.SmartPlug.EP40M);

    public static final AddDeviceViewType a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strH = com.tplink.iot.Utils.iot.r.h(str);
        return d(strH) ? AddDeviceViewType.DEVICE_SMART_PLUG_MINI : g(strH) ? AddDeviceViewType.DEVICE_SMART_SWITCH_KS205 : c(strH) ? AddDeviceViewType.DEVICE_SMART_SWITCH_KS225 : b(strH) ? AddDeviceViewType.DEVICE_SMART_SWITCH_KS240 : e(strH) ? AddDeviceViewType.DEVICE_SMART_SWITCH_HS200 : f(strH) ? AddDeviceViewType.DEVICE_SMART_SWITCH_HS220 : h(strH) ? AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M : AddDeviceViewType.DEVICE_SMART_PLUG_MINI;
    }

    public static final boolean b(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return yc0.c.a(f55556d, str);
    }

    public static final boolean c(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return yc0.c.a(f55555c, str);
    }

    public static final boolean d(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return yc0.c.a(f55553a, str);
    }

    public static final boolean e(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return yc0.c.a(f55557e, str);
    }

    public static final boolean f(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return yc0.c.a(f55558f, str);
    }

    public static final boolean g(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return yc0.c.a(f55554b, str);
    }

    public static final boolean h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return yc0.c.a(f55559g, str);
    }
}
