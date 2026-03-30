package com.tplink.iot.view.quicksetup.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.iot.w;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.robot.onboarding.view.RobotSetupActivity;
import com.tplink.iot.view.ipcamera.onboardingv2.CameraOnBoardingV2Activity;
import com.tplink.iot.view.pse.PSEOnBoardingTipsActivity;
import com.tplink.iot.view.quicksetup.ble.BleAddPlugActivity;
import com.tplink.iot.view.quicksetup.bulb.SoftAPBulbGuideFirstActivity;
import com.tplink.iot.view.quicksetup.camera.c720installguide.CameraC720InstallGuideActivity;
import com.tplink.iot.view.quicksetup.common.SelectCategoryV2Activity;
import com.tplink.iot.view.quicksetup.lightstrip.LightStripConnectPartsGuideActivity;
import com.tplink.iot.view.quicksetup.plug.SoftApPlugGuideActivity;
import com.tplink.iot.view.quicksetup.softap.common.SoftApCommonGuideActivity;
import com.tplink.iot.view.quicksetup.sub.SubGOnBoardingActivity;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideActivity;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchInstallGuideKasaStyleActivity;
import com.tplink.iot.view.quicksetup.wifiswitch.installguide.WiFiSwitchKS240InstallGuideActivity;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;
import uo.s;

