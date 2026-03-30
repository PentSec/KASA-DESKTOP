package gk;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import ik.b;
import ik.c;

/* JADX INFO: compiled from: PlacementTutorialFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: gk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PlacementTutorialFactory.java */
    static /* synthetic */ class C0505a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76683a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f76683a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76683a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76683a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76683a[AddDeviceViewType.DEVICE_LIGHT_STRIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76683a[AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76683a[AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static ih.a a(AddDeviceViewType addDeviceViewType) {
        switch (C0505a.f76683a[addDeviceViewType.ordinal()]) {
            case 1:
                return new ik.a();
            case 2:
                return new c();
            case 3:
                return new b();
            case 4:
            case 5:
            case 6:
                return new hk.a();
            default:
                return null;
        }
    }
}
