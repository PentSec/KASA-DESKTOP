package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.content.res.Resources;
import com.tplink.hellotp.features.device.DeviceSections;
import com.tplink.hellotp.model.DeviceType;
import java.util.HashMap;
import java.util.Map;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PreconfiguredDeviceSections extends DeviceSections {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, Integer> f14767f;

    public PreconfiguredDeviceSections(Resources resources) {
        super(resources);
        this.f14767f = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDeviceSections.1
            {
                String value = DeviceType.SMART_PLUG.getValue();
                int i11 = p.smart_plugs_uppercase;
                put(value, Integer.valueOf(i11));
                put(DeviceType.SMART_PLUG_MINI.getValue(), Integer.valueOf(i11));
                String value2 = DeviceType.SMART_SWITCH.getValue();
                int i12 = p.smart_switches_uppercase;
                put(value2, Integer.valueOf(i12));
                put(DeviceType.SMART_DIMMER.getValue(), Integer.valueOf(i12));
                String value3 = DeviceType.SMART_BULB.getValue();
                int i13 = p.smart_lighting_uppercase;
                put(value3, Integer.valueOf(i13));
                put(DeviceType.IOT_ROUTER_SMART_BULB.getValue(), Integer.valueOf(i13));
                put(DeviceType.RANGE_EXTENDER.getValue(), Integer.valueOf(p.range_extenders_uppercase));
                String value4 = DeviceType.SMART_ROUTER.getValue();
                int i14 = p.hubs_and_routers_uppercase;
                put(value4, Integer.valueOf(i14));
                String value5 = DeviceType.CONTACT_SENSOR.getValue();
                int i15 = p.smart_sensors_uppercase;
                put(value5, Integer.valueOf(i15));
                put(DeviceType.MOTION_SENSOR.getValue(), Integer.valueOf(i15));
                put(DeviceType.DOOR_LOCK.getValue(), Integer.valueOf(i15));
                put(DeviceType.EXTENDER_SMART_PLUG.getValue(), Integer.valueOf(p.wifi_extender_uppercase));
                put(DeviceType.IP_CAMERA.getValue(), Integer.valueOf(p.ip_cameras_uppercase));
                put(DeviceType.HUB.getValue(), Integer.valueOf(i14));
                put(DeviceType.GROUPS.getValue(), Integer.valueOf(p.frustration_free_setup_devices));
                put(DeviceType.GOOGLE_ASSISTANT.getValue(), Integer.valueOf(p.google_seamless_setup_devices));
                put(DeviceType.UNKNOWN.getValue(), 0);
            }
        };
    }

    @Override // com.tplink.hellotp.features.device.DeviceSections
    public Map<String, Integer> g() {
        return this.f14767f;
    }
}
