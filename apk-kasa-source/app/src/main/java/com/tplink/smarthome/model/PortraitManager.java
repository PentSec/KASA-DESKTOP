package com.tplink.smarthome.model;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import androidx.annotation.Nullable;
import com.tplink.common.i;
import com.tplink.hellotp.features.device.a;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import yd0.a;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class PortraitManager {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f71872b = Environment.getExternalStorageDirectory().getAbsolutePath() + "/TPLINK/Portrait/";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f71873c = {"icon_sp", "icon_bulb", "icon_cfl", "icon_fllamp", "icon_desklamp", "icon_lamp", "icon_heater", "icon_radiator", "icon_humidifier", "icon_ac", "icon_fan", "icon_boxfan", "icon_powercord", "icon_kettle", "icon_cooker", "icon_fishtank", "icon_radio", "icon_curlingiron", "icon_xmastree", "icon_xmaslites", "icon_xmasgnome"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f71874d = {"icon_sp_mini", "icon_bulb", "icon_cfl", "icon_fllamp", "icon_desklamp", "icon_lamp", "icon_heater", "icon_radiator", "icon_humidifier", "icon_ac", "icon_fan", "icon_boxfan", "icon_powercord", "icon_kettle", "icon_cooker", "icon_fishtank", "icon_radio", "icon_curlingiron", "icon_xmastree", "icon_xmaslites", "icon_xmasgnome"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f71875e = {"icon_sw", "icon_bulb", "icon_cfl", "icon_fllamp", "icon_fllamp_modern_1", "icon_fllamp_modern_2", "icon_desklamp", "icon_desklamp_modern", "icon_lamp", "icon_lamp_modern", "icon_lamp_traditional", "icon_pendant_light", "icon_track_light", "icon_pendant_light_triplet", "icon_flourescent_ballast", "icon_heater", "icon_radiator", "icon_humidifier", "icon_ceiling_fan", "icon_ceiling_fan_modern", "icon_fan", "icon_boxfan", "icon_powercord", "icon_fishtank"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f71876f = {"icon_tws", "icon_bulb", "icon_cfl", "icon_fllamp", "icon_fllamp_modern_1", "icon_fllamp_modern_2", "icon_desklamp", "icon_desklamp_modern", "icon_lamp", "icon_lamp_modern", "icon_lamp_traditional", "icon_pendant_light", "icon_track_light", "icon_pendant_light_triplet", "icon_flourescent_ballast", "icon_heater", "icon_radiator", "icon_humidifier", "icon_ceiling_fan", "icon_ceiling_fan_modern", "icon_fan", "icon_boxfan", "icon_powercord", "icon_fishtank"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f71877g = {"icon_lb", "icon_lamp", "icon_lamp_modern", "icon_lamp_traditional", "icon_desklamp", "icon_desklamp_modern", "icon_fllamp", "icon_fllamp_modern_1", "icon_fllamp_modern_2", "icon_pendant_light", "icon_track_light", "icon_pendant_light_triplet"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f71878h = {"icon_zdevice_lb", "icon_lamp", "icon_lamp_modern", "icon_lamp_traditional", "icon_desklamp", "icon_desklamp_modern", "icon_fllamp", "icon_fllamp_modern_1", "icon_fllamp_modern_2", "icon_pendant_light", "icon_track_light", "icon_pendant_light_triplet"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f71879i = {"icon_lb_200_series", "icon_lamp", "icon_lamp_modern", "icon_lamp_traditional", "icon_desklamp", "icon_desklamp_modern", "icon_fllamp", "icon_fllamp_modern_1", "icon_fllamp_modern_2", "icon_pendant_light", "icon_track_light", "icon_pendant_light_triplet"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f71880j = {"icon_generic_sensor_big", "icon_generic_sensor", "icon_garage_door", "icon_sliding_door", "icon_slab_door", "icon_shaker_door", "icon_paneled_door", "icon_sash_window", "icon_casement_window", "icon_sliding_window", "icon_gate", "icon_cupboard", "icon_safe"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f71881k = {"icon_motion_sensor"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f71882l = {"re270", "icon_bulb", "icon_cfl", "icon_fllamp", "icon_desklamp", "icon_lamp", "icon_heater", "icon_radiator", "icon_humidifier", "icon_ac", "icon_fan", "icon_boxfan", "icon_powercord", "icon_kettle", "icon_cooker", "icon_fishtank", "icon_radio", "icon_curlingiron", "icon_xmastree", "icon_xmaslites", "icon_xmasgnome"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f71883m = {"icon_door_lock"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String[] f71884n = {"icon_generic_sensor_big", "icon_generic_sensor", "icon_garage_door", "icon_sliding_door", "icon_slab_door", "icon_shaker_door", "icon_paneled_door", "icon_sash_window", "icon_casement_window", "icon_sliding_window", "icon_gate", "icon_cupboard", "icon_safe"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String[] f71885o = {"icon_sd", "icon_bulb", "icon_cfl", "icon_fllamp", "icon_fllamp_modern_1", "icon_fllamp_modern_2", "icon_desklamp", "icon_desklamp_modern", "icon_lamp", "icon_lamp_modern", "icon_lamp_traditional", "icon_pendant_light", "icon_track_light", "icon_pendant_light_triplet", "icon_flourescent_ballast", "icon_heater", "icon_radiator", "icon_humidifier", "icon_ceiling_fan", "icon_ceiling_fan_modern", "icon_fan", "icon_boxfan", "icon_powercord", "icon_fishtank"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<a, String[]> f71886p = new HashMap<a, String[]>() { // from class: com.tplink.smarthome.model.PortraitManager.1
        {
            put(new a(DeviceType.SMART_PLUG.getValue(), null), PortraitManager.f71873c);
            put(new a(DeviceType.SMART_PLUG_MINI.getValue(), null), PortraitManager.f71874d);
            DeviceType deviceType = DeviceType.SMART_SWITCH;
            put(new a(deviceType.getValue(), null), PortraitManager.f71875e);
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS210), PortraitManager.f71876f);
            put(new a(DeviceType.SMART_DIMMER.getValue(), null), PortraitManager.f71885o);
            DeviceType deviceType2 = DeviceType.SMART_BULB;
            put(new a(deviceType2.getValue(), null), PortraitManager.f71877g);
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.LB200), PortraitManager.f71879i);
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.LB230), PortraitManager.f71879i);
            put(new a(DeviceType.EXTENDER_SMART_PLUG.getValue(), null), PortraitManager.f71882l);
            put(new a(DeviceType.MOTION_SENSOR.getValue(), null), PortraitManager.f71881k);
            DeviceType deviceType3 = DeviceType.CONTACT_SENSOR;
            put(new a(deviceType3.getValue(), null), PortraitManager.f71880j);
            put(new a(DeviceType.DOOR_LOCK.getValue(), null), PortraitManager.f71883m);
            put(new a(deviceType3.getValue(), DeviceRegistry.Sensor.CS100), PortraitManager.f71884n);
            put(new a(DeviceType.IOT_ROUTER_SMART_BULB.getValue(), null), PortraitManager.f71878h);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Set<String> f71887q = new HashSet<String>() { // from class: com.tplink.smarthome.model.PortraitManager.2
        {
            add(DeviceRegistry.SmartPlug.HS210);
            add(DeviceRegistry.Light.LB200);
            add(DeviceRegistry.Light.LB230);
            add(DeviceRegistry.Sensor.CS100);
            add(DeviceRegistry.Sensor.MS100);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71888a;

    private PortraitManager() {
    }

    private static List<a.b> A(List<a.b> list, DeviceType deviceType) {
        return (deviceType == null || deviceType == DeviceType.SMART_PLUG) ? z(list) : deviceType == DeviceType.SMART_SWITCH ? y(list) : deviceType == DeviceType.SMART_BULB ? t(list) : deviceType == DeviceType.IOT_ROUTER_SMART_BULB ? v(list, f71878h) : deviceType == DeviceType.SMART_PLUG_MINI ? x(list) : deviceType == DeviceType.CONTACT_SENSOR ? v(list, f71880j) : deviceType == DeviceType.MOTION_SENSOR ? v(list, f71881k) : deviceType == DeviceType.EXTENDER_SMART_PLUG ? w(list) : list;
    }

    public static List<a.b> B(List<a.b> list, @Nullable DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (DeviceType.UNKNOWN == deviceTypeFrom) {
            return list;
        }
        String[] strArr = f71886p.get(new com.tplink.hellotp.features.device.a(deviceTypeFrom.getValue(), p(TextUtils.a(deviceContext.getModel()) ? deviceContext.getDeviceModel() : deviceContext.getModel())));
        return strArr == null ? A(list, deviceTypeFrom) : v(list, strArr);
    }

    public static boolean C(String str) {
        return new File(str).exists();
    }

    public static PortraitManager D(Context context) {
        PortraitManager portraitManager = new PortraitManager();
        portraitManager.f71888a = context.getApplicationContext();
        return portraitManager;
    }

    public static String n() {
        return "tp_camera_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".jpg";
    }

    public static String o(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        return "tp_crop_" + new String(str).toUpperCase().replace(':', '_') + ".jpg";
    }

    private static String p(String str) {
        if (f71887q.contains(str)) {
            return str;
        }
        return null;
    }

    private SharedPreferences q(String str) {
        if (i.i(str)) {
            return null;
        }
        return this.f71888a.getSharedPreferences(str.replace(':', '_').toLowerCase(), 0);
    }

    public static String r(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        return f71872b + ("tp_crop_" + new String(str).toUpperCase().replace(':', '_') + ".jpg");
    }

    public static int s(Context context, String str) {
        if (i.i(str)) {
            return -1;
        }
        return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
    }

    private static List<a.b> t(List<a.b> list) {
        int i11 = 0;
        while (true) {
            String[] strArr = f71877g;
            if (i11 >= strArr.length) {
                return list;
            }
            a.b bVar = new a.b();
            bVar.f93272a = strArr[i11];
            bVar.f93273b = true;
            list.add(bVar);
            i11++;
        }
    }

    private static List<a.b> v(List<a.b> list, String[] strArr) {
        for (String str : strArr) {
            a.b bVar = new a.b();
            bVar.f93272a = str;
            bVar.f93273b = true;
            list.add(bVar);
        }
        return list;
    }

    public static List<a.b> w(List<a.b> list) {
        int i11 = 0;
        while (true) {
            String[] strArr = f71882l;
            if (i11 >= strArr.length) {
                return list;
            }
            a.b bVar = new a.b();
            bVar.f93272a = strArr[i11];
            bVar.f93273b = true;
            list.add(bVar);
            i11++;
        }
    }

    private static List<a.b> x(List<a.b> list) {
        int i11 = 0;
        while (true) {
            String[] strArr = f71874d;
            if (i11 >= strArr.length) {
                return list;
            }
            a.b bVar = new a.b();
            bVar.f93272a = strArr[i11];
            bVar.f93273b = true;
            list.add(bVar);
            i11++;
        }
    }

    private static List<a.b> y(List<a.b> list) {
        int i11 = 0;
        while (true) {
            String[] strArr = f71875e;
            if (i11 >= strArr.length) {
                return list;
            }
            a.b bVar = new a.b();
            bVar.f93272a = strArr[i11];
            bVar.f93273b = true;
            list.add(bVar);
            i11++;
        }
    }

    private static List<a.b> z(List<a.b> list) {
        int i11 = 0;
        while (true) {
            String[] strArr = f71873c;
            if (i11 >= strArr.length) {
                return list;
            }
            a.b bVar = new a.b();
            bVar.f93272a = strArr[i11];
            bVar.f93273b = true;
            list.add(bVar);
            i11++;
        }
    }

    public boolean E(String str, a.b bVar) {
        SharedPreferences sharedPreferencesQ = q(str);
        if (sharedPreferencesQ == null || bVar == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesQ.edit();
        editorEdit.putString("fileName", bVar.f93272a);
        editorEdit.putBoolean("isSysFile", bVar.f93273b);
        editorEdit.commit();
        return true;
    }

    public a.b u(String str) {
        SharedPreferences sharedPreferencesQ = q(str);
        if (sharedPreferencesQ == null) {
            return null;
        }
        String string = sharedPreferencesQ.getString("fileName", "");
        if (string.equals("")) {
            return null;
        }
        a.b bVar = new a.b();
        bVar.f93272a = string;
        boolean z11 = sharedPreferencesQ.getBoolean("isSysFile", false);
        bVar.f93273b = z11;
        if (z11 || C(string)) {
            return bVar;
        }
        return null;
    }
}
