package com.tplink.hellotp.features.device.setdevicename;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.Set;
import u7.p;

/* JADX INFO: compiled from: SetDeviceNameTextResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15772a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f8.a<String, Pair<String, Integer>> f15773b = new C0284a();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.setdevicename.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SetDeviceNameTextResolver.java */
    class C0284a extends f8.a<String, Pair<String, Integer>> {
        C0284a() {
            DeviceType deviceType = DeviceType.SMART_PLUG;
            b(deviceType.getValue(), new Pair("TP-LINK_Smart Plug_", 23));
            b(deviceType.getValue(), new Pair("TP-LINK_Power Strip_", 24));
            b(deviceType.getValue(), new Pair("Kasa_Smart Plug_", 22));
            b(DeviceType.SMART_PLUG_MINI.getValue(), new Pair("TP-LINK_Smart Plug_", 23));
            DeviceType deviceType2 = DeviceType.SMART_SWITCH;
            b(deviceType2.getValue(), new Pair("TP-LINK_Smart Switch_", 25));
            b(deviceType2.getValue(), new Pair("TP-LINK_HS210_", 18));
            b(DeviceType.SMART_DIMMER.getValue(), new Pair("TP-LINK_Smart Dimmer_", 25));
            DeviceType deviceType3 = DeviceType.SMART_BULB;
            b(deviceType3.getValue(), new Pair("TP-LINK_Smart Bulb_", 23));
            b(deviceType3.getValue(), new Pair("TP-LINK_Light Strip_", 24));
            DeviceType deviceType4 = DeviceType.IP_CAMERA;
            b(deviceType4.getValue(), new Pair("Kasa_Camera_", 16));
            b(deviceType4.getValue(), new Pair("Kasa_Cam_", 13));
            DeviceType deviceType5 = DeviceType.EXTENDER_SMART_PLUG;
            b(deviceType5.getValue(), new Pair("TP-LINK_2G_EXT", 19));
            b(deviceType5.getValue(), new Pair("TP-LINK_5G_EXT", 19));
            b(DeviceType.HUB.getValue(), new Pair("Kasa_Hub_", 13));
        }
    }

    /* JADX INFO: compiled from: SetDeviceNameTextResolver.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15774a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f15774a = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15774a[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15774a[DeviceType.CONTACT_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15774a[DeviceType.SMART_PLUG_MINI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15774a[DeviceType.SMART_PLUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15774a[DeviceType.SMART_BULB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15774a[DeviceType.SMART_DIMMER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15774a[DeviceType.SMART_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15774a[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15774a[DeviceType.HUB.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15774a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15774a[DeviceType.RANGE_EXTENDER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static boolean a(DeviceContext deviceContext) {
        String deviceAlias = deviceContext.getDeviceAlias();
        r.e(f15772a, "deviceAlias: " + deviceAlias);
        if (TextUtils.isEmpty(deviceAlias)) {
            return false;
        }
        Set<Pair<String, Integer>> setA = f15773b.a(DeviceType.getDeviceTypeFrom(deviceContext).getValue());
        if (setA != null && !setA.isEmpty()) {
            for (Pair<String, Integer> pair : setA) {
                String str = pair.first;
                int iIntValue = pair.second.intValue();
                int length = deviceAlias.length();
                boolean zStartsWith = deviceAlias.toLowerCase().startsWith(str.toLowerCase());
                boolean z11 = length == iIntValue;
                if (zStartsWith && z11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    public static String b(DeviceContext deviceContext) {
        int i11 = b.f15774a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        if (i11 == 1) {
            return (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) ? "Front Door Camera" : (DeviceRegistry.IPCamera.KC120.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC125.equals(deviceContext.getModel())) ? "My Kasa Camera" : null;
        }
        if (i11 != 11) {
            if (i11 == 12) {
                return "My Extender";
            }
            switch (i11) {
                case 4:
                case 5:
                    break;
                case 6:
                    return "My Smart Bulb";
                case 7:
                    return "My Smart Dimmer";
                case 8:
                    return "My Smart Switch";
                default:
                    return null;
            }
        }
        return "My Smart Plug";
    }

    @NonNull
    static String c(Context context, DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        int i11 = p.device_name_message_bulb;
        switch (b.f15774a[deviceTypeFrom.ordinal()]) {
            case 1:
                if (DeviceRegistry.IPCamera.KC120.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC125.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC100.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC105.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC60.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC400.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC401.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC110.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC115.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KD110.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC70.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC71.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC410S.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC411S.equals(deviceContext.getModel())) {
                    i11 = p.device_name_message_kasa_cam;
                }
                if (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) {
                    i11 = p.device_name_message_outdoor_cam;
                }
                if ("KC300".equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC310.equals(deviceContext.getModel())) {
                    i11 = p.device_name_message_hub_camera;
                }
                break;
            case 2:
                i11 = p.motion_sensor_set_name_detail_text;
                break;
            case 3:
                i11 = p.contact_sensor_set_name_detail_text;
                break;
            case 4:
            case 5:
            case 6:
                i11 = (!DeviceRegistry.Light.KL430.equals(deviceContext.getModel()) && !DeviceRegistry.Light.KL400L5.equals(deviceContext.getModel()) && !DeviceRegistry.Light.KL400L10.equals(deviceContext.getModel()) && !DeviceRegistry.Light.KL420L5.equals(deviceContext.getModel())) ? p.device_name_message_smart_plug_hint_text : p.device_name_message_light_strip;
                break;
            case 10:
                i11 = p.kh300_set_device_name_msg;
                break;
        }
        return context.getString(i11);
    }
}
