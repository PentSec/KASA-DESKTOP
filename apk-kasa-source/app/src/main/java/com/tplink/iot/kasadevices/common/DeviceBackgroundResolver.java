package com.tplink.iot.kasadevices.common;

import android.R;
import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import android.graphics.drawable.StateListDrawable;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParseException;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.util.r;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import x7.i;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceBackgroundResolver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f42146b = "DeviceBackgroundResolver";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f42147c = new HashMap<String, String>() { // from class: com.tplink.iot.kasadevices.common.DeviceBackgroundResolver.1
        {
            EnumIoTAvatarType enumIoTAvatarType = EnumIoTAvatarType.PLUG;
            put(String.format("icon_%s_background_on", enumIoTAvatarType.getName()), "svg/devicedetail/icon_hs105_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType.getName()), "svg/devicedetail/icon_hs105_background_off.svg");
            put(String.format("icon_plug_%s_background_on", DeviceRegistry.SmartPlug.KP125M), "svg/devicedetail/icon_hs105_background_on.svg");
            put(String.format("icon_plug_%s_background_off", DeviceRegistry.SmartPlug.KP125M), "svg/devicedetail/icon_hs105_background_off.svg");
            put(String.format("icon_plug_%s_background_on", DeviceRegistry.SmartPlug.EP40M), "svg/devicedetail/icon_ep40m_background_on.svg");
            put(String.format("icon_plug_%s_background_off", DeviceRegistry.SmartPlug.EP40M), "svg/devicedetail/icon_ep40m_background_off.svg");
            put(String.format("icon_plug_%s_background_on", DeviceRegistry.SmartPlug.EP25), "svg/devicedetail/icon_hs105_background_on.svg");
            put(String.format("icon_plug_%s_background_off", DeviceRegistry.SmartPlug.EP25), "svg/devicedetail/icon_hs105_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType2 = EnumIoTAvatarType.FAN;
            put(String.format("icon_%s_background_on", enumIoTAvatarType2.getName()), "svg/devicedetail/icon_fan_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType2.getName()), "svg/devicedetail/icon_fan_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType3 = EnumIoTAvatarType.TABLE_LAMP;
            put(String.format("icon_%s_background_on", enumIoTAvatarType3.getName()), "svg/devicedetail/icon_desklamp_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType3.getName()), "svg/devicedetail/icon_desklamp_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType4 = EnumIoTAvatarType.CEILING_LAMP;
            put(String.format("icon_%s_background_on", enumIoTAvatarType4.getName()), "svg/devicedetail/icon_fllamp_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType4.getName()), "svg/devicedetail/icon_fllamp_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType5 = EnumIoTAvatarType.TAPE_LIGHTS;
            put(String.format("icon_%s_background_on", enumIoTAvatarType5.getName()), "svg/devicedetail/icon_xmaslites_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType5.getName()), "svg/devicedetail/icon_xmaslites_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType6 = EnumIoTAvatarType.WALL_LAMP;
            put(String.format("icon_%s_background_on", enumIoTAvatarType6.getName()), "svg/devicedetail/icon_lamp_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType6.getName()), "svg/devicedetail/icon_lamp_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType7 = EnumIoTAvatarType.SOUND;
            put(String.format("icon_%s_background_on", enumIoTAvatarType7.getName()), "svg/devicedetail/icon_ac_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType7.getName()), "svg/devicedetail/icon_ac_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType8 = EnumIoTAvatarType.RADIO;
            put(String.format("icon_%s_background_on", enumIoTAvatarType8.getName()), "svg/devicedetail/icon_radio_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType8.getName()), "svg/devicedetail/icon_radio_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType9 = EnumIoTAvatarType.HUMIDIFIER;
            put(String.format("icon_%s_background_on", enumIoTAvatarType9.getName()), "svg/devicedetail/icon_humidifier_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType9.getName()), "svg/devicedetail/icon_humidifier_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType10 = EnumIoTAvatarType.KETTLE;
            put(String.format("icon_%s_background_on", enumIoTAvatarType10.getName()), "svg/devicedetail/icon_kettle_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType10.getName()), "svg/devicedetail/icon_kettle_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType11 = EnumIoTAvatarType.COFFEE_MAKER;
            put(String.format("icon_%s_background_on", enumIoTAvatarType11.getName()), "svg/devicedetail/icon_powercord_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType11.getName()), "svg/devicedetail/icon_powercord_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType12 = EnumIoTAvatarType.JUICER;
            put(String.format("icon_%s_background_on", enumIoTAvatarType12.getName()), "svg/devicedetail/icon_fishtank_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType12.getName()), "svg/devicedetail/icon_fishtank_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType13 = EnumIoTAvatarType.EGG_BOILER;
            put(String.format("icon_%s_background_on", enumIoTAvatarType13.getName()), "svg/devicedetail/icon_cooker_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType13.getName()), "svg/devicedetail/icon_cooker_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType14 = EnumIoTAvatarType.BREAD_MAKER;
            put(String.format("icon_%s_background_on", enumIoTAvatarType14.getName()), "svg/devicedetail/icon_heater_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType14.getName()), "svg/devicedetail/icon_heater_background_off.svg");
            EnumIoTAvatarType enumIoTAvatarType15 = EnumIoTAvatarType.HOUSE;
            put(String.format("icon_%s_background_on", enumIoTAvatarType15.getName()), "svg/devicedetail/icon_xmasgnome_background_on.svg");
            put(String.format("icon_%s_background_off", enumIoTAvatarType15.getName()), "svg/devicedetail/icon_xmasgnome_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType = EnumSwitchAvatarType.SWITCH_S500;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType.getValue()), "svg/devicedetail/icon_ks205_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType.getValue()), "svg/devicedetail/icon_ks205_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType2 = EnumSwitchAvatarType.SWITCH_S500D;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType2.getValue()), "svg/devicedetail/icon_ks225_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType2.getValue()), "svg/devicedetail/icon_ks225_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType3 = EnumSwitchAvatarType.SWITCH_KS240;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType3.getValue()), "svg/devicedetail/icon_ks240_background_off.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType3.getValue()), "svg/devicedetail/icon_ks240_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType4 = EnumSwitchAvatarType.SWITCH_HS200;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType4.getValue()), "svg/devicedetail/icon_ks200_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType4.getValue()), "svg/devicedetail/icon_ks200_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType5 = EnumSwitchAvatarType.SWITCH_HS220;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType5.getValue()), "svg/devicedetail/icon_ks220_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType5.getValue()), "svg/devicedetail/icon_ks220_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType6 = EnumSwitchAvatarType.TABLE_LAMP_1;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType6.getValue()), "svg/devicedetail/icon_lamp_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType6.getValue()), "svg/devicedetail/icon_lamp_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType7 = EnumSwitchAvatarType.TABLE_LAMP_2;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType7.getValue()), "svg/devicedetail/icon_lamp_modern_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType7.getValue()), "svg/devicedetail/icon_lamp_modern_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType8 = EnumSwitchAvatarType.TABLE_LAMP_3;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType8.getValue()), "svg/devicedetail/icon_lamp_traditional_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType8.getValue()), "svg/devicedetail/icon_lamp_traditional_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType9 = EnumSwitchAvatarType.TABLE_LAMP_4;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType9.getValue()), "svg/devicedetail/icon_desklamp_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType9.getValue()), "svg/devicedetail/icon_desklamp_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType10 = EnumSwitchAvatarType.TABLE_LAMP_5;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType10.getValue()), "svg/devicedetail/icon_desk_lamp_modern_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType10.getValue()), "svg/devicedetail/icon_desk_lamp_modern_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType11 = EnumSwitchAvatarType.HANG_LAMP_1;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType11.getValue()), "svg/devicedetail/icon_pendant_light_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType11.getValue()), "svg/devicedetail/icon_pendant_light_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType12 = EnumSwitchAvatarType.HANG_LAMP_2;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType12.getValue()), "svg/devicedetail/icon_track_light_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType12.getValue()), "svg/devicedetail/icon_track_light_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType13 = EnumSwitchAvatarType.HANG_LAMP_3;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType13.getValue()), "svg/devicedetail/icon_pendant_light_triplet_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType13.getValue()), "svg/devicedetail/icon_pendant_light_triplet_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType14 = EnumSwitchAvatarType.FLOOR_LAMP_1;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType14.getValue()), "svg/devicedetail/icon_fllamp_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType14.getValue()), "svg/devicedetail/icon_fllamp_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType15 = EnumSwitchAvatarType.FLOOR_LAMP_2;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType15.getValue()), "svg/devicedetail/icon_floor_lamp_modern_1_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType15.getValue()), "svg/devicedetail/icon_floor_lamp_modern_1_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType16 = EnumSwitchAvatarType.FLOOR_LAMP_3;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType16.getValue()), "svg/devicedetail/icon_floor_lamp_modern_2_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType16.getValue()), "svg/devicedetail/icon_floor_lamp_modern_2_background_off.svg");
            EnumSwitchAvatarType enumSwitchAvatarType17 = EnumSwitchAvatarType.CEILING_FAN;
            put(String.format("icon_%s_background_on", enumSwitchAvatarType17.getValue()), "svg/devicedetail/icon_ceiling_fan_background_on.svg");
            put(String.format("icon_%s_background_off", enumSwitchAvatarType17.getValue()), "svg/devicedetail/icon_ceiling_fan_background_off.svg");
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, String> f42148d = new HashMap<String, String>() { // from class: com.tplink.iot.kasadevices.common.DeviceBackgroundResolver.2
        {
            put(DeviceRegistry.SmartPlug.KS205, "svg/devicedetail/icon_ks205_background_off.svg");
            put(DeviceRegistry.SmartPlug.KS225, "svg/devicedetail/icon_ks225_background_off.svg");
            put(DeviceRegistry.SmartPlug.KS240, "svg/devicedetail/icon_ks240_background_off.svg");
            put(DeviceRegistry.SmartPlug.HS200, "svg/devicedetail/icon_ks205_background_off.svg");
            put(DeviceRegistry.SmartPlug.HS220, "svg/devicedetail/icon_ks225_background_off.svg");
            put("P400M", "svg/devicedetail/icon_ep40a_background.svg");
            put(DeviceRegistry.SmartPlug.EP40M, "svg/devicedetail/icon_ep40m_background_off.svg");
            put("T100", "svg/devicedetail/icon_t100_background.svg");
            put("T110", "svg/devicedetail/icon_t110_background.svg");
            put("T300", "svg/devicedetail/icon_t300_background.svg");
            put("T310", "svg/devicedetail/icon_t310_background.svg");
            put("T315", "svg/devicedetail/icon_t315_background.svg");
            put("S200B", "svg/devicedetail/icon_s200b_background.svg");
            put("S200D", "svg/devicedetail/icon_s200d_eu_background.svg");
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, String> f42149e = new HashMap<String, String>() { // from class: com.tplink.iot.kasadevices.common.DeviceBackgroundResolver.3
        {
            String deviceType = EnumDeviceType.TAPO_REMODEL_KASA_PLUG.getDeviceType();
            EnumIoTAvatarType enumIoTAvatarType = EnumIoTAvatarType.PLUG;
            put(deviceType, enumIoTAvatarType.getName());
            put(EnumDeviceType.TAPO_PLUG.getDeviceType(), enumIoTAvatarType.getName());
            String deviceType2 = EnumDeviceType.TAPO_SWITCH.getDeviceType();
            EnumSwitchAvatarType enumSwitchAvatarType = EnumSwitchAvatarType.SWITCH_S500;
            put(deviceType2, enumSwitchAvatarType.getValue());
            put(EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType(), enumSwitchAvatarType.getValue());
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static KasaUserFormFactors f42150f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42151a;

    public DeviceBackgroundResolver(Context context) {
        this.f42151a = context.getApplicationContext();
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) i.u().h().get(KasaUserFormFactors.class);
        f42150f = kasaUserFormFactors;
        kasaUserFormFactors.init();
    }

    private void a(StateListDrawable stateListDrawable, String str, String str2) {
        try {
            String strE = e(str);
            String strE2 = e(str2);
            if (strE != null && strE2 != null) {
                SVG svgG = SVG.g(this.f42151a.getAssets(), strE);
                SVG svgG2 = SVG.g(this.f42151a.getAssets(), strE2);
                PictureDrawable pictureDrawable = new PictureDrawable(svgG.m());
                PictureDrawable pictureDrawable2 = new PictureDrawable(svgG2.m());
                stateListDrawable.addState(new int[]{R.attr.state_activated}, pictureDrawable);
                stateListDrawable.addState(new int[]{-16843518}, pictureDrawable2);
            }
        } catch (SVGParseException | IOException e11) {
            r.b(f42146b, r.d(e11));
        }
    }

    private StateListDrawable b(EnumIoTAvatarType enumIoTAvatarType, String str) {
        String str2;
        String str3;
        if (enumIoTAvatarType == null || str == null || str.isEmpty()) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (enumIoTAvatarType.equals(EnumIoTAvatarType.PLUG)) {
            str3 = String.format("icon_plug_%s_background_on", str);
            str2 = String.format("icon_plug_%s_background_off", str);
        } else {
            String str4 = String.format("icon_%s_background_on", enumIoTAvatarType.getName());
            str2 = String.format("icon_%s_background_off", enumIoTAvatarType.getName());
            str3 = str4;
        }
        a(stateListDrawable, str3, str2);
        return stateListDrawable;
    }

    private StateListDrawable c(EnumDeviceType enumDeviceType) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        String str = enumDeviceType != null ? f42149e.get(enumDeviceType.getDeviceType()) : "plug";
        a(stateListDrawable, String.format("icon_%s_background_on", str), String.format("icon_%s_background_off", str));
        return stateListDrawable;
    }

    private static String e(String str) {
        Map<String, String> map = f42147c;
        String str2 = map.containsKey(str) ? map.get(str) : null;
        return str2 != null ? f42150f.getFileNameFromAssets(str2) : str2;
    }

    public static String f(String str, String str2) {
        if (str == null) {
            return null;
        }
        Map<String, String> map = f42148d;
        String str3 = map.containsKey(str) ? map.get(str) : null;
        if (!str.startsWith("S200D")) {
            return str3;
        }
        EnumCountry enumCountryFromString = EnumCountry.fromString(str2);
        if (enumCountryFromString == null) {
            enumCountryFromString = f.a();
        }
        return enumCountryFromString == EnumCountry.US ? "svg/devicedetail/icon_s200d_us_background.svg" : str3;
    }

    private StateListDrawable g(EnumSwitchAvatarType enumSwitchAvatarType) {
        if (enumSwitchAvatarType == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        a(stateListDrawable, String.format("icon_%s_background_on", enumSwitchAvatarType.getValue()), String.format("icon_%s_background_off", enumSwitchAvatarType.getValue()));
        return stateListDrawable;
    }

    public StateListDrawable d(EnumDeviceType enumDeviceType, EnumIoTAvatarType enumIoTAvatarType, String str) {
        StateListDrawable stateListDrawableB = b(enumIoTAvatarType, com.tplink.iot.Utils.iot.r.h(str));
        return stateListDrawableB == null ? c(enumDeviceType) : stateListDrawableB;
    }

    public StateListDrawable h(EnumDeviceType enumDeviceType, EnumSwitchAvatarType enumSwitchAvatarType) {
        StateListDrawable stateListDrawableG = g(enumSwitchAvatarType);
        return stateListDrawableG == null ? c(enumDeviceType) : stateListDrawableG;
    }
}