/* JADX INFO: compiled from: QuickSetupCategoryUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f55537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f55538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f55539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f55540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f55541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f55542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f55543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f55544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<String> f55545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<String> f55546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<String> f55547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final List<String> f55548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final List<String> f55549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final List<String> f55550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final List<String> f55551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final List<String> f55552p;

    static {
        ArrayList arrayList = new ArrayList();
        f55537a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f55538b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        f55539c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        f55540d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        f55541e = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        f55542f = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        f55543g = arrayList7;
        ArrayList arrayList8 = new ArrayList();
        f55544h = arrayList8;
        ArrayList arrayList9 = new ArrayList();
        f55545i = arrayList9;
        ArrayList arrayList10 = new ArrayList();
        f55546j = arrayList10;
        ArrayList arrayList11 = new ArrayList();
        f55547k = arrayList11;
        ArrayList arrayList12 = new ArrayList();
        f55548l = arrayList12;
        ArrayList arrayList13 = new ArrayList();
        f55549m = arrayList13;
        ArrayList arrayList14 = new ArrayList();
        f55550n = arrayList14;
        ArrayList arrayList15 = new ArrayList();
        f55551o = arrayList15;
        ArrayList arrayList16 = new ArrayList();
        f55552p = arrayList16;
        arrayList16.add("C110");
        arrayList16.add("C210");
        arrayList16.add("C310");
        arrayList16.add("C320WS");
        arrayList16.add("P100");
        arrayList16.add("P105");
        arrayList16.add("L530");
        arrayList16.add("L900");
        arrayList16.add("L920");
        arrayList16.add("L930");
        arrayList16.add("L930");
        arrayList16.add("T100");
        arrayList16.add("T110");
        arrayList16.add("H100");
        arrayList.add("C100");
        arrayList.add("C110");
        arrayList.add("C200");
        arrayList.add("C210");
        arrayList.add("C225");
        arrayList.add("C310");
        arrayList.add("C320WS");
        arrayList.add("C325WB");
        arrayList.add("TC60");
        arrayList.add("TC65");
        arrayList.add("TC70");
        arrayList.add("C400");
        arrayList.add("C420");
        arrayList.add("C500");
        arrayList.add("C720");
        arrayList2.add("D200");
        arrayList2.add("D230");
        arrayList3.add("P100");
        arrayList3.add("P100M");
        arrayList3.add("P105");
        arrayList3.add("TP10");
        arrayList3.add("P110");
        arrayList3.add("P115");
        arrayList3.add("P125");
        arrayList3.add("P125M");
        arrayList3.add("P135");
        arrayList3.add("P300");
        arrayList3.add("P306");
        arrayList3.add("P400M");
        arrayList5.add("L510");
        arrayList5.add("L520");
        arrayList5.add("L530");
        arrayList5.add("L610");
        arrayList5.add("L630");
        arrayList5.add("TL31");
        arrayList5.add("TL33");
        arrayList6.add("L900");
        arrayList6.add("L920");
        arrayList6.add("L930");
        arrayList4.addAll(arrayList5);
        arrayList4.addAll(arrayList6);
        arrayList7.add("H100");
        arrayList7.add("H200");
        arrayList8.add("T100");
        arrayList8.add("T110");
        arrayList8.add("T300");
        arrayList8.add("T310");
        arrayList8.add("T315");
        arrayList9.add("S200B");
        arrayList9.add("S200D");
        arrayList9.add("S210");
        arrayList9.add("S220");
        arrayList9.add("S500");
        arrayList9.add("S500D");
        arrayList9.add("S505");
        arrayList9.add("S505D");
        arrayList10.add("E100");
        arrayList11.add("RV30 Plus");
        arrayList11.add("RV30");
        arrayList11.add("RV10 Plus");
        arrayList11.add("RV10");
        arrayList11.add("RV10 Lite");
        arrayList12.add(DeviceRegistry.Hub.KH100);
        arrayList13.add(DeviceRegistry.Energy.KE100);
        arrayList13.add(DeviceRegistry.Energy.KE110);
        arrayList14.add(DeviceRegistry.SmartPlug.KP125M);
        arrayList14.add(DeviceRegistry.SmartPlug.EP40M);
        arrayList14.add(DeviceRegistry.SmartPlug.EP25);
        arrayList15.add(DeviceRegistry.SmartPlug.KS205);
        arrayList15.add(DeviceRegistry.SmartPlug.KS225);
        arrayList15.add(DeviceRegistry.SmartPlug.KS240);
        arrayList15.add(DeviceRegistry.SmartPlug.HS200);
        arrayList15.add(DeviceRegistry.SmartPlug.HS220);
    }

    private static boolean A(String str) {
        return f55547k.contains(str);
    }

    public static boolean B(String str) {
        if (str == null) {
            return false;
        }
        String strH = r.h(str);
        return TextUtils.equals(strH, DeviceRegistry.SmartPlug.EP25) || TextUtils.equals(strH, DeviceRegistry.SmartPlug.HS200) || TextUtils.equals(strH, DeviceRegistry.SmartPlug.HS220);
    }

    private static boolean C(String str) {
        return f55544h.contains(str);
    }

    private static boolean D(String str) {
        return f55539c.contains(str) || f55550n.contains(str);
    }

    private static boolean E(String str) {
        return f55545i.contains(str) || f55551o.contains(str);
    }

    private static boolean F(String str) {
        return f55546j.contains(str);
    }

    public static List<String> a() {
        return f55541e;
    }

    public static List<String> b() {
        return f55537a;
    }

    public static List<String> c() {
        return f55538b;
    }

    public static List<String> d() {
        return f55543g;
    }

    public static List<String> e() {
        return f55540d;
    }

    public static List<String> f() {
        return f55542f;
    }

    public static List<String> g() {
        return f55539c;
    }

    public static List<String> h() {
        return f55547k;
    }

    public static List<String> i() {
        return f55544h;
    }

    public static List<String> j() {
        return f55545i;
    }

    public static List<String> k() {
        return f55548l;
    }

    public static List<String> l() {
        return f55550n;
    }

    public static List<String> m() {
        return f55551o;
    }

    public static List<String> n() {
        return f55549m;
    }

    public static List<String> o() {
        return f55546j;
    }

    public static void p(@NonNull Activity activity, String str) {
        Intent intent = new Intent();
        intent.setClass(activity, D(str) ? ("P105".equals(str) && n0.b()) ? PSEOnBoardingTipsActivity.class : y.s(str) ? SoftApPlugGuideActivity.class : BleAddPlugActivity.class : null);
        intent.putExtra("device_model", str);
        intent.setFlags(67108864);
        activity.startActivity(intent);
    }

    private static void q(Activity activity, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("device", str);
        Intent intent = new Intent(activity, (Class<?>) CameraOnBoardingV2Activity.class);
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static boolean r(Activity activity, String str) {
        if (v(str) || w(str)) {
            s.e(q.j(str).getDeviceType(), str);
            if (yc0.c.n(str) || yc0.c.o(str)) {
                uo.g.r();
                SubGOnBoardingActivity.si(activity, str);
                return true;
            }
            if ("C720".equals(str)) {
                CameraC720InstallGuideActivity.rh(activity, str, true);
                return true;
            }
            q(activity, str);
            return true;
        }
        if (D(str)) {
            if ("P105".equals(str) && n0.b()) {
                PSEOnBoardingTipsActivity.gh(activity, str);
                return true;
            }
            if (y.s(str)) {
                SoftApPlugGuideActivity.Kh(activity, str);
                return true;
            }
            BleAddPlugActivity.sh(activity, str);
            return true;
        }
        if (u(str)) {
            SoftAPBulbGuideFirstActivity.hh(activity, str);
            return true;
        }
        if (z(str)) {
            LightStripConnectPartsGuideActivity.eh(activity, str);
            return true;
        }
        if (y(str)) {
            uo.g.p();
            s.e(EnumDeviceType.TAPO_HUB.getDeviceType(), str);
            if (yc0.c.h(str)) {
                q(activity, str);
                return true;
            }
            SoftApCommonGuideActivity.Hh(activity, str);
            return true;
        }
        if (E(str)) {
            if (!com.tplink.iot.devices.wifiswitch.utils.a.l(str)) {
                SubGOnBoardingActivity.si(activity, str);
            } else if (com.tplink.iot.devices.wifiswitch.utils.a.j(str)) {
                WiFiSwitchInstallGuideKasaStyleActivity.rh(activity, str);
            } else if (com.tplink.iot.devices.wifiswitch.utils.a.i(str)) {
                WiFiSwitchKS240InstallGuideActivity.rh(activity, str);
            } else {
                WiFiSwitchInstallGuideActivity.rh(activity, str);
            }
            return true;
        }
        if (C(str) || F(str)) {
            SubGOnBoardingActivity.si(activity, str);
            return true;
        }
        if (A(str)) {
            RobotSetupActivity.Vh(activity, str);
            return true;
        }
        w.t(activity, str);
        return true;
    }

    public static void s(@Nullable Activity activity, String str) {
        if (activity == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            t(activity);
            return;
        }
        String strH = r.h(str);
        qb0.a.e("original deviceModel=" + str);
        qb0.a.e("pure deviceModel=" + strH);
        if (r(activity, strH)) {
            return;
        }
        t(activity);
    }

    private static void t(@NonNull Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) SelectCategoryV2Activity.class));
    }

    private static boolean u(String str) {
        return f55541e.contains(str);
    }

    private static boolean v(String str) {
        return f55537a.contains(str);
    }

    private static boolean w(String str) {
        return f55538b.contains(str);
    }

    public static boolean x(String str) {
        if (str == null) {
            return false;
        }
        return w.h().contains(str) || B(str);
    }

    private static boolean y(String str) {
        return f55543g.contains(str);
    }

    private static boolean z(String str) {
        return f55542f.contains(str);
    }
}
