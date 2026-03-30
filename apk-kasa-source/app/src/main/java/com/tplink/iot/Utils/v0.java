package com.tplink.iot.Utils;

import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.kasa.KasaDeviceOnboardingType;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SelectCategorySearchUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f23566a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f23567b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f23568c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f23569d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f23570e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f23571f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f23572g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f23573h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<String> f23574i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<String> f23575j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<String, String> f23576k = new HashMap();

    static {
        n();
    }

    private static void a() {
        f23566a.clear();
        f23567b.clear();
        f23568c.clear();
        f23569d.clear();
        f23570e.clear();
        f23571f.clear();
        f23572g.clear();
        f23573h.clear();
        f23574i.clear();
        f23575j.clear();
    }

    private static List<String> b(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.a(str) && list != null && !list.isEmpty()) {
            String[] strArrSplit = str.split("\\s+");
            for (String str2 : list) {
                for (String str3 : strArrSplit) {
                    if (str2.toLowerCase().contains(str3.toLowerCase())) {
                        arrayList.add(f23576k.get(str2));
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<String> c(String str) {
        return b(str, f23569d);
    }

    public static List<String> d(String str) {
        return b(str, f23566a);
    }

    public static List<String> e(String str) {
        return b(str, f23567b);
    }

    public static List<String> f(String str) {
        return b(str, f23571f);
    }

    public static List<String> g(String str) {
        return b(str, f23570e);
    }

    public static List<String> h(String str) {
        return b(str, f23568c);
    }

    public static List<String> i(String str) {
        return b(str, f23575j);
    }

    public static List<String> j(String str) {
        return b(str, f23572g);
    }

    public static List<String> k(String str) {
        return b(str, f23573h);
    }

    public static List<String> l(String str) {
        return b(str, f23574i);
    }

    private static boolean m() {
        return true;
    }

    public static void n() {
        String str;
        String str2;
        String str3;
        a();
        AppContext appContext = AppContext.f64084c;
        StringBuilder sb2 = new StringBuilder();
        List<String> listB = com.tplink.iot.view.quicksetup.base.d.b();
        String string = appContext.getString(R.string.iot_camera);
        String string2 = appContext.getString(R.string.security);
        String string3 = appContext.getString(R.string.pan);
        String string4 = appContext.getString(R.string.wire_free);
        String string5 = appContext.getString(R.string.outdoor);
        String string6 = appContext.getString(R.string.floodlight);
        String string7 = appContext.getString(R.string.tilt);
        appContext.getString(R.string.f64075ai);
        String string8 = appContext.getString(R.string.spot);
        for (String str4 : listB) {
            sb2.delete(0, sb2.length());
            sb2.append(AppType.TAPO);
            sb2.append(str4);
            sb2.append(string);
            if ("C100".equals(str4) || "C110".equals(str4) || "TC60".equals(str4)) {
                sb2.append(string2);
            } else if ("C200".equals(str4) || "C210".equals(str4) || "TC70".equals(str4)) {
                sb2.append(string3);
                sb2.append(string7);
                sb2.append(string2);
            } else if ("C310".equals(str4) || "TC65".equals(str4) || "C320WS".equals(str4)) {
                sb2.append(string2);
                sb2.append(string5);
            } else if ("C400".equals(str4) || "C420".equals(str4)) {
                sb2.append(string4);
                sb2.append(string2);
            } else if ("C500".equals(str4)) {
                sb2.append(string5);
                sb2.append(string3);
                sb2.append(string7);
                sb2.append(string2);
            } else if ("C720".equals(str4)) {
                sb2.append(string6);
            }
            String string9 = sb2.toString();
            f23566a.add(string9);
            f23576k.put(string9, str4);
        }
        if (m()) {
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.IPCamera.KC100);
            sb2.append(string);
            sb2.append(string8);
            String string10 = sb2.toString();
            List<String> list = f23566a;
            list.add(string10);
            Map<String, String> map = f23576k;
            map.put(string10, KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC100.getValue());
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KC105/EC60");
            sb2.append(string);
            sb2.append(string8);
            String string11 = sb2.toString();
            list.add(string11);
            map.put(string11, KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC105_EC60.getValue());
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KC400/KC401");
            sb2.append(string);
            sb2.append(string8);
            String string12 = sb2.toString();
            list.add(string12);
            map.put(string12, KasaDeviceOnboardingType.DEVICE_SPOT_CAMERA_KC400_KC401.getValue());
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.IPCamera.KC110);
            sb2.append(string);
            sb2.append(string8);
            sb2.append(string3);
            sb2.append(string7);
            String string13 = sb2.toString();
            list.add(string13);
            map.put(string13, KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC110.getValue());
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KC115/EC70");
            sb2.append(string);
            sb2.append(string8);
            sb2.append(string3);
            sb2.append(string7);
            String string14 = sb2.toString();
            list.add(string14);
            map.put(string14, KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC115_EC70.getValue());
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KC410S/KC411S");
            sb2.append(string);
            sb2.append(string8);
            sb2.append(string3);
            sb2.append(string7);
            String string15 = sb2.toString();
            list.add(string15);
            map.put(string15, KasaDeviceOnboardingType.DEVICE_SPOT_PAN_TILT_CAMERA_KC410S_KC411S.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType = KasaDeviceOnboardingType.DEVICE_CAMERA_HUB_LITE;
            String strD = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.IPCamera.KC310);
            sb2.append(strD);
            sb2.append(string);
            sb2.append(string8);
            sb2.append(string4);
            String string16 = sb2.toString();
            list.add(string16);
            map.put(string16, kasaDeviceOnboardingType.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType2 = KasaDeviceOnboardingType.DEVICE_CAMERA_HUB;
            String strD2 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType2);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KC300");
            sb2.append(strD2);
            sb2.append(string);
            sb2.append(string4);
            String string17 = sb2.toString();
            list.add(string17);
            map.put(string17, kasaDeviceOnboardingType2.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType3 = KasaDeviceOnboardingType.DEVICE_OUTDOOR_CAMERA;
            String strD3 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType3);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.IPCamera.KC200);
            sb2.append(strD3);
            sb2.append(string);
            sb2.append(string5);
            String string18 = sb2.toString();
            list.add(string18);
            map.put(string18, kasaDeviceOnboardingType3.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType4 = KasaDeviceOnboardingType.DEVICE_OUTDOOR_CAMERA_KC420WS;
            String strD4 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType4);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.IPCamera.KC420WS);
            sb2.append(strD4);
            sb2.append(string);
            sb2.append(string5);
            String string19 = sb2.toString();
            list.add(string19);
            map.put(string19, kasaDeviceOnboardingType4.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType5 = KasaDeviceOnboardingType.DEVICE_IP_CAMERA;
            String strD5 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType5);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.IPCamera.KC120);
            sb2.append(strD5);
            sb2.append(string);
            String string20 = sb2.toString();
            list.add(string20);
            map.put(string20, kasaDeviceOnboardingType5.getValue());
        }
        String string21 = appContext.getString(R.string.doorbell);
        String string22 = appContext.getString(R.string.video);
        for (String str5 : com.tplink.iot.view.quicksetup.base.d.c()) {
            sb2.delete(0, sb2.length());
            sb2.append(AppType.TAPO);
            sb2.append(str5);
            sb2.append(string21);
            sb2.append(string22);
            String string23 = sb2.toString();
            f23567b.add(string23);
            f23576k.put(string23, str5);
        }
        if (m()) {
            KasaDeviceOnboardingType kasaDeviceOnboardingType6 = KasaDeviceOnboardingType.DEVICE_CAMERA_DOORBELL;
            String strD6 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType6);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.IPCamera.KD110);
            sb2.append(strD6);
            sb2.append(string);
            sb2.append(string21);
            String string24 = sb2.toString();
            f23567b.add(string24);
            f23576k.put(string24, kasaDeviceOnboardingType6.getValue());
        }
        String string25 = appContext.getString(R.string.iot_plug);
        String string26 = appContext.getString(R.string.ble);
        String string27 = appContext.getString(R.string.energy_monitor);
        String string28 = appContext.getString(R.string.mini);
        String string29 = appContext.getString(R.string.dimmer);
        String string30 = appContext.getString(R.string.power_strip);
        String string31 = appContext.getString(R.string.bluetooth);
        String string32 = appContext.getString(R.string.homekit);
        String string33 = appContext.getString(R.string.matter);
        String string34 = appContext.getString(R.string.f64077pd);
        String string35 = appContext.getString(R.string.extender);
        String string36 = appContext.getString(R.string.two_outlets);
        String string37 = appContext.getString(R.string.two_outlet);
        String string38 = appContext.getString(R.string.three_outlets);
        String string39 = appContext.getString(R.string.three_outlet);
        String string40 = appContext.getString(R.string.six_outlets);
        String string41 = appContext.getString(R.string.six_outlet);
        for (String str6 : com.tplink.iot.view.quicksetup.base.d.g()) {
            AppContext appContext2 = appContext;
            String str7 = string41;
            String str8 = string36;
            sb2.delete(0, sb2.length());
            sb2.append(AppType.TAPO);
            sb2.append(str6);
            sb2.append(string25);
            if ("P100".equals(str6) || "P105".equals(str6)) {
                sb2.append(string26);
                sb2.append(string31);
            } else if ("P110".equals(str6)) {
                sb2.append(string27);
            } else if ("P115".equals(str6)) {
                sb2.append(string27);
                sb2.append(string28);
            } else if ("P125".equals(str6)) {
                sb2.append(string28);
                sb2.append(string26);
                sb2.append(string31);
                sb2.append(string32);
            } else if ("P300".equals(str6)) {
                sb2.append(string30);
                sb2.append(string26);
                sb2.append(string31);
                sb2.append(string32);
                sb2.append(string33);
                sb2.append(string34);
            } else if ("P306".equals(str6)) {
                sb2.append(string30);
                sb2.append(string26);
                sb2.append(string31);
                sb2.append(string32);
                sb2.append(string33);
                sb2.append(string34);
                sb2.append(string35);
            }
            String string42 = sb2.toString();
            f23568c.add(string42);
            f23576k.put(string42, str6);
            string41 = str7;
            appContext = appContext2;
            string36 = str8;
        }
        AppContext appContext3 = appContext;
        String str9 = string41;
        String str10 = string36;
        if (m()) {
            KasaDeviceOnboardingType kasaDeviceOnboardingType7 = KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP100_EP10;
            String strD7 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType7);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KP100/EP10");
            sb2.append(strD7);
            sb2.append(string25);
            sb2.append(string28);
            String string43 = sb2.toString();
            List<String> list2 = f23568c;
            list2.add(string43);
            Map<String, String> map2 = f23576k;
            map2.put(string43, kasaDeviceOnboardingType7.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType8 = KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP115;
            String strD8 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType8);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KP115);
            sb2.append(strD8);
            sb2.append(string25);
            sb2.append(string28);
            sb2.append(string27);
            String string44 = sb2.toString();
            list2.add(string44);
            map2.put(string44, kasaDeviceOnboardingType8.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType9 = KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP125;
            String strD9 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType9);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KP125/EP25");
            sb2.append(strD9);
            sb2.append(string25);
            sb2.append(string28);
            sb2.append(string27);
            sb2.append(string32);
            String string45 = sb2.toString();
            list2.add(string45);
            map2.put(string45, kasaDeviceOnboardingType9.getValue());
            String strD10 = com.tplink.iot.Utils.iot.w.d(KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KP100/HS103/HS105");
            sb2.append(strD10);
            sb2.append(string25);
            sb2.append(string28);
            String string46 = sb2.toString();
            list2.add(string46);
            map2.put(string46, KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_HS103.getValue());
            map2.put(string46, KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_HS105.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType10 = KasaDeviceOnboardingType.DEVICE_SMART_PLUG_TWO_OUTLET;
            String strD11 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType10);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.HS107);
            sb2.append(strD11);
            sb2.append(string25);
            sb2.append(str10);
            sb2.append(string37);
            String string47 = sb2.toString();
            list2.add(string47);
            map2.put(string47, kasaDeviceOnboardingType10.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType11 = KasaDeviceOnboardingType.DEVICE_SMART_PLUG;
            String strD12 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType11);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.HS100);
            sb2.append(strD12);
            sb2.append(string25);
            String string48 = sb2.toString();
            list2.add(string48);
            map2.put(string48, kasaDeviceOnboardingType11.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType12 = KasaDeviceOnboardingType.DEVICE_SMART_PLUG_HS110;
            String strD13 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType12);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.HS110);
            sb2.append(strD13);
            sb2.append(string25);
            sb2.append(string27);
            String string49 = sb2.toString();
            list2.add(string49);
            map2.put(string49, kasaDeviceOnboardingType12.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType13 = KasaDeviceOnboardingType.DEVICE_SMART_INDOOR_POWER_OUTLET;
            String strD14 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType13);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KP200);
            sb2.append(strD14);
            sb2.append(string25);
            sb2.append(str10);
            sb2.append(string37);
            String string50 = sb2.toString();
            list2.add(string50);
            map2.put(string50, kasaDeviceOnboardingType13.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType14 = KasaDeviceOnboardingType.DEVICE_SMART_POWER_STRIP_KP303;
            String strD15 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType14);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KP303);
            sb2.append(strD15);
            sb2.append(string25);
            sb2.append(string30);
            sb2.append(string38);
            sb2.append(string39);
            String string51 = sb2.toString();
            list2.add(string51);
            map2.put(string51, kasaDeviceOnboardingType14.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType15 = KasaDeviceOnboardingType.DEVICE_SMART_POWER_STRIP_HS300;
            String strD16 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType15);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.HS300);
            sb2.append(strD16);
            sb2.append(string25);
            sb2.append(string30);
            sb2.append(string40);
            sb2.append(str9);
            String string52 = sb2.toString();
            list2.add(string52);
            map2.put(string52, kasaDeviceOnboardingType15.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType16 = KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET;
            String strD17 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType16);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("EP40/KP400");
            sb2.append(strD17);
            sb2.append(string25);
            sb2.append(string5);
            sb2.append(str10);
            sb2.append(string37);
            String string53 = sb2.toString();
            list2.add(string53);
            map2.put(string53, kasaDeviceOnboardingType16.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType17 = KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_KP401;
            String strD18 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType17);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KP401);
            sb2.append(strD18);
            sb2.append(string25);
            sb2.append(string5);
            String string54 = sb2.toString();
            list2.add(string54);
            map2.put(string54, kasaDeviceOnboardingType17.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType18 = KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_KP405;
            com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType18);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KP405);
            sb2.append(strD18);
            sb2.append(string25);
            sb2.append(string5);
            str = string29;
            sb2.append(str);
            String string55 = sb2.toString();
            list2.add(string55);
            map2.put(string55, kasaDeviceOnboardingType18.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType19 = KasaDeviceOnboardingType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A;
            String strD19 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType19);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.EP40A);
            sb2.append(strD19);
            sb2.append(string25);
            sb2.append(string5);
            sb2.append(str10);
            sb2.append(string37);
            String string56 = sb2.toString();
            list2.add(string56);
            map2.put(string56, kasaDeviceOnboardingType19.getValue());
        } else {
            str = string29;
        }
        AppContext appContext4 = appContext3;
        String string57 = appContext4.getString(R.string.iot_bulb);
        String string58 = appContext4.getString(R.string.spotlight);
        String string59 = appContext4.getString(R.string.light);
        String string60 = appContext4.getString(R.string.soft_white);
        String string61 = appContext4.getString(R.string.multicolor);
        appContext4.getString(R.string.wired);
        String string62 = appContext4.getString(R.string.daylight);
        String string63 = appContext4.getString(R.string.filament);
        String string64 = appContext4.getString(R.string.tunable);
        String string65 = appContext4.getString(R.string.warm_amber);
        Iterator<String> it = com.tplink.iot.view.quicksetup.base.d.a().iterator();
        while (it.hasNext()) {
            String next = it.next();
            Iterator<String> it2 = it;
            String str11 = str;
            sb2.delete(0, sb2.length());
            sb2.append(AppType.TAPO);
            sb2.append(next);
            sb2.append(string57);
            if ("L510".equals(next)) {
                sb2.append(string59);
                sb2.append(string60);
            } else if ("L520".equals(next)) {
                sb2.append(string59);
                sb2.append(string62);
            } else if ("L530".equals(next)) {
                sb2.append(string59);
                sb2.append(string61);
            } else if ("L610".equals(next) || "TL31".equals(next)) {
                sb2.append(string58);
                sb2.append(string60);
            } else if ("L630".equals(next) || "TL33".equals(next)) {
                sb2.append(string58);
                sb2.append(string61);
            }
            String string66 = sb2.toString();
            f23569d.add(string66);
            f23576k.put(string66, next);
            it = it2;
            str = str11;
        }
        String str12 = str;
        if (m()) {
            KasaDeviceOnboardingType kasaDeviceOnboardingType20 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE;
            String strD20 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType20);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KL110/KL110B");
            sb2.append(strD20);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string60);
            String string67 = sb2.toString();
            List<String> list3 = f23569d;
            list3.add(string67);
            Map<String, String> map3 = f23576k;
            map3.put(string67, kasaDeviceOnboardingType20.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType21 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_KL120;
            String strD21 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType21);
            int length = sb2.length();
            str2 = AppType.TAPO;
            sb2.delete(0, length);
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.KL120);
            sb2.append(strD21);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string64);
            String string68 = sb2.toString();
            list3.add(string68);
            map3.put(string68, kasaDeviceOnboardingType21.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType22 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL125;
            String strD22 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType22);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.KL125);
            sb2.append(strD22);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string61);
            String string69 = sb2.toString();
            list3.add(string69);
            map3.put(string69, kasaDeviceOnboardingType22.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType23 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL130;
            String strD23 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType23);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KL130/KL130B");
            sb2.append(strD23);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string61);
            String string70 = sb2.toString();
            list3.add(string70);
            map3.put(string70, kasaDeviceOnboardingType23.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType24 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_MULTICOLOR_KL135;
            String strD24 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType24);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.KL135);
            sb2.append(strD24);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string61);
            String string71 = sb2.toString();
            list3.add(string71);
            map3.put(string71, kasaDeviceOnboardingType24.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType25 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_FILAMENT_SOFT_WHITE;
            String strD25 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType25);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KL50/KL50B");
            sb2.append(strD25);
            sb2.append(string57);
            sb2.append(string63);
            sb2.append(string60);
            String string72 = sb2.toString();
            list3.add(string72);
            map3.put(string72, kasaDeviceOnboardingType25.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType26 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_FILAMENT_WARM_AMBER;
            String strD26 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType26);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KL60/KL60B");
            sb2.append(strD26);
            sb2.append(string57);
            sb2.append(string63);
            sb2.append(string65);
            String string73 = sb2.toString();
            list3.add(string73);
            map3.put(string73, kasaDeviceOnboardingType26.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType27 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_COLOR_CHANGING_LB230;
            String strD27 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType27);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.LB230);
            sb2.append(strD27);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string61);
            String string74 = sb2.toString();
            list3.add(string74);
            map3.put(string74, kasaDeviceOnboardingType27.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType28 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB200;
            String strD28 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType28);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.LB200);
            sb2.append(strD28);
            sb2.append(string57);
            sb2.append(string63);
            sb2.append(string60);
            String string75 = sb2.toString();
            list3.add(string75);
            map3.put(string75, kasaDeviceOnboardingType28.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType29 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_COLOR_CHANGING_LB130;
            String strD29 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType29);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.LB130);
            sb2.append(strD29);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string61);
            String string76 = sb2.toString();
            list3.add(string76);
            map3.put(string76, kasaDeviceOnboardingType29.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType30 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB120;
            String strD30 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType30);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.LB120);
            sb2.append(strD30);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string64);
            String string77 = sb2.toString();
            list3.add(string77);
            map3.put(string77, kasaDeviceOnboardingType30.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType31 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB110;
            String strD31 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType31);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.LB110);
            sb2.append(strD31);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string60);
            String string78 = sb2.toString();
            list3.add(string78);
            map3.put(string78, kasaDeviceOnboardingType31.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType32 = KasaDeviceOnboardingType.DEVICE_SMART_BULB_DIMMABLE_WHITE_LB100;
            String strD32 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType32);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.Light.LB100);
            sb2.append(strD32);
            sb2.append(string57);
            sb2.append(string59);
            sb2.append(string60);
            String string79 = sb2.toString();
            list3.add(string79);
            map3.put(string79, kasaDeviceOnboardingType32.getValue());
        } else {
            str2 = AppType.TAPO;
        }
        String string80 = appContext4.getString(R.string.light_strip);
        appContext4.getString(R.string.strip);
        String string81 = appContext4.getString(R.string.rgb);
        String string82 = appContext4.getString(R.string.rgbw);
        String string83 = appContext4.getString(R.string.f64076ic);
        for (String str13 : com.tplink.iot.view.quicksetup.base.d.f()) {
            sb2.delete(0, sb2.length());
            String str14 = str2;
            sb2.append(str14);
            sb2.append(str13);
            sb2.append(string80);
            if ("L900".equals(str13)) {
                sb2.append(string81);
            } else if ("L920".equals(str13)) {
                sb2.append(string81);
                sb2.append(string83);
            } else if ("L930".equals(str13)) {
                sb2.append(string82);
                sb2.append(string83);
            }
            String string84 = sb2.toString();
            f23570e.add(string84);
            f23576k.put(string84, str13);
            str2 = str14;
        }
        String str15 = str2;
        if (m()) {
            KasaDeviceOnboardingType kasaDeviceOnboardingType33 = KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL400;
            String strD33 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType33);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KL400");
            sb2.append(strD33);
            sb2.append(string80);
            sb2.append(string81);
            String string85 = sb2.toString();
            List<String> list4 = f23570e;
            list4.add(string85);
            Map<String, String> map4 = f23576k;
            map4.put(string85, kasaDeviceOnboardingType33.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType34 = KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL420;
            String strD34 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType34);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KL420");
            sb2.append(strD34);
            sb2.append(string80);
            sb2.append(string81);
            sb2.append(string83);
            String string86 = sb2.toString();
            list4.add(string86);
            map4.put(string86, kasaDeviceOnboardingType34.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType35 = KasaDeviceOnboardingType.DEVICE_LIGHT_STRIP_KL430;
            String strD35 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType35);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KL430/KL430E");
            sb2.append(strD35);
            sb2.append(string80);
            sb2.append(string82);
            sb2.append(string83);
            String string87 = sb2.toString();
            list4.add(string87);
            map4.put(string87, kasaDeviceOnboardingType35.getValue());
        }
        String string88 = appContext4.getString(R.string.hub);
        for (String str16 : com.tplink.iot.view.quicksetup.base.d.d()) {
            sb2.delete(0, sb2.length());
            sb2.append(str15);
            sb2.append(str16);
            sb2.append(string88);
            String string89 = sb2.toString();
            f23571f.add(string89);
            f23576k.put(string89, str16);
        }
        String string90 = appContext4.getString(R.string.setting_switch);
        appContext4.getString(R.string.garage_controller);
        String string91 = appContext4.getString(R.string.button);
        String string92 = appContext4.getString(R.string.one_gang);
        String string93 = appContext4.getString(R.string.two_gang);
        String string94 = appContext4.getString(R.string.single_pole);
        appContext4.getString(R.string.garage);
        String string95 = appContext4.getString(R.string.one_way);
        String string96 = appContext4.getString(R.string.three_way);
        String string97 = appContext4.getString(R.string.one_one_eight_box);
        String string98 = appContext4.getString(R.string.eight_six_box);
        String string99 = appContext4.getString(R.string.motion_word);
        Iterator<String> it3 = com.tplink.iot.view.quicksetup.base.d.j().iterator();
        while (it3.hasNext()) {
            String next2 = it3.next();
            Iterator<String> it4 = it3;
            AppContext appContext5 = appContext4;
            sb2.delete(0, sb2.length());
            sb2.append(str15);
            sb2.append(next2);
            sb2.append(string90);
            if ("S200B".equals(next2) || "S200D".equals(next2)) {
                str3 = str12;
                sb2.append(string91);
            } else {
                if ("S210".equals(next2)) {
                    sb2.append(string92);
                    sb2.append(string95);
                    sb2.append(string98);
                } else if ("S220".equals(next2)) {
                    sb2.append(string93);
                    sb2.append(string95);
                    sb2.append(string98);
                } else if ("S500".equals(next2)) {
                    sb2.append(string94);
                    sb2.append(string97);
                } else if ("S500D".equals(next2)) {
                    sb2.append(string94);
                    sb2.append(string97);
                    str3 = str12;
                    sb2.append(str3);
                }
                str3 = str12;
            }
            String string100 = sb2.toString();
            f23573h.add(string100);
            f23576k.put(string100, next2);
            it3 = it4;
            string91 = string91;
            str12 = str3;
            appContext4 = appContext5;
        }
        AppContext appContext6 = appContext4;
        String str17 = str12;
        if (m()) {
            KasaDeviceOnboardingType kasaDeviceOnboardingType36 = KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200;
            String strD36 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType36);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.HS200);
            sb2.append(strD36);
            sb2.append(string90);
            sb2.append(string94);
            String string101 = sb2.toString();
            List<String> list5 = f23573h;
            list5.add(string101);
            Map<String, String> map5 = f23576k;
            map5.put(string101, kasaDeviceOnboardingType36.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType37 = KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_210_SERIES;
            String strD37 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType37);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("HS210 KIT/HS210");
            sb2.append(strD37);
            sb2.append(string90);
            sb2.append(string96);
            String string102 = sb2.toString();
            list5.add(string102);
            map5.put(string102, kasaDeviceOnboardingType37.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType38 = KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220;
            String strD38 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType38);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.HS220);
            sb2.append(strD38);
            sb2.append(string90);
            sb2.append(string94);
            sb2.append(str17);
            String string103 = sb2.toString();
            list5.add(string103);
            map5.put(string103, kasaDeviceOnboardingType38.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType39 = KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_KS230;
            String strD39 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType39);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("KS230 KIT");
            sb2.append(strD39);
            sb2.append(string90);
            sb2.append(string96);
            sb2.append(str17);
            String string104 = sb2.toString();
            list5.add(string104);
            map5.put(string104, kasaDeviceOnboardingType39.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType40 = KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_WITH_SENSOR;
            String strD40 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType40);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KS200M);
            sb2.append(strD40);
            sb2.append(string90);
            sb2.append(string99);
            String string105 = sb2.toString();
            list5.add(string105);
            map5.put(string105, kasaDeviceOnboardingType40.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType41 = KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_KS220M;
            String strD41 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType41);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append("ES20M/KS220M");
            sb2.append(strD41);
            sb2.append(string90);
            sb2.append(string99);
            String string106 = sb2.toString();
            list5.add(string106);
            map5.put(string106, kasaDeviceOnboardingType41.getValue());
            KasaDeviceOnboardingType kasaDeviceOnboardingType42 = KasaDeviceOnboardingType.DEViCE_SMART_SWITCH_KS200;
            String strD42 = com.tplink.iot.Utils.iot.w.d(kasaDeviceOnboardingType42);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KS200);
            sb2.append(strD42);
            sb2.append(string90);
            sb2.append(string94);
            String string107 = sb2.toString();
            list5.add(string107);
            map5.put(string107, kasaDeviceOnboardingType42.getValue());
            String strD43 = com.tplink.iot.Utils.iot.w.d(KasaDeviceOnboardingType.DEViCE_SMART_DIMMER_KS220);
            sb2.delete(0, sb2.length());
            sb2.append(AppType.KASA);
            sb2.append(DeviceRegistry.SmartPlug.KS220);
            sb2.append(strD43);
            sb2.append(string90);
            sb2.append(string94);
            sb2.append(str17);
            String string108 = sb2.toString();
            list5.add(string108);
            map5.put(string108, kasaDeviceOnboardingType38.getValue());
        }
        AppContext appContext7 = appContext6;
        String string109 = appContext7.getString(R.string.smart_action_settings_sensor);
        String string110 = appContext7.getString(R.string.window);
        String string111 = appContext7.getString(R.string.water_leak);
        String string112 = appContext7.getString(R.string.thermo_hygrometer);
        String string113 = appContext7.getString(R.string.door);
        String string114 = appContext7.getString(R.string.water);
        String string115 = appContext7.getString(R.string.temperature);
        String string116 = appContext7.getString(R.string.humidity);
        String string117 = appContext7.getString(R.string.open);
        String string118 = appContext7.getString(R.string.close);
        Iterator<String> it5 = com.tplink.iot.view.quicksetup.base.d.i().iterator();
        while (it5.hasNext()) {
            String next3 = it5.next();
            Iterator<String> it6 = it5;
            AppContext appContext8 = appContext7;
            sb2.delete(0, sb2.length());
            sb2.append(str15);
            sb2.append(next3);
            sb2.append(string109);
            if ("T110".equals(next3)) {
                sb2.append(string110);
                sb2.append(string113);
                sb2.append(string117);
                sb2.append(string118);
            } else if ("T100".equals(next3)) {
                sb2.append(string99);
            } else if ("T300".equals(next3)) {
                sb2.append(string111);
                sb2.append(string114);
            } else if ("T310".equals(next3) || "T315".equals(next3)) {
                sb2.append(string112);
                sb2.append(string115);
                sb2.append(string116);
            }
            String string119 = sb2.toString();
            f23572g.add(string119);
            f23576k.put(string119, next3);
            it5 = it6;
            appContext7 = appContext8;
        }
        String string120 = appContext7.getString(R.string.thermostat);
        String string121 = appContext7.getString(R.string.valve);
        for (String str18 : com.tplink.iot.view.quicksetup.base.d.o()) {
            sb2.delete(0, sb2.length());
            sb2.append(str15);
            sb2.append(str18);
            sb2.append(string120);
            sb2.append(string121);
            String string122 = sb2.toString();
            f23574i.add(string122);
            f23576k.put(string122, str18);
        }
        String string123 = appContext7.getString(R.string.robot);
        String string124 = appContext7.getString(R.string.vaccum);
        String string125 = appContext7.getString(R.string.cleaner);
        for (String str19 : com.tplink.iot.view.quicksetup.base.d.h()) {
            sb2.delete(0, sb2.length());
            sb2.append(str15);
            sb2.append(str19);
            sb2.append(string123);
            sb2.append(string124);
            sb2.append(string125);
            String string126 = sb2.toString();
            f23575j.add(string126);
            f23576k.put(string126, str19);
        }
    }
}
