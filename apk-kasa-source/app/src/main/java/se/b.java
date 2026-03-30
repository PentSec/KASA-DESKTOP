package se;

import android.util.Log;
import com.tplink.common.i;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.common.DeviceState;

/* JADX INFO: compiled from: DeviceEncryptionHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88906a = "b";

    private static void a(Device device) {
        DeviceState deviceStateData = device.getDeviceStateData();
        if (deviceStateData != null) {
            deviceStateData.setLatitude(null);
            deviceStateData.setLongitude(null);
            device.setDeviceState(deviceStateData);
        }
    }

    public static void b(Device device, Crypto crypto) {
        d(device, crypto);
        f(device, crypto);
        c(device, crypto);
    }

    private static void c(Device device, Crypto crypto) {
        if (i.i(device.getIpAddress())) {
            return;
        }
        device.setIpAddress(e(device.getIpAddress(), crypto));
    }

    private static void d(Device device, Crypto crypto) {
        if (i.i(device.getPassword())) {
            return;
        }
        device.setPassword(e(device.getPassword(), crypto));
    }

    private static String e(String str, Crypto crypto) {
        try {
            return crypto.a(str);
        } catch (Exception e11) {
            Log.e(f88906a, "Can not decrypt string ", e11);
            return "";
        }
    }

    private static void f(Device device, Crypto crypto) {
        if (i.i(device.getUsername())) {
            return;
        }
        device.setUsername(e(device.getUsername(), crypto));
    }

    public static void g(Device device, Crypto crypto) {
        i(device, crypto);
        k(device, crypto);
        h(device, crypto);
        a(device);
    }

    private static void h(Device device, Crypto crypto) {
        if (i.i(device.getIpAddress())) {
            return;
        }
        device.setIpAddress(j(device.getIpAddress(), crypto));
    }

    private static void i(Device device, Crypto crypto) {
        if (i.i(device.getPassword())) {
            return;
        }
        device.setPassword(j(device.getPassword(), crypto));
    }

    private static String j(String str, Crypto crypto) {
        try {
            return crypto.b(str);
        } catch (Exception e11) {
            Log.e(f88906a, "Can not encrypt string ", e11);
            return "";
        }
    }

    private static void k(Device device, Crypto crypto) {
        if (i.i(device.getUsername())) {
            return;
        }
        device.setUsername(j(device.getUsername(), crypto));
    }
}
