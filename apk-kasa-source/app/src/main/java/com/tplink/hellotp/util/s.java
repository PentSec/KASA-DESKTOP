package com.tplink.hellotp.util;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: MergeOBModelUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class s {
    public static String a(AddDeviceViewType addDeviceViewType) {
        return addDeviceViewType == null ? "" : c(addDeviceViewType, "") ? DeviceRegistry.SmartPlug.KP125 : d(addDeviceViewType, "") ? DeviceRegistry.SmartPlug.HS200 : e(addDeviceViewType, "") ? DeviceRegistry.SmartPlug.HS220 : "";
    }

    public static String b(com.tplink.hellotp.features.onboarding.b bVar) {
        if (bVar == null) {
            return "";
        }
        AddDeviceViewType addDeviceViewTypeE0 = bVar.e0();
        String model = bVar.getModel();
        return c(addDeviceViewTypeE0, model) ? DeviceRegistry.SmartPlug.EP25 : d(addDeviceViewTypeE0, model) ? DeviceRegistry.SmartPlug.HS200 : e(addDeviceViewTypeE0, model) ? DeviceRegistry.SmartPlug.HS220 : "";
    }

    private static boolean c(AddDeviceViewType addDeviceViewType, String str) {
        return addDeviceViewType != null && AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125 == addDeviceViewType;
    }

    private static boolean d(AddDeviceViewType addDeviceViewType, String str) {
        if (addDeviceViewType == null) {
            return false;
        }
        return AddDeviceViewType.DEVICE_SMART_SWITCH == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_HS200 == addDeviceViewType;
    }

    private static boolean e(AddDeviceViewType addDeviceViewType, String str) {
        return addDeviceViewType != null && AddDeviceViewType.DEVICE_SMART_DIMMER_HS220 == addDeviceViewType;
    }

    public static boolean f(com.tplink.hellotp.features.onboarding.b bVar) {
        if (bVar == null) {
            return false;
        }
        return g(bVar.e0());
    }

    public static boolean g(AddDeviceViewType addDeviceViewType) {
        return addDeviceViewType == AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125 || addDeviceViewType == AddDeviceViewType.DEVICE_SMART_SWITCH || addDeviceViewType == AddDeviceViewType.DEVICE_SMART_DIMMER_HS220;
    }

    public static boolean h(AddDeviceViewType addDeviceViewType) {
        if (addDeviceViewType == null) {
            return false;
        }
        return e(addDeviceViewType, "") || d(addDeviceViewType, "") || c(addDeviceViewType, "");
    }
}
