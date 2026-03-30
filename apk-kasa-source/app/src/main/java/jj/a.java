package jj;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.installguide.DefaultInstallGuideFragment;
import kj.i;
import kj.j;
import lj.d;
import qj.e;
import qj.f;

/* JADX INFO: compiled from: InstallGuideFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: jj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InstallGuideFactory.java */
    static /* synthetic */ class C0565a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f80170a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f80170a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_IP_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_CAMERA_DOORBELL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SPOT_CAMERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_POWER_STRIP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_PLUG_MINI.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_SWITCH.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_PLUG.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_BULB.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_CAMERA_HUB.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_LIGHT_STRIP.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_LIGHT_STRIP_EXTENSION.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f80170a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f80170a[AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f80170a[AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
        }
    }

    @Nullable
    public static Fragment a(AddDeviceViewType addDeviceViewType) {
        int i11 = C0565a.f80170a[addDeviceViewType.ordinal()];
        return DefaultInstallGuideFragment.fe(addDeviceViewType);
    }

    @Nullable
    public static qi.c b(AddDeviceViewType addDeviceViewType) {
        switch (C0565a.f80170a[addDeviceViewType.ordinal()]) {
            case 1:
                return new lj.c();
            case 2:
                return new d();
            case 3:
                return new kj.a();
            case 4:
                return new kj.c();
            case 5:
                return new kj.d();
            case 6:
                return new kj.b();
            case 7:
                return new i();
            case 8:
                return new j();
            case 9:
                return new f();
            case 10:
                return new nj.a();
            case 11:
                return new pj.a();
            case 12:
            case 13:
                return new qj.b(addDeviceViewType);
            case 14:
                return new qj.a(addDeviceViewType);
            case 15:
                return new e();
            case 16:
                return new qj.d();
            case 17:
                return new rj.b();
            case 18:
                return new rj.c();
            case 19:
                return new rj.d();
            case 20:
                return new qj.c();
            case 21:
            case 22:
            case 23:
                return new oj.d(addDeviceViewType);
            case 24:
                return new oj.c();
            case 25:
                return new mj.c();
            case 26:
                return new com.tplink.hellotp.features.onboarding.installguide.hubdevice.a();
            case 27:
                return new mj.a(addDeviceViewType);
            case 28:
                return new mj.b(addDeviceViewType);
            case 29:
                return new oj.b();
            case 30:
            case 31:
                return new oj.a();
            case 32:
                return new fk.a(null, false, addDeviceViewType);
            case 33:
                return new lj.e();
            case 34:
                return new rj.a();
            case 35:
                return new lj.b();
            default:
                return null;
        }
    }
}
