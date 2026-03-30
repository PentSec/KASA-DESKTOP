package com.tplink.hellotp.features.device.compatibility.light;

import com.tplink.hellotp.features.device.region.DeviceRegionResolver;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import java.util.HashSet;
import java.util.Set;
import nb.a;
import nb.c;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbUICompatibility implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f12708a = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.compatibility.light.SmartBulbUICompatibility.1
        {
            add(DeviceRegistry.Light.LB130);
            add(DeviceRegistry.Light.LB120);
            add(DeviceRegistry.Light.LB230);
            add(DeviceRegistry.Light.KL120);
            add(DeviceRegistry.Light.KL125);
            add(DeviceRegistry.Light.KL130);
            add(DeviceRegistry.Light.KL135);
            add(DeviceRegistry.Light.KL130B);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f12709b = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.compatibility.light.SmartBulbUICompatibility.2
        {
            add(DeviceRegistry.Light.KL120);
        }
    };

    private boolean b(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (DeviceType.SMART_BULB.equals(deviceTypeFrom) || DeviceType.IOT_ROUTER_SMART_BULB.equals(deviceTypeFrom)) {
            return f12708a.contains(DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        }
        return false;
    }

    private boolean c(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (DeviceType.SMART_BULB.equals(deviceTypeFrom) || DeviceType.IOT_ROUTER_SMART_BULB.equals(deviceTypeFrom)) {
            return f12709b.contains(DiscoveryUtils.a(deviceContext.getDeviceModel(), deviceContext.getHardwareVersion())) && DeviceRegionResolver.isRegionMatch(deviceContext, "US");
        }
        return false;
    }

    private boolean d(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (!(DeviceType.SMART_BULB.equals(deviceTypeFrom) || DeviceType.IOT_ROUTER_SMART_BULB.equals(deviceTypeFrom))) {
            return false;
        }
        if (DeviceRegistry.Light.LB130.equalsIgnoreCase(DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()))) {
            return c.b(deviceContext, "1.5.3");
        }
        return true;
    }

    @Override // nb.a
    public boolean a(DeviceContext deviceContext, String str) {
        if (deviceContext == null) {
            return false;
        }
        if ("SUPPORTS_NEW_UI".equalsIgnoreCase(str)) {
            return d(deviceContext);
        }
        if ("SUPPORTS_AUTO_WHITE_MODE".equalsIgnoreCase(str)) {
            return b(deviceContext);
        }
        if ("SUPPORTS_EFFICIENT_WHITE_LIGHT_ONLY".equalsIgnoreCase(str)) {
            return c(deviceContext);
        }
        return false;
    }
}
