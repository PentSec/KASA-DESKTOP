package com.tplink.iot.Utils.iot;

import android.app.Activity;
import android.content.Context;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.kasa.KasaDeviceOnboardingType;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: KasaDeviceOnboardingUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f23529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f23530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f23531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f23532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f23533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f23534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f23535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f23536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<String> f23537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<String> f23538j;

    /* JADX INFO: compiled from: KasaDeviceOnboardingUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23539a;

        static {
            int[] iArr = new int[KasaDeviceOnboardingType.values().length];
            f23539a = iArr;
            try {
                iArr[KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_CAMERA_HUB_LITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_CAMERA_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_CAMERA_KC420WS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_IP_CAMERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC100.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC105_EC60.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC110.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC115_EC70.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC400_KC401.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC410S_KC411S.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_CAMERA_DOORBELL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP100_EP10.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP105.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP115.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP125.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_HS103.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_HS105.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_TWO_OUTLET.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_HS110.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_INDOOR_POWER_OUTLET.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_POWER_STRIP_KP303.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_POWER_STRIP_HS300.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_KP401.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_KP405.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_KL120.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL125.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL130.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL135.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_FILAMENT_SOFT_WHITE.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_FILAMENT_WARM_AMBER.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_COLOR_CHANGING_LB230.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB200.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_COLOR_CHANGING_LB130.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB120.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB110.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB100.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL400.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL420.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL430.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_HUB_KH100.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_210_SERIES.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_KS230.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_WITH_SENSOR.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_KS220M.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEViCE_SMART_SWITCH_KS200.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEViCE_SMART_DIMMER_KS220.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEViCE_SMART_SWITCH_KS205.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEViCE_SMART_DIMMER_KS225.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_THERMOSTAT_KE100.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_KP125M.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_EP25.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200_REMODEL.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220_REMODEL.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_STRIP_KS240.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f23539a[KasaDeviceOnboardingType.DEVICE_SMART_THERMOSTAT_KE110.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f23529a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f23530b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        f23531c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        f23532d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        f23533e = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        f23534f = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        f23535g = arrayList7;
        ArrayList arrayList8 = new ArrayList();
        f23536h = arrayList8;
        ArrayList arrayList9 = new ArrayList();
        f23537i = arrayList9;
        arrayList.add(KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC100.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC105_EC60.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC110.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC115_EC70.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_IP_CAMERA.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_OUTDOOR_CAMERA.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_CAMERA_HUB.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_CAMERA_HUB_LITE.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC400_KC401.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC410S_KC411S.getValue());
        arrayList.add(KasaDeviceOnboardingType.DEVICE_OUTDOOR_CAMERA_KC420WS.getValue());
        arrayList2.add(KasaDeviceOnboardingType.DEVICE_CAMERA_DOORBELL.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_HS103.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_HS105.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_TWO_OUTLET.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_HS110.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_POWER_STRIP_HS300.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP100_EP10.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP105.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP115.getValue());
        KasaDeviceOnboardingType kasaDeviceOnboardingType = KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP125;
        arrayList3.add(kasaDeviceOnboardingType.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_INDOOR_POWER_OUTLET.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_SMART_POWER_STRIP_KP303.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_KP401.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_KP405.getValue());
        arrayList3.add(KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_KL120.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL125.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL130.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL135.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_FILAMENT_SOFT_WHITE.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_FILAMENT_WARM_AMBER.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_COLOR_CHANGING_LB230.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB200.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_COLOR_CHANGING_LB130.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB120.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB110.getValue());
        arrayList5.add(KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB100.getValue());
        arrayList6.add(KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL400.getValue());
        arrayList6.add(KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL420.getValue());
        arrayList6.add(KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL430.getValue());
        arrayList4.addAll(arrayList5);
        arrayList4.addAll(arrayList6);
        arrayList7.add(KasaDeviceOnboardingType.DEVICE_SMART_HUB_KH100.getValue());
        KasaDeviceOnboardingType kasaDeviceOnboardingType2 = KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200;
        arrayList8.add(kasaDeviceOnboardingType2.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_210_SERIES.getValue());
        KasaDeviceOnboardingType kasaDeviceOnboardingType3 = KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220;
        arrayList8.add(kasaDeviceOnboardingType3.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_KS230.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEViCE_SMART_SWITCH_KS200.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_WITH_SENSOR.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEViCE_SMART_DIMMER_KS220.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_KS220M.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEViCE_SMART_SWITCH_KS205.getValue());
        arrayList8.add(KasaDeviceOnboardingType.DEViCE_SMART_DIMMER_KS225.getValue());
        arrayList9.add(KasaDeviceOnboardingType.DEVICE_SMART_THERMOSTAT_KE100.getValue());
        f23538j = Arrays.asList(kasaDeviceOnboardingType.getValue(), kasaDeviceOnboardingType2.getValue(), kasaDeviceOnboardingType3.getValue());
    }

    public static List<String> a() {
        return f23533e;
    }

    public static List<String> b() {
        return f23529a;
    }

    private static String c(Context context, String str) {
        KasaDeviceOnboardingType kasaDeviceOnboardingTypeFromValue;
        if (context == null || str == null || (kasaDeviceOnboardingTypeFromValue = KasaDeviceOnboardingType.fromValue(str)) == null) {
            return "";
        }
        switch (a.f23539a[kasaDeviceOnboardingTypeFromValue.ordinal()]) {
        }
        return "";
    }

    public static String d(KasaDeviceOnboardingType kasaDeviceOnboardingType) {
        AppContext appContext = AppContext.f64084c;
        if (kasaDeviceOnboardingType == null || appContext == null) {
            return "";
        }
        switch (a.f23539a[kasaDeviceOnboardingType.ordinal()]) {
            case 1:
            case 8:
            case 9:
            case 12:
                return appContext.getString(R.string.kasa_camera_smart_spot);
            case 2:
            case 10:
            case 11:
            case 13:
                return appContext.getString(R.string.kasa_spot_pan_tilt_camera);
            case 3:
                return appContext.getString(R.string.kc310_camera_battery);
            case 4:
                return appContext.getString(R.string.kc300_camera_battery);
            case 5:
                return DeviceRegistry.IPCamera.KC200;
            case 6:
                return appContext.getString(R.string.kasa_camera_outdoor);
            case 7:
                return appContext.getString(R.string.kasa_camera);
            case 14:
                return appContext.getString(R.string.kasa_smart_doorbell);
            case 15:
                return appContext.getString(R.string.plug);
            case 16:
                return appContext.getString(R.string.plug);
            case 17:
                return appContext.getString(R.string.kasa_smart_plug_energy_monitoring);
            case 18:
                return appContext.getString(R.string.kasa_smart_plug_homekit);
            case 19:
            case 20:
            case 21:
                return appContext.getString(R.string.plug);
            case 22:
                return appContext.getString(R.string.kasa_smart_plug_2_outlets);
            case 23:
                return appContext.getString(R.string.plug);
            case 24:
                return appContext.getString(R.string.kasa_smart_plug_energy_monitoring);
            case 25:
                return appContext.getString(R.string.kasa_smart_plug_in_wall_outlet);
            case 26:
                return appContext.getString(R.string.kasa_smart_plug_power_strip_3_outlets);
            case 27:
                return appContext.getString(R.string.kasa_smart_plug_power_strip_energy_monitor);
            case 28:
                return appContext.getString(R.string.kasa_smart_plug_outdoor_2_outlets);
            case 29:
                return appContext.getString(R.string.smart_plug_outdoor_smart_plug);
            case 30:
                return appContext.getString(R.string.kasa_smart_plug_outdoor_dimmer);
            case 31:
                return appContext.getString(R.string.homekit_smart_plug);
            case 32:
                return appContext.getString(R.string.kasa_smart_bulb_dimmable_white);
            case 33:
                return appContext.getString(R.string.kasa_smart_bulb_dimmable_white);
            case 34:
                return appContext.getString(R.string.kasa_smart_bulb_multicolor);
            case 35:
                return appContext.getString(R.string.kasa_smart_bulb_multicolor);
            case 36:
                return appContext.getString(R.string.kasa_smart_bulb_multicolor);
            case 37:
                return appContext.getString(R.string.kasa_smart_bulb_soft_white);
            case 38:
                return appContext.getString(R.string.kasa_smart_bulb_warm_amber);
            case 39:
                return appContext.getString(R.string.kasa_smart_bulb_color_changing);
            case 40:
                return appContext.getString(R.string.kasa_smart_bulb_dimmable_white);
            case 41:
                return appContext.getString(R.string.kasa_smart_bulb_color_changing);
            case 42:
                return appContext.getString(R.string.kasa_smart_bulb_dimmable_white);
            case 43:
                return appContext.getString(R.string.kasa_smart_bulb_dimmable_white);
            case 44:
                return appContext.getString(R.string.kasa_smart_bulb_dimmable_white);
            case 45:
                return appContext.getString(R.string.kasa_smart_light_strip);
            case 46:
                return appContext.getString(R.string.kasa_smart_light_strip);
            case 47:
                return appContext.getString(R.string.kasa_smart_light_strip);
            case 48:
            default:
                return "";
            case 49:
                return appContext.getString(R.string.kasa_smart_switch_light);
            case 50:
                return appContext.getString(R.string.kasa_smart_switch_3_way_light);
            case 51:
                return appContext.getString(R.string.kasa_smart_switch_dimmer);
            case 52:
                return appContext.getString(R.string.kasa_smart_switch_3_way_dimmer);
            case 53:
                return appContext.getString(R.string.kasa_smart_switch_light_motion_sensor);
            case 54:
                return appContext.getString(R.string.kasa_smart_switch_dimmer_motion_sensor);
            case 55:
                return appContext.getString(R.string.smart_switch_ks200);
            case 56:
                return appContext.getString(R.string.smart_dimmer_ks220);
            case 57:
                return appContext.getString(R.string.smart_switch_ks200);
            case 58:
                return appContext.getString(R.string.smart_switch_ks200);
        }
    }

    public static List<String> e() {
        return f23530b;
    }

    public static List<String> f() {
        return f23535g;
    }

    private static int g(int i11, KasaUserFormFactors kasaUserFormFactors) {
        return kasaUserFormFactors.getImageResourceId(i11, AppContext.f64084c);
    }

    public static List<String> h() {
        return f23538j;
    }

    public static int i(String str) {
        KasaDeviceOnboardingType kasaDeviceOnboardingTypeFromValue;
        if (str == null || (kasaDeviceOnboardingTypeFromValue = KasaDeviceOnboardingType.fromValue(str)) == null) {
            return -1;
        }
        switch (a.f23539a[kasaDeviceOnboardingTypeFromValue.ordinal()]) {
        }
        return -1;
    }

    public static int j(String str, boolean z11, KasaUserFormFactors kasaUserFormFactors) {
        KasaUserFormFactors kasaUserFormFactors2;
        if (str == null) {
            return -1;
        }
        if (kasaUserFormFactors == null) {
            kasaUserFormFactors2 = (KasaUserFormFactors) x7.i.u().h().get(KasaUserFormFactors.class);
            kasaUserFormFactors2.init();
        } else {
            kasaUserFormFactors2 = kasaUserFormFactors;
        }
        KasaDeviceOnboardingType kasaDeviceOnboardingTypeFromValue = KasaDeviceOnboardingType.fromValue(str);
        if (kasaDeviceOnboardingTypeFromValue == null) {
            return -1;
        }
        switch (a.f23539a[kasaDeviceOnboardingTypeFromValue.ordinal()]) {
            case 1:
            case 8:
            case 9:
            case 12:
                if (z11) {
                }
                break;
            case 2:
            case 10:
            case 11:
            case 13:
                if (z11) {
                }
                break;
            case 3:
                if (z11) {
                }
                break;
            case 4:
                if (z11) {
                }
                break;
            case 5:
                if (z11) {
                }
                break;
            case 6:
                if (z11) {
                }
                break;
            case 7:
                if (z11) {
                }
                break;
            case 14:
                if (z11) {
                }
                break;
            case 15:
                if (z11) {
                }
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                if (!z11) {
                    break;
                }
                break;
            case 19:
            case 20:
            case 21:
                if (!z11) {
                }
                break;
            case 22:
                if (z11) {
                }
                break;
            case 23:
                if (z11) {
                }
                break;
            case 24:
                break;
            case 25:
                if (z11) {
                }
                break;
            case 26:
                if (!z11) {
                }
                break;
            case 27:
                if (z11) {
                }
                break;
            case 28:
                if (!z11) {
                    break;
                }
                break;
            case 29:
                if (!z11) {
                    break;
                }
                break;
            case 30:
                if (!z11) {
                    break;
                }
                break;
            case 31:
                if (!z11) {
                    break;
                }
                break;
            case 32:
                if (z11) {
                }
                break;
            case 33:
                if (z11) {
                }
                break;
            case 34:
                if (z11) {
                }
                break;
            case 35:
                if (z11) {
                }
                break;
            case 36:
                if (z11) {
                }
                break;
            case 37:
                if (z11) {
                }
                break;
            case 38:
                if (z11) {
                }
                break;
            case 39:
                if (z11) {
                }
                break;
            case 40:
                if (z11) {
                }
                break;
            case 41:
                if (z11) {
                }
                break;
            case 42:
                if (z11) {
                }
                break;
            case 43:
                if (z11) {
                }
                break;
            case 44:
                if (z11) {
                }
                break;
            case 45:
                if (z11) {
                }
                break;
            case 46:
                if (z11) {
                }
                break;
            case 49:
                if (!z11) {
                    break;
                }
                break;
            case 50:
                if (z11) {
                }
                break;
            case 51:
                if (!z11) {
                    break;
                }
                break;
            case 52:
                if (z11) {
                }
                break;
            case 53:
                if (z11) {
                }
                break;
            case 54:
                if (z11) {
                }
                break;
            case 55:
                if (!z11) {
                    break;
                }
                break;
            case 56:
                if (!z11) {
                    break;
                }
                break;
            case 57:
                if (!z11) {
                    break;
                }
                break;
            case 58:
                if (!z11) {
                    break;
                }
                break;
        }
        return -1;
    }

    public static int k(String str) {
        if (str == null) {
            return 2131233590;
        }
        String strH = r.h(str);
        strH.hashCode();
        switch (strH) {
        }
        return 2131233590;
    }

    public static String l(Context context, String str) {
        if (context == null || TextUtils.a(str)) {
            return "";
        }
        String strC = c(context, str);
        return TextUtils.a(strC) ? "" : strC;
    }

    public static int m(String str, boolean z11, KasaUserFormFactors kasaUserFormFactors) {
        if (str == null) {
            return -1;
        }
        if (kasaUserFormFactors == null) {
            kasaUserFormFactors = (KasaUserFormFactors) x7.i.u().h().get(KasaUserFormFactors.class);
            kasaUserFormFactors.init();
        }
        KasaDeviceOnboardingType kasaDeviceOnboardingTypeFromValue = KasaDeviceOnboardingType.fromValue(str);
        if (kasaDeviceOnboardingTypeFromValue == null) {
            return -1;
        }
        switch (a.f23539a[kasaDeviceOnboardingTypeFromValue.ordinal()]) {
            case 16:
                if (!z11) {
                }
                break;
            case 17:
                if (!z11) {
                }
                break;
            case 19:
            case 20:
            case 21:
                if (!z11) {
                }
                break;
        }
        return -1;
    }

    public static int n(String str, String str2, boolean z11) {
        KasaDeviceOnboardingType kasaDeviceOnboardingTypeB = KasaDeviceMapUtils.b(str, str2);
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) x7.i.u().h().get(KasaUserFormFactors.class);
        kasaUserFormFactors.init();
        return m(kasaDeviceOnboardingTypeB.getValue(), z11, kasaUserFormFactors);
    }

    public static List<String> o() {
        return f23532d;
    }

    public static List<String> p() {
        return f23534f;
    }

    public static List<String> q() {
        return f23531c;
    }

    public static List<String> r() {
        return f23536h;
    }

    public static List<String> s() {
        return f23537i;
    }

    public static void t(Activity activity, String str) {
        y00.a.b(activity, str);
    }
}
