package com.tplink.libbaseui.base.utils;

import android.text.TextUtils;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ChargeFuncType;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.ServiceList;
import com.tplink.libtapocameranetwork.model.TapoCareList;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.PrivacyType;
import java.util.ArrayList;

/* JADX INFO: compiled from: TapoCareUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f64270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f64271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f64272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f64273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f64274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f64275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f64276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f64277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f64278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f64279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f64280k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f64281l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f64282m;

    /* JADX INFO: compiled from: TapoCareUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f64283a;

        static {
            int[] iArr = new int[PrivacyType.values().length];
            f64283a = iArr;
            try {
                iArr[PrivacyType.DAILY_SUMMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64283a[PrivacyType.WEEKLY_REPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64283a[PrivacyType.COMING_LATER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        String strV = q10.a.v();
        f64270a = strV;
        f64271b = strV + "/tapo_app/#/";
        f64272c = strV + "/tapo_app/#/tapolist";
        f64273d = strV + "/tapo_app/#/intro/subscribe/";
        f64274e = strV + "/tapo_app/#/intro/trial/";
        f64275f = strV + "/tapo_app/#/reselect-devices";
        f64276g = strV + "/tapo_app/#/trialCancel";
        f64277h = strV + "/tapo_app/#/comparePlan";
        f64278i = strV + "/tapo_app/#/promotions";
        f64279j = strV + "/tapo_app/#/privacy/weekly";
        f64280k = strV + "/tapo_app/#/privacy/daily";
        f64281l = strV + "/tapo_app/#/comingLater";
        f64282m = strV + "/tapo_app/#/weeklyReport";
    }

    public static String A(String str, String str2) {
        return f64273d + z() + yz.a.a() + "&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    public static String B(String str, String str2) {
        return f64274e + z() + yz.a.a() + "&allowPurchase=YES&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    public static String C(String str, int i11) {
        return f64275f + v() + yz.a.a() + "&orderId=" + str + "&newDeviceNum=" + i11;
    }

    public static String D() {
        return f64272c + v() + yz.a.a();
    }

    public static String E() {
        return f64282m + v() + yz.a.a();
    }

    private static String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("termID=");
        sb2.append(com.tplink.libbaseui.base.core.h.f64140b);
        sb2.append("&ospf=");
        sb2.append(com.tplink.libbaseui.base.core.h.f64141c);
        sb2.append("&appName=");
        sb2.append(com.tplink.libbaseui.base.core.h.f64143e);
        sb2.append("&appVer=");
        sb2.append(com.tplink.libbaseui.base.core.h.f64142d);
        sb2.append("&kasaSupport=1&netType=wifi&platform=android&supportManage=YES&lang=");
        sb2.append(g80.t.d());
        sb2.append("&supportBasic=");
        sb2.append(yz.b.a() ? "YES" : "NO");
        sb2.append("&environment=");
        sb2.append(d());
        sb2.append("&usertoken=");
        return sb2.toString();
    }

    private static ArrayList<ChargeFuncType> b() {
        ArrayList<ChargeFuncType> arrayList = new ArrayList<>();
        arrayList.add(ChargeFuncType.PERSON_DETECTION);
        arrayList.add(ChargeFuncType.BABY_CRYING);
        arrayList.add(ChargeFuncType.VEHICLE_DETECTION);
        arrayList.add(ChargeFuncType.PET_DETECTION);
        arrayList.add(ChargeFuncType.RICH_NOTIFICATION);
        arrayList.add(ChargeFuncType.PRIVACY_MASK);
        arrayList.add(ChargeFuncType.MOTION_TRACKING);
        arrayList.add(ChargeFuncType.MEOW_DETECTION);
        arrayList.add(ChargeFuncType.BARK_DETECTION);
        arrayList.add(ChargeFuncType.ALARM_DETECTION);
        arrayList.add(ChargeFuncType.GLASS_DETECTION);
        arrayList.add(ChargeFuncType.EXPRESSION_DETECTION);
        arrayList.add(ChargeFuncType.HPR_DETECTION);
        return arrayList;
    }

    private static String c(String str) {
        Integer toWebCode;
        Integer toWebCode2;
        ServiceList serviceListC = g80.c.c(str);
        StringBuilder sb2 = new StringBuilder("&chargeFuncList=1");
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        if (cameraDevice == null) {
            return String.valueOf(sb2);
        }
        if (cameraDevice.getCameraComponent() != null) {
            CameraComponent cameraComponent = cameraDevice.getCameraComponent();
            if (!cameraComponent.isSupportSubscriptionService() || serviceListC == null) {
                for (ChargeFuncType chargeFuncType : b()) {
                    if (cameraComponent.hasComponent(ComponentType.fromComponentName(chargeFuncType.getComponentName())) && (toWebCode = ChargeFuncType.getToWebCode(chargeFuncType.getComponentName())) != null) {
                        sb2.append(SSLClient.COMMA);
                        sb2.append(toWebCode);
                    }
                }
            } else {
                for (TapoCareList tapoCareList : serviceListC.getFunctions()) {
                    if (!TextUtils.isEmpty(tapoCareList.getName()) && ComponentType.fromComponentName(tapoCareList.getName()).isTargetComponentVersionAPPSupport(tapoCareList.getVersion()) && (toWebCode2 = ChargeFuncType.getToWebCode(tapoCareList.getName())) != null) {
                        sb2.append(SSLClient.COMMA);
                        sb2.append(toWebCode2);
                    }
                }
            }
        }
        return String.valueOf(sb2);
    }

    private static String d() {
        return AppEnvironment.DIST;
    }

    public static String e(PrivacyType privacyType) {
        int i11 = a.f64283a[privacyType.ordinal()];
        return (i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : f64281l : f64279j : f64280k) + v() + yz.a.a();
    }

    public static String f() {
        return f64278i + v() + yz.a.a();
    }

    public static String g(String str, String str2) {
        return f64273d + i() + yz.a.a() + "&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    public static String h(String str, String str2) {
        return f64274e + i() + yz.a.a() + "&allowPurchase=YES&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    private static String i() {
        return "AIDetection?" + a();
    }

    public static String j() {
        return f64271b + v() + yz.a.a();
    }

    public static String k(String str, String str2) {
        return f64271b + v() + yz.a.a() + "&deviceId=" + str + "&deviceType=" + str2;
    }

    public static String l(String str, String str2) {
        return f64271b + v() + yz.a.a() + "&deviceId=" + str + "&deviceType=" + str2 + "&showIntroduction=YES";
    }

    public static String m(String str) {
        return f64277h + v() + yz.a.a() + "&deviceId=" + str;
    }

    private static String n() {
        return "CloudVideo?" + a();
    }

    public static String o(String str, String str2) {
        return f64273d + n() + yz.a.a() + "&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    public static String p() {
        return f64274e + n() + yz.a.a() + "&allowPurchase=YES&status=ok";
    }

    public static String q(String str, String str2) {
        return f64274e + n() + yz.a.a() + "&allowPurchase=YES&deviceId=" + str + c(ac0.a.h(str));
    }

    public static String r(String str, String str2) {
        return f64276g + v() + yz.a.a() + "&allowPurchase=YES&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    private static String s() {
        return "MotionTracking?" + a();
    }

    public static String t(String str, String str2) {
        return f64273d + s() + yz.a.a() + "&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    public static String u(String str, String str2) {
        return f64274e + s() + yz.a.a() + "&allowPurchase=YES&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    private static String v() {
        return "?" + a();
    }

    private static String w() {
        return "PrivacyMask?" + a();
    }

    public static String x(String str, String str2) {
        return f64273d + w() + yz.a.a() + "&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    public static String y(String str, String str2) {
        return f64274e + w() + yz.a.a() + "&allowPurchase=YES&deviceId=" + str + "&deviceType=" + str2 + c(ac0.a.h(str));
    }

    private static String z() {
        return "RichNotification?" + a();
    }
}
