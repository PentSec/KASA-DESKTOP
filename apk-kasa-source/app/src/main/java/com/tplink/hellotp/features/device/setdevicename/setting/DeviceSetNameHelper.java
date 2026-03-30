package com.tplink.hellotp.features.device.setdevicename.setting;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.a;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import td0.c;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceSetNameHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Pair<a, Integer>, String> f15791a = new LinkedHashMap<Pair<a, Integer>, String>() { // from class: com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameHelper.1
        {
            DeviceType deviceType = DeviceType.SMART_PLUG;
            put(Pair.create(new a(deviceType.getValue(), null), 0), "svg/devicedetail/icon_sp_background_on.svg");
            put(Pair.create(new a(DeviceType.SMART_PLUG_MINI.getValue(), null), 0), "svg/devicedetail/icon_hs105_background_on.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS107), 0), "svg/devicesetting/childdevicesetname/hs107/hs107_left_side.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS107), 1), "svg/devicesetting/childdevicesetname/hs107/hs107_right_side.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 0), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_edit_icon_artwork_plug_1_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 1), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_edit_icon_artwork_plug_2_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 2), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_edit_icon_artwork_plug_3_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 3), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_edit_icon_artwork_plug_4_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 4), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_edit_icon_artwork_plug_5_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 5), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_edit_icon_artwork_plug_6_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP200), 0), "svg/devicesetting/childdevicesetname/kp200/kp200_top_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP200), 1), "svg/devicesetting/childdevicesetname/kp200/kp200_bottom_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), 0), "svg/devicesetting/childdevicesetname/kp303/kp_303_settings_setup_artwork_plug_1_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), 1), "svg/devicesetting/childdevicesetname/kp303/kp_303_settings_setup_artwork_plug_2_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), 2), "svg/devicesetting/childdevicesetname/kp303/kp_303_settings_setup_artwork_plug_3_android.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP400), 0), "svg/devicesetting/childdevicesetname/ep40a/ep40a_left_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP400), 1), "svg/devicesetting/childdevicesetname/ep40a/ep40a_right_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40A), 0), "svg/devicesetting/childdevicesetname/ep40a/ep40a_left_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40A), 1), "svg/devicesetting/childdevicesetname/ep40a/ep40a_right_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40), 0), "svg/devicesetting/childdevicesetname/ep40a/ep40a_left_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40), 1), "svg/devicesetting/childdevicesetname/ep40a/ep40a_right_plug_setup.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP401), 0), "svg/devicesetting/devicesetname/outdoorplug/icon_kl401_kp405_background.svg");
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP405), 0), "svg/devicesetting/devicesetname/outdoorplug/icon_kl401_kp405_background.svg");
            DeviceType deviceType2 = DeviceType.SMART_SWITCH;
            put(Pair.create(new a(deviceType2.getValue(), null), 0), "svg/devicedetail/icon_sw_background_on.svg");
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.SmartPlug.KS200), 0), "svg/devicedetail/icon_ks200_background_on.svg");
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.SmartPlug.KS200M), 0), "svg/devicedetail/icon_ks200_background.svg");
            DeviceType deviceType3 = DeviceType.SMART_BULB;
            put(Pair.create(new a(deviceType3.getValue(), null), 0), "svg/devicesetting/devicesetname/lightbulb/icon_lb100_kl100_background.svg");
            put(Pair.create(new a(deviceType3.getValue(), DeviceRegistry.Light.KL430), 0), "svg/devicedetail/icon_ls_background_off.svg");
            put(Pair.create(new a(deviceType3.getValue(), DeviceRegistry.Light.KL400L5), 0), "svg/devicedetail/icon_ls_background_off.svg");
            put(Pair.create(new a(deviceType3.getValue(), DeviceRegistry.Light.KL400L10), 0), "svg/devicedetail/icon_ls_background_off.svg");
            put(Pair.create(new a(deviceType3.getValue(), DeviceRegistry.Light.KL420L5), 0), "svg/devicedetail/icon_ls_background_off.svg");
            put(Pair.create(new a(deviceType3.getValue(), DeviceRegistry.Light.LB200), 0), "svg/devicesetting/devicesetname/lightbulb/icon_lb200_kl200_background.svg");
            put(Pair.create(new a(deviceType3.getValue(), DeviceRegistry.Light.LB230), 0), "svg/devicesetting/devicesetname/lightbulb/icon_lb200_kl200_background.svg");
            DeviceType deviceType4 = DeviceType.SMART_DIMMER;
            put(Pair.create(new a(deviceType4.getValue(), null), 0), "svg/devicedetail/icon_sd_background_on.svg");
            put(Pair.create(new a(deviceType4.getValue(), DeviceRegistry.SmartPlug.KS220M), 0), "svg/devicedetail/icon_ks220m_background.svg");
            put(Pair.create(new a(deviceType4.getValue(), DeviceRegistry.SmartPlug.ES20M), 0), "svg/devicedetail/icon_ks220m_background.svg");
            put(Pair.create(new a(deviceType4.getValue(), DeviceRegistry.SmartPlug.KS220), 0), "svg/devicedetail/icon_ks220_background_on.svg");
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Pair<a, Integer>, Integer> f15792b = new LinkedHashMap<Pair<a, Integer>, Integer>() { // from class: com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameHelper.2
        {
            DeviceType deviceType = DeviceType.SMART_PLUG;
            Pair pairCreate = Pair.create(new a(deviceType.getValue(), null), 0);
            int i11 = j.fragment_set_device_name_and_icon;
            put(pairCreate, Integer.valueOf(i11));
            put(Pair.create(new a(DeviceType.SMART_PLUG_MINI.getValue(), null), 0), Integer.valueOf(i11));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS107), 0), Integer.valueOf(j.fragment_set_child_device_name_hs107_left_slot));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS107), 1), Integer.valueOf(j.fragment_set_child_device_name_hs107_right_slot));
            Pair pairCreate2 = Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 0);
            int i12 = j.fragment_set_child_device_name_powerstrip;
            put(pairCreate2, Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 1), Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 2), Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 3), Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 4), Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), 5), Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP200), 0), Integer.valueOf(j.fragment_set_child_device_name_kp200_top_slot));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP200), 1), Integer.valueOf(j.fragment_set_child_device_name_kp200_bottom_slot));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), 0), Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), 1), Integer.valueOf(i12));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), 2), Integer.valueOf(i12));
            Pair pairCreate3 = Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP400), 0);
            int i13 = j.fragment_set_child_device_name_kp400_left_slot;
            put(pairCreate3, Integer.valueOf(i13));
            Pair pairCreate4 = Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP400), 1);
            int i14 = j.fragment_set_child_device_name_kp400_right_slot;
            put(pairCreate4, Integer.valueOf(i14));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40A), 0), Integer.valueOf(i13));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40A), 1), Integer.valueOf(i14));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40), 0), Integer.valueOf(i13));
            put(Pair.create(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40), 1), Integer.valueOf(i14));
            DeviceType deviceType2 = DeviceType.SMART_BULB;
            put(Pair.create(new a(deviceType2.getValue(), null), 0), Integer.valueOf(i11));
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.Light.KL430), 0), Integer.valueOf(i11));
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.Light.KL400L5), 0), Integer.valueOf(i11));
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.Light.KL400L10), 0), Integer.valueOf(i11));
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.Light.KL420L5), 0), Integer.valueOf(i11));
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.Light.LB200), 0), Integer.valueOf(i11));
            put(Pair.create(new a(deviceType2.getValue(), DeviceRegistry.Light.LB230), 0), Integer.valueOf(i11));
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f15793c = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameHelper.3
        {
            add(DeviceRegistry.SmartPlug.HS107);
            add(DeviceRegistry.SmartPlug.HS300);
            add(DeviceRegistry.SmartPlug.KP200);
            add(DeviceRegistry.SmartPlug.KP303);
            add(DeviceRegistry.SmartPlug.KP400);
            add(DeviceRegistry.SmartPlug.EP40A);
            add(DeviceRegistry.SmartPlug.EP40);
            add(DeviceRegistry.SmartPlug.KP401);
            add(DeviceRegistry.SmartPlug.KP405);
            add(DeviceRegistry.Light.KL430);
            add(DeviceRegistry.Light.KL400L5);
            add(DeviceRegistry.Light.KL400L10);
            add(DeviceRegistry.Light.KL420L5);
            add(DeviceRegistry.Light.LB200);
            add(DeviceRegistry.Light.LB230);
            add(DeviceRegistry.SmartPlug.KS200M);
            add(DeviceRegistry.SmartPlug.KS200);
            add(DeviceRegistry.SmartPlug.KS220M);
            add(DeviceRegistry.SmartPlug.ES20M);
            add(DeviceRegistry.SmartPlug.KS220);
        }
    };

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strU = c.u(str);
        if (f15793c.contains(strU)) {
            return strU;
        }
        return null;
    }

    @Nullable
    private static a b(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String value = DeviceType.getDeviceTypeFrom(deviceContext).getValue();
        String model = deviceContext.getModel();
        return new a(value, TextUtils.isEmpty(model) ? null : a(model));
    }

    public static int c(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return p.device_settings_device_name;
        }
        String deviceType = deviceContext.getDeviceType();
        return deviceType == null ? p.device_settings_device_name : !deviceType.equals("IOT.SMARTPLUGSWITCH") ? !deviceType.equals("IOT.SMARTBULB") ? p.device_settings_device_name : p.device_settings_device_name : p.set_child_name_edit_title;
    }

    @Nullable
    private static Pair d(DeviceContext deviceContext, int i11) {
        a aVarB;
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceId()) || (aVarB = b(deviceContext)) == null) {
            return null;
        }
        return Pair.create(aVarB, Integer.valueOf(i11));
    }

    @Nullable
    public static String e(DeviceContext deviceContext, int i11, KasaUserFormFactors kasaUserFormFactors) {
        Pair pairD = d(deviceContext, i11);
        if (pairD == null) {
            return null;
        }
        Map<Pair<a, Integer>, String> map = f15791a;
        if (!map.containsKey(pairD) || map.get(pairD) == null) {
            return null;
        }
        return kasaUserFormFactors.getFileNameFromAssets(map.get(pairD));
    }

    @Nullable
    public static Integer f(DeviceContext deviceContext, int i11) {
        Pair pairD = d(deviceContext, i11);
        if (pairD == null) {
            return null;
        }
        Map<Pair<a, Integer>, Integer> map = f15792b;
        if (map.containsKey(pairD)) {
            return map.get(pairD);
        }
        return null;
    }
}
