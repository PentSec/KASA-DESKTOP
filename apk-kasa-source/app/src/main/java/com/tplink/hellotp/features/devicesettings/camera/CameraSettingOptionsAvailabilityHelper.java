package com.tplink.hellotp.features.devicesettings.camera;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class CameraSettingOptionsAvailabilityHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ArrayList<String> f15899a = new ArrayList<String>() { // from class: com.tplink.hellotp.features.devicesettings.camera.CameraSettingOptionsAvailabilityHelper.1
        {
            add(DeviceRegistry.IPCamera.KC200);
            add(DeviceRegistry.IPCamera.KC420WS);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f15900b = new HashSet<String>() { // from class: com.tplink.hellotp.features.devicesettings.camera.CameraSettingOptionsAvailabilityHelper.2
        {
            add(DeviceRegistry.IPCamera.KC200);
            add(DeviceRegistry.IPCamera.KC420WS);
            add(DeviceRegistry.IPCamera.KC120);
            add(DeviceRegistry.IPCamera.KC125);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f15901c = new HashSet<String>() { // from class: com.tplink.hellotp.features.devicesettings.camera.CameraSettingOptionsAvailabilityHelper.3
        {
            add(DeviceRegistry.IPCamera.KD110);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<String> f15902d = new HashSet<String>() { // from class: com.tplink.hellotp.features.devicesettings.camera.CameraSettingOptionsAvailabilityHelper.4
        {
            add(DeviceRegistry.IPCamera.KD110);
        }
    };

    public static boolean a(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return td0.b.m(deviceContext, "traits.devices.MotionTracking");
    }

    public static boolean b(String str) {
        if (str == null) {
            return false;
        }
        return f15899a.contains(str);
    }

    public static boolean c(String str) {
        if (str == null) {
            return false;
        }
        return f15900b.contains(str);
    }

    public static boolean d(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return td0.b.m(deviceContext, "traits.devices.PatrolMode");
    }

    public static boolean e(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.Siren");
    }

    public static boolean f(String str) {
        return !f15902d.contains(str);
    }

    public static boolean g(x7.i iVar, DeviceContext deviceContext) {
        return ((com.tplink.hellotp.features.kasacare.b) iVar.h().get(com.tplink.hellotp.features.kasacare.b.class)).a(deviceContext);
    }
}
