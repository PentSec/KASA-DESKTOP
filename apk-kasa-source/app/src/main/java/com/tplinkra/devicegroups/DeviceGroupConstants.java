package com.tplinkra.devicegroups;

import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.light.AbstractLight;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceGroupConstants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<String, String> f72603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<DeviceCategory, String> f72604b;

    static {
        HashMap map = new HashMap();
        f72603a = map;
        map.put("setRelayState", "traits.devices.OnOff");
        f72603a.put("setYear", "traits.devices.Brightness");
        f72603a.put(AbstractLight.setColor, "traits.devices.ColorSpectrum");
        f72603a.put(AbstractLight.setColorTemperature, "traits.devices.ColorTemperature");
        HashMap map2 = new HashMap();
        f72604b = map2;
        map2.put(DeviceCategory.DEVICE_SMART_PLUG, "IOT.SMARTPLUGSWITCH");
        f72604b.put(DeviceCategory.DEVICE_SWITCH, "IOT.SMARTPLUGSWITCH");
        f72604b.put(DeviceCategory.DEVICE_LIGHT_BULB, "IOT.SMARTBULB");
        f72604b.put(DeviceCategory.DEVICE_SMART_ROUTER, "IOT.ROUTER");
        f72604b.put(DeviceCategory.DEVICE_RANGE_EXTENDER, "IOT.RANGEEXTENDER");
        f72604b.put(DeviceCategory.DEVICE_CAMERA, DeviceRegistry.IOT_CAMERA);
    }
}
