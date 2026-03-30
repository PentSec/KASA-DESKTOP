package wj;

import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.CameraPhysicalInstallationFragment;
import com.tplink.hellotp.features.onboarding.physicalinstallation.light.lightstrip.LightStripPhysicalInstallationFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: PhysicallInstallationFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: wj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PhysicallInstallationFactory.java */
    static /* synthetic */ class C0790a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f92176b;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f92176b = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_LIGHT_STRIP_EXTENSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[DeviceType.values().length];
            f92175a = iArr2;
            try {
                iArr2[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92175a[DeviceType.SMART_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static Fragment a(AddDeviceViewType addDeviceViewType, boolean z11) {
        if (C0790a.f92176b[addDeviceViewType.ordinal()] != 1) {
            return null;
        }
        return LightStripPhysicalInstallationFragment.je(z11, addDeviceViewType);
    }

    public static Fragment b(DeviceContext deviceContext, boolean z11) {
        int i11 = C0790a.f92175a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        if (i11 == 1) {
            return CameraPhysicalInstallationFragment.fe(deviceContext.getDeviceId(), z11);
        }
        if (i11 != 2) {
            return null;
        }
        return LightStripPhysicalInstallationFragment.fe(deviceContext.getDeviceId(), z11);
    }
}
