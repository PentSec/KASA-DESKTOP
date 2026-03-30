package fl;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.wireinguide.DefaultWireInGuideFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchWireInGuideFragment;
import hl.b;
import hl.d;
import qi.c;

/* JADX INFO: compiled from: WireInGuideFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: fl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WireInGuideFactory.java */
    static /* synthetic */ class C0488a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76065a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f76065a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76065a[AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76065a[AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76065a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76065a[AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76065a[AddDeviceViewType.DEVICE_SMART_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f76065a[AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f76065a[AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f76065a[AddDeviceViewType.DEVICE_CAMERA_DOORBELL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f76065a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Nullable
    public static c a(AddDeviceViewType addDeviceViewType, boolean z11) {
        switch (C0488a.f76065a[addDeviceViewType.ordinal()]) {
            case 2:
                return new b();
            case 3:
                return new hl.a();
            case 4:
                return new hl.c();
            case 5:
                return new il.a();
            case 6:
                return new jl.b();
            case 7:
                return new jl.a();
            case 8:
                return new kl.a();
            case 9:
                return new gl.a(z11);
            case 10:
                return new d();
            default:
                return null;
        }
    }

    @Nullable
    public static Fragment b(AddDeviceViewType addDeviceViewType) {
        return C0488a.f76065a[addDeviceViewType.ordinal()] != 1 ? DefaultWireInGuideFragment.Wd(addDeviceViewType) : ThreeWaySwitchWireInGuideFragment.de(addDeviceViewType);
    }

    public static Fragment c(AddDeviceViewType addDeviceViewType, boolean z11) {
        return DefaultWireInGuideFragment.ce(addDeviceViewType, z11);
    }
}
