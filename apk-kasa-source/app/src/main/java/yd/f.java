package yd;

import android.content.Context;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.p;

/* JADX INFO: compiled from: FirmwareUpdateTagResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: compiled from: FirmwareUpdateTagResolver.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93261a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f93261a = iArr;
            try {
                iArr[DeviceType.SMART_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93261a[DeviceType.SMART_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93261a[DeviceType.SMART_PLUG_MINI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93261a[DeviceType.SMART_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93261a[DeviceType.SMART_DIMMER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93261a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93261a[DeviceType.IP_CAMERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93261a[DeviceType.HUB.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93261a[DeviceType.SMART_ROUTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static int a(String str) {
        str.hashCode();
        switch (str) {
            case "Cameras":
                return p.ip_camera;
            case "Wifi Extender+":
                return p.wifi_extender;
            case "IOT.HUB":
                return p.kasa_hub;
            case "Smart Routers":
                return p.smart_routers;
            case "Smart Bulbs":
                return p.smart_lighting;
            case "Smart Plugs":
                return p.smart_plugs;
            case "Smart Switches":
                return p.smart_switches;
            default:
                return 0;
        }
    }

    public static String b(DeviceContext deviceContext) {
        switch (a.f93261a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()]) {
            case 1:
                return "Smart Bulbs";
            case 2:
            case 3:
                return "Smart Plugs";
            case 4:
            case 5:
                return "Smart Switches";
            case 6:
                return "Wifi Extender+";
            case 7:
                return "Cameras";
            case 8:
                return DeviceRegistry.IOT_HUB;
            case 9:
                return "Smart Routers";
            default:
                return "Unknown";
        }
    }

    public static String c(DeviceContext deviceContext, Context context) {
        String displayString = DeviceType.getDeviceTypeFrom(deviceContext).getDisplayString(context, deviceContext);
        return displayString == null ? "Unknown" : displayString;
    }
}
