package com.tplink.hellotp.features.device;

import androidx.annotation.Nullable;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DeviceDisplayRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map<String, C0246b> f12601a = new HashMap();

    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class a extends C0246b {
        public a() {
            this.f12602a.add("traits.devices.CameraSpectrum");
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class C0246b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected List<String> f12602a = new ArrayList();

        public List<String> a() {
            return this.f12602a;
        }
    }

    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class c extends C0246b {
        public c() {
            this.f12602a.add("traits.devices.Siren");
        }
    }

    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class d extends e {
        public d() {
            this.f12602a.add("traits.devices.ColorTemperature");
            this.f12602a.add("traits.devices.ColorSpectrum");
        }
    }

    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class e extends C0246b {
        public e() {
            this.f12602a.add("traits.devices.Brightness");
        }
    }

    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class f extends e {
        public f() {
            this.f12602a.add("traits.devices.ColorTemperature");
        }
    }

    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class g extends h {
        public g() {
            this.f12602a.add("traits.devices.Brightness");
        }
    }

    /* JADX INFO: compiled from: DeviceDisplayRegistry.java */
    public static class h extends C0246b {
        public h() {
            this.f12602a.add("traits.devices.OnOff");
        }
    }

    private boolean b(DeviceContext deviceContext, String str) {
        C0246b c0246b = this.f12601a.get(str);
        if (c0246b == null) {
            return false;
        }
        return td0.b.l(deviceContext, c0246b.a());
    }

    @Nullable
    public C0246b a(DeviceContext deviceContext) {
        String strValue = deviceContext.getDeviceCategory() != null ? deviceContext.getDeviceCategory().value() : "";
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (DeviceType.SMART_BULB.equals(deviceTypeFrom)) {
            DeviceCategory deviceCategory = DeviceCategory.DEVICE_COLORED_DIMMABLE_LIGHT;
            if (b(deviceContext, deviceCategory.value())) {
                return this.f12601a.get(deviceCategory.value());
            }
            DeviceCategory deviceCategory2 = DeviceCategory.DEVICE_TUNABLE_WHITE_LIGHT;
            if (b(deviceContext, deviceCategory2.value())) {
                return this.f12601a.get(deviceCategory2.value());
            }
            DeviceCategory deviceCategory3 = DeviceCategory.DEVICE_LIGHT_BULB;
            if (b(deviceContext, deviceCategory3.value())) {
                return this.f12601a.get(deviceCategory3.value());
            }
        } else {
            if (DeviceType.IOT_ROUTER_SMART_BULB.equals(deviceTypeFrom)) {
                return this.f12601a.get(DeviceCategory.DEVICE_LIGHT_BULB.value());
            }
            if (DeviceType.IP_CAMERA.equals(deviceTypeFrom)) {
                DeviceCategory deviceCategory4 = DeviceCategory.DEVICE_OUTDOOR_CAMERA;
                if (b(deviceContext, deviceCategory4.value())) {
                    return this.f12601a.get(deviceCategory4.value());
                }
                DeviceCategory deviceCategory5 = DeviceCategory.DEVICE_CAMERA;
                if (b(deviceContext, deviceCategory5.value())) {
                    return this.f12601a.get(deviceCategory5.value());
                }
            }
        }
        return this.f12601a.get(strValue);
    }

    public void c() {
        this.f12601a.put(DeviceCategory.DEVICE_SMART_PLUG.value(), new h());
        this.f12601a.put(DeviceCategory.DEVICE_DIMMABLE_LIGHT.value(), new e());
        this.f12601a.put(DeviceCategory.DEVICE_TUNABLE_WHITE_LIGHT.value(), new f());
        this.f12601a.put(DeviceCategory.DEVICE_COLORED_DIMMABLE_LIGHT.value(), new d());
        this.f12601a.put(DeviceCategory.DEVICE_SWITCH.value(), new h());
        this.f12601a.put(DeviceCategory.DEVICE_LIGHT_BULB.value(), new e());
        this.f12601a.put(DeviceCategory.DEVICE_DIMMER_SWITCH.value(), new g());
        this.f12601a.put(DeviceCategory.DEVICE_OUTDOOR_CAMERA.value(), new c());
        this.f12601a.put(DeviceCategory.DEVICE_CAMERA.value(), new a());
    }
}
