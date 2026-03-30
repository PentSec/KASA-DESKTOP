package qs;

import android.text.TextUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import s7.b;
import yc0.c;

/* JADX INFO: compiled from: SwitchStripUtilsKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\u0014\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0012¨\u0006\u0017"}, d2 = {"Lqs/a;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "g", "", "deviceId", "h", "deviceIdMd5", "i", "", "b", "f", "e", "c", "", "d", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumOverheatStatus;", "status", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f87274a = new a();

    private a() {
    }

    public final boolean a(BaseALIoTDevice baseALIoTDevice, EnumOverheatStatus status) {
        j.h(status, "status");
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice)) {
            return false;
        }
        Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
        j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
        return TextUtils.equals(((IoTWiFiSwitchDevice) localIoTDevice).getOverheatStatus(), status.getValue());
    }

    public final List<String> b(String deviceId) {
        String strH = ac0.a.h(deviceId);
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class);
        BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(strH);
        if (baseALIoTDeviceS1 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String originalDeviceId = baseALIoTDeviceS1.getOriginalDeviceId();
        for (BaseALIoTDevice baseALIoTDevice : tPIoTClientManager.v1()) {
            if (TextUtils.equals(originalDeviceId, baseALIoTDevice.getOriginalDeviceId())) {
                String deviceId2 = baseALIoTDevice.getDeviceId();
                j.g(deviceId2, "device.deviceId");
                arrayList.add(deviceId2);
            }
        }
        return arrayList;
    }

    public final List<BaseALIoTDevice> c(String deviceIdMd5) {
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice device : ((TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class)).v1()) {
            if (TextUtils.equals(deviceIdMd5, device.getOriginalDeviceIdMD5())) {
                j.g(device, "device");
                arrayList.add(device);
            }
        }
        return arrayList;
    }

    public final int d(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice)) {
            return -1;
        }
        try {
            return Integer.parseInt(String.valueOf(baseALIoTDevice.getDeviceId().charAt(baseALIoTDevice.getDeviceId().length() - 1))) + 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public final String e(String deviceIdMd5) {
        for (BaseALIoTDevice baseALIoTDevice : ((TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class)).v1()) {
            if (TextUtils.equals(deviceIdMd5, baseALIoTDevice.getOriginalDeviceIdMD5()) && so.b.a(baseALIoTDevice, EnumIoTComponent.DIMMER_CALIBRATION)) {
                return baseALIoTDevice.getDeviceIdMD5();
            }
        }
        return null;
    }

    public final String f(String deviceIdMd5) {
        for (BaseALIoTDevice baseALIoTDevice : ((TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class)).v1()) {
            if (TextUtils.equals(deviceIdMd5, baseALIoTDevice.getOriginalDeviceIdMD5()) && so.b.a(baseALIoTDevice, EnumIoTComponent.FAN_CONTROL)) {
                return baseALIoTDevice.getDeviceIdMD5();
            }
        }
        return null;
    }

    public final boolean g(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return c.z(baseALIoTDevice.getDeviceModel());
    }

    public final boolean h(String deviceId) {
        return g(TPIoTClientManager.W0(ac0.a.h(deviceId)));
    }

    public final boolean i(String deviceIdMd5) {
        return g(deviceIdMd5 != null ? TPIoTClientManager.W0(deviceIdMd5) : null);
    }
}
