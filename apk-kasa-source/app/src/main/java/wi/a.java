package wi;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import ih.b;
import xi.e;
import xi.g;
import xi.h;
import xi.i;
import xi.j;
import xi.k;
import xi.l;
import yi.c;
import yi.d;

/* JADX INFO: compiled from: OnboardingDeviceFeatureTutorialFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: wi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OnboardingDeviceFeatureTutorialFactory.java */
    static /* synthetic */ class C0789a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92158a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f92158a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92158a[AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_IP_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_SPOT_CAMERA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_SMART_POWER_STRIP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_LIGHT_STRIP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f92158a[AddDeviceViewType.DEVICE_CAMERA_DOORBELL.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    @Nullable
    public static b a(AddDeviceViewType addDeviceViewType, @Nullable DeviceContext deviceContext) {
        if (addDeviceViewType == null || deviceContext == null) {
            return null;
        }
        String model = deviceContext.getModel();
        if (model != null) {
            if (DeviceRegistry.IPCamera.KC115.equalsIgnoreCase(model) || DeviceRegistry.IPCamera.KC410S.equalsIgnoreCase(model) || DeviceRegistry.IPCamera.KC411S.equalsIgnoreCase(model) || DeviceRegistry.IPCamera.EC70.equalsIgnoreCase(model) || DeviceRegistry.IPCamera.EC71.equalsIgnoreCase(model)) {
                return new l(deviceContext);
            }
            if (DeviceRegistry.IPCamera.KC105.equalsIgnoreCase(model) || DeviceRegistry.IPCamera.KC400.equalsIgnoreCase(model) || DeviceRegistry.IPCamera.KC401.equalsIgnoreCase(model) || DeviceRegistry.IPCamera.EC60.equalsIgnoreCase(model)) {
                return new j(deviceContext);
            }
            if (DeviceRegistry.IPCamera.KC420WS.equalsIgnoreCase(model)) {
                return new h(deviceContext);
            }
        }
        switch (C0789a.f92158a[addDeviceViewType.ordinal()]) {
            case 1:
                return new yi.b();
            case 2:
                return new yi.a();
            case 3:
                return new c();
            case 4:
                return new d();
            case 5:
                return new xi.b(deviceContext);
            case 6:
                return new g(deviceContext);
            case 7:
                return new h(deviceContext);
            case 8:
                return new i(deviceContext);
            case 9:
                return new cj.d();
            case 10:
                return b(deviceContext);
            case 11:
                return new aj.a();
            case 12:
                return new cj.b(model);
            case 13:
                return new cj.c();
            case 14:
                return new cj.a();
            case 15:
                return new xi.c(deviceContext);
            case 16:
                return new xi.d(deviceContext);
            case 17:
                return new k(deviceContext);
            case 18:
            case 19:
                return new zi.b(model);
            case 20:
                return new zi.a();
            case 21:
                return new e(deviceContext);
            default:
                return null;
        }
    }

    private static b b(@Nullable DeviceContext deviceContext) {
        return (deviceContext == null || !DeviceRegistry.SmartPlug.KP303.equals(deviceContext.getModel())) ? new bj.a() : new bj.b();
    }
}
