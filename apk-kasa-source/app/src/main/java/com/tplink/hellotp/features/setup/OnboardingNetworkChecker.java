package com.tplink.hellotp.features.setup;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import u7.i;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class OnboardingNetworkChecker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f8.a<com.tplink.hellotp.features.device.a, String> f20573b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f20574c = new HashSet<String>() { // from class: com.tplink.hellotp.features.setup.OnboardingNetworkChecker.2
        {
            add(DeviceRegistry.SmartPlug.KP405);
            add(DeviceRegistry.SmartPlug.HS300);
            add(DeviceRegistry.SmartPlug.HS210);
            add(DeviceRegistry.Light.KL430);
            add(DeviceRegistry.Light.KL400L5);
            add(DeviceRegistry.Light.KL400L10);
            add(DeviceRegistry.Light.KL420L5);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f20575a;

    class a extends f8.a<com.tplink.hellotp.features.device.a, String> {
        a() {
            DeviceType deviceType = DeviceType.SMART_PLUG;
            b(new com.tplink.hellotp.features.device.a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP405), "TP-LINK_Smart Dimmer_");
            b(new com.tplink.hellotp.features.device.a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP405), "TP-LINK_Smart Plug_");
            b(new com.tplink.hellotp.features.device.a(deviceType.getValue(), null), "TP-LINK_Smart Plug_");
            b(new com.tplink.hellotp.features.device.a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), "TP-LINK_Power Strip_");
            DeviceType deviceType2 = DeviceType.SMART_BULB;
            b(new com.tplink.hellotp.features.device.a(deviceType2.getValue(), DeviceRegistry.Light.KL430), "TP-LINK_Light Strip_");
            b(new com.tplink.hellotp.features.device.a(deviceType2.getValue(), DeviceRegistry.Light.KL400L5), "TP-LINK_Light Strip_");
            b(new com.tplink.hellotp.features.device.a(deviceType2.getValue(), DeviceRegistry.Light.KL400L10), "TP-LINK_Light Strip_");
            b(new com.tplink.hellotp.features.device.a(deviceType2.getValue(), DeviceRegistry.Light.KL420L5), "TP-LINK_Light Strip_");
            b(new com.tplink.hellotp.features.device.a(DeviceType.SMART_PLUG_MINI.getValue(), null), "TP-LINK_Smart Plug_");
            DeviceType deviceType3 = DeviceType.SMART_SWITCH;
            b(new com.tplink.hellotp.features.device.a(deviceType3.getValue(), null), "TP-LINK_Smart Switch_");
            b(new com.tplink.hellotp.features.device.a(deviceType3.getValue(), DeviceRegistry.SmartPlug.HS210), "TP-LINK_HS210_");
            b(new com.tplink.hellotp.features.device.a(DeviceType.SMART_DIMMER.getValue(), null), "TP-LINK_Smart Dimmer_");
            b(new com.tplink.hellotp.features.device.a(deviceType2.getValue(), null), "TP-LINK_Smart Bulb_");
            DeviceType deviceType4 = DeviceType.IP_CAMERA;
            b(new com.tplink.hellotp.features.device.a(deviceType4.getValue(), null), "Kasa_Camera_");
            b(new com.tplink.hellotp.features.device.a(deviceType4.getValue(), null), "Kasa_Cam_");
            DeviceType deviceType5 = DeviceType.EXTENDER_SMART_PLUG;
            b(new com.tplink.hellotp.features.device.a(deviceType5.getValue(), null), "TP-LINK_2G_EXT");
            b(new com.tplink.hellotp.features.device.a(deviceType5.getValue(), null), "TP-LINK_5G_EXT");
        }
    }

    private static String b(String str) {
        if (!TextUtils.isEmpty(str) && f20574c.contains(str)) {
            return str;
        }
        return null;
    }

    private boolean g(String str, DeviceType deviceType, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Set<String> setA = f20573b.a(new com.tplink.hellotp.features.device.a(deviceType.getValue(), !TextUtils.isEmpty(str2) ? b(str2) : null));
        if (setA != null && !setA.isEmpty()) {
            Iterator<String> it = setA.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean h(AppCompatActivity appCompatActivity) {
        return i(appCompatActivity, i.content);
    }

    private boolean i(AppCompatActivity appCompatActivity, int i11) {
        Fragment fragmentFindFragmentById;
        List<String> list = this.f20575a;
        if (list == null || list.isEmpty() || (fragmentFindFragmentById = appCompatActivity.getSupportFragmentManager().findFragmentById(i11)) == null || TextUtils.isEmpty(fragmentFindFragmentById.getTag())) {
            return false;
        }
        return this.f20575a.contains(fragmentFindFragmentById.getTag());
    }

    public boolean a(AppCompatActivity appCompatActivity) {
        return (!h(appCompatActivity) || d(appCompatActivity) || x7.i.u().c().L()) ? false : true;
    }

    public void c(String... strArr) {
        this.f20575a = Arrays.asList(strArr);
    }

    public boolean d(Context context) {
        return f(l.x().w(context.getApplicationContext()));
    }

    public boolean e(Context context, DeviceType deviceType, String str) {
        return g(l.x().w(context.getApplicationContext()), deviceType, str);
    }

    public boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("TP-LINK_Smart Plug_") || str.startsWith("TP-LINK_Smart Switch_") || str.startsWith("TP-LINK_Smart Bulb_") || str.startsWith("TP-LINK_HS210_") || str.startsWith("TP-LINK_Smart Dimmer_") || str.startsWith("Kasa_Camera_") || str.startsWith("Kasa_Cam_") || str.startsWith("TP-LINK_2G_EXT") || str.startsWith("TP-LINK_5G_EXT") || str.startsWith("TP-LINK_Power Strip_") || str.startsWith("TP-LINK_Light Strip_");
    }
}
