package com.tplink.hellotp.features.setup.installguide;

import android.text.TextUtils;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideFragmentResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f20657a = new HashSet<String>() { // from class: com.tplink.hellotp.features.setup.installguide.InstallGuideFragmentResolver.1
        {
            add(DeviceRegistry.Sensor.MS100);
            add(DeviceRegistry.Sensor.CS100);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20658a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f20658a = iArr;
            try {
                iArr[DeviceType.SMART_ROUTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20658a[DeviceType.DOOR_LOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20658a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20658a[DeviceType.IP_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20658a[DeviceType.CONTACT_SENSOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20658a[DeviceType.MOTION_SENSOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static AbstractInstallGuideFragment a(DeviceType deviceType) {
        int i11 = a.f20658a[deviceType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new InstallGuideFragment() : new KCInstallGuideFragment() : new SmartREInstallGuideFragment() : new DoorLockInstallGuideFragment() : new SRInstallGuideFragment();
    }

    public static AbstractInstallGuideFragment b(DeviceType deviceType, String str) {
        if (TextUtils.isEmpty(str)) {
            return a(deviceType);
        }
        int i11 = a.f20658a[deviceType.ordinal()];
        return (i11 == 5 || i11 == 6) ? f20657a.contains(str) ? MS100AndCS100InstallGuideFragment.Ld(deviceType, str) : a(deviceType) : a(deviceType);
    }
}
