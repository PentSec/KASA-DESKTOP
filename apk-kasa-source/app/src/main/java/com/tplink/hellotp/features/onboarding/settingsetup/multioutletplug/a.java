package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashMap;
import java.util.Map;
import u7.p;

/* JADX INFO: compiled from: MultiOutletSetNameUIResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Pair, String> f19445b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KasaUserFormFactors f19446a;

    static {
        HashMap map = new HashMap();
        f19445b = map;
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS300, 1), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_settings_setup_artwork_plug_1_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS300, 2), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_settings_setup_artwork_plug_2_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS300, 3), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_settings_setup_artwork_plug_3_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS300, 4), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_settings_setup_artwork_plug_4_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS300, 5), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_settings_setup_artwork_plug_5_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS300, 6), "svg/devicesetting/childdevicesetname/powerstrip/powerstrip_settings_setup_artwork_plug_6_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.KP303, 1), "svg/devicesetting/childdevicesetname/kp303/kp_303_settings_setup_artwork_plug_1_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.KP303, 2), "svg/devicesetting/childdevicesetname/kp303/kp_303_settings_setup_artwork_plug_2_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.KP303, 3), "svg/devicesetting/childdevicesetname/kp303/kp_303_settings_setup_artwork_plug_3_android.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.KP200, 1), "svg/devicesetting/childdevicesetname/kp200/plug1_set_name_background.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.KP200, 2), "svg/devicesetting/childdevicesetname/kp200/plug2_set_name_background.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.KP400, 1), "svg/devicesetting/childdevicesetname/ep40a/ep40a_left_plug_setup.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.KP400, 2), "svg/devicesetting/childdevicesetname/ep40a/ep40a_right_plug_setup.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.EP40, 1), "svg/devicesetting/childdevicesetname/ep40a/ep40a_left_plug_setup.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.EP40, 2), "svg/devicesetting/childdevicesetname/ep40a/ep40a_right_plug_setup.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.EP40A, 1), "svg/devicesetting/childdevicesetname/ep40a/ep40a_left_plug_setup.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.EP40A, 2), "svg/devicesetting/childdevicesetname/ep40a/ep40a_right_plug_setup.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS107, 1), "svg/devicesetting/childdevicesetname/hs107/plug1_set_name_background.svg");
        map.put(Pair.create(DeviceRegistry.SmartPlug.HS107, 2), "svg/devicesetting/childdevicesetname/hs107/plug2_set_name_background.svg");
    }

    public a(KasaUserFormFactors kasaUserFormFactors) {
        this.f19446a = kasaUserFormFactors;
    }

    @NonNull
    static String b(Resources resources, int i11, DeviceContext deviceContext) {
        return resources.getString(p.set_child_name_edit_title);
    }

    @NonNull
    static String c(Resources resources, DeviceContext deviceContext, int i11) {
        return (DeviceRegistry.SmartPlug.HS300.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP303.equalsIgnoreCase(deviceContext.getModel())) ? resources.getString(p.plug_hs300_name_plug_n_message, Integer.valueOf(i11)) : (DeviceRegistry.SmartPlug.KP400.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40A.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40.equals(deviceContext.getModel())) ? i11 != 1 ? i11 != 2 ? resources.getString(p.plug_kp400_name_plug_1_message) : resources.getString(p.plug_kp400_name_plug_2_message) : resources.getString(p.plug_kp400_name_plug_1_message) : i11 != 1 ? i11 != 2 ? resources.getString(p.plug_hs107_name_plug_1_message) : resources.getString(p.plug_hs107_name_plug_2_message) : resources.getString(p.plug_hs107_name_plug_1_message);
    }

    @NonNull
    static String d(Resources resources, int i11, DeviceContext deviceContext) {
        return resources.getString(p.plug_hs107_name_plug_n_title, Integer.valueOf(i11));
    }

    @NonNull
    public String a(DeviceContext deviceContext, int i11) {
        String str = f19445b.get(Pair.create(deviceContext.getModel(), Integer.valueOf(i11)));
        if (TextUtils.isEmpty(str)) {
            str = (i11 == 1 || i11 != 2) ? "svg/devicesetting/childdevicesetname/hs107/plug1_set_name_background.svg" : "svg/devicesetting/childdevicesetname/hs107/plug2_set_name_background.svg";
        }
        return this.f19446a.getFileNameFromAssets(str);
    }
}
