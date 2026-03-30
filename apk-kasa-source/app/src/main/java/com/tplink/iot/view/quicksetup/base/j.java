package com.tplink.iot.view.quicksetup.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.wifi.ScanResult;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.feedback.DeviceTypeListActivity;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.FurtherSelectDeviceModelActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapoiotapi.repository.parent.QuickSetupRepository;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentExtraInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import g80.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import uo.s;

/* JADX INFO: compiled from: QuickSetupUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class a implements w0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f55574a;

        a(Activity activity) {
            this.f55574a = activity;
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            g0.f(this.f55574a, "XP2ePdLatwg");
        }
    }

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class b implements w0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f55575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f55576b;

        b(Activity activity, String str) {
            this.f55575a = activity;
            this.f55576b = str;
        }

        @Override // com.tplink.iot.Utils.w0.h
        public void a() {
            if (m.i()) {
                j.K(this.f55575a, this.f55576b);
            } else {
                j.J(this.f55575a, this.f55576b);
            }
        }
    }

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class c implements w0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f55577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f55578b;

        c(Activity activity, String str) {
            this.f55577a = activity;
            this.f55578b = str;
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            if (m.i()) {
                j.K(this.f55577a, this.f55578b);
            } else {
                j.J(this.f55577a, this.f55578b);
            }
        }
    }

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class d implements w0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f55579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f55580b;

        d(Activity activity, String str) {
            this.f55579a = activity;
            this.f55580b = str;
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            if (m.i()) {
                j.K(this.f55579a, this.f55580b);
            } else {
                j.J(this.f55579a, this.f55580b);
            }
        }
    }

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class e implements w0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f55581a;

        e(Activity activity) {
            this.f55581a = activity;
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            j.L(this.f55581a);
        }
    }

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class f implements w0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceModel f55582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f55583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TDPCameraDevice f55584c;

        f(DeviceModel deviceModel, Activity activity, TDPCameraDevice tDPCameraDevice) {
            this.f55582a = deviceModel;
            this.f55583b = activity;
            this.f55584c = tDPCameraDevice;
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            DeviceModel deviceModel = this.f55582a;
            g0.f(this.f55583b, (deviceModel == DeviceModel.CAMERA_C310 || deviceModel == DeviceModel.CAMERA_C320WS || deviceModel == DeviceModel.CAMERA_TC65) ? j.n() : j.m(deviceModel));
            uo.g.o(this.f55584c);
        }
    }

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class g implements w0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f55585a;

        g(Activity activity) {
            this.f55585a = activity;
        }

        @Override // com.tplink.iot.Utils.w0.h
        public void a() {
            j.L(this.f55585a);
        }
    }

    /* JADX INFO: compiled from: QuickSetupUtils.java */
    class h implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2.d f55586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentActivity f55587b;

        h(TPMaterialDialogV2.d dVar, FragmentActivity fragmentActivity) {
            this.f55586a = dVar;
            this.f55587b = fragmentActivity;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            TPMaterialDialogV2.d dVar = this.f55586a;
            if (dVar != null) {
                dVar.onClick(view);
            }
            j.N(this.f55587b);
        }
    }

    public static int A(QuickSetupComponentResult quickSetupComponentResult) {
        return o(quickSetupComponentResult, "iot_cloud");
    }

    public static int B(QuickSetupComponentResult quickSetupComponentResult) {
        return o(quickSetupComponentResult, "quick_setup");
    }

    public static List<ScanResult> C(List<ScanResult> list, EnumDeviceType enumDeviceType, String str) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ScanResult scanResult = list.get(i11);
                if (scanResult != null && W(scanResult.SSID, enumDeviceType, str)) {
                    arrayList.add(scanResult);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList.size() > 0) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (!arrayList3.contains(((ScanResult) arrayList.get(i12)).SSID)) {
                    arrayList3.add(((ScanResult) arrayList.get(i12)).SSID);
                    arrayList2.add((ScanResult) arrayList.get(i12));
                }
            }
        }
        return arrayList2;
    }

    public static List<ScanResult> D(List<ScanResult> list, String str) {
        return C(list, ix.b.l(str), str);
    }

    public static int E(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID);
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int F(QuickSetupComponentResult quickSetupComponentResult) {
        return o(quickSetupComponentResult, "sunrise_sunset");
    }

    public static void G(Activity activity, Class cls, QuickSetupInfoBean quickSetupInfoBean, QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        if (activity == null || cls == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", quickSetupInfoBean);
        if (quickSetupDeviceInfoBean != null) {
            bundle.putSerializable("device_info", quickSetupDeviceInfoBean);
        }
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static void H(Activity activity, Class cls, QuickSetupInfoBean quickSetupInfoBean, WirelessInfoParams wirelessInfoParams) {
        if (activity == null || cls == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", quickSetupInfoBean);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static void I(Activity activity, Class cls, QuickSetupInfoBean quickSetupInfoBean, WirelessInfoParams wirelessInfoParams, int i11) {
        if (activity == null || cls == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", quickSetupInfoBean);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, i11);
    }

    public static void J(Activity activity, String str) {
        String string;
        String deviceType;
        String str2;
        if (activity == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strH = r.h(str);
        Resources resources = activity.getResources();
        if (strH.equals("P100")) {
            str2 = "https://www.tapo.com/app/#/faqDetail/31?locale=" + kt.d.g();
            string = resources.getString(R.string.plug) + SSLClient.WHITE_SPACE + resources.getString(R.string.plug_p100);
            deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
        } else if (strH.equals("P105")) {
            str2 = "https://www.tapo.com/app/#/faqDetail/91?locale=" + kt.d.g();
            string = resources.getString(R.string.plug) + SSLClient.WHITE_SPACE + resources.getString(R.string.plug_p105);
            deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
        } else {
            if (strH.equals("P110")) {
                string = resources.getString(R.string.plug) + SSLClient.WHITE_SPACE + resources.getString(R.string.plug_p110);
                deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.g().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqDetail/31?locale=" + kt.d.g();
                string = resources.getString(R.string.plug) + SSLClient.WHITE_SPACE + strH;
                deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
            } else if (strH.equals(DeviceRegistry.SmartPlug.KP125M) || strH.equals(DeviceRegistry.SmartPlug.EP25)) {
                string = resources.getString(R.string.plug) + SSLClient.WHITE_SPACE + resources.getString(R.string.plug_kp125m);
                deviceType = EnumDeviceType.TAPO_REMODEL_KASA_PLUG.getDeviceType();
            } else if (strH.equals("L510")) {
                str2 = "https://www.tapo.com/app/#/faqDetail/204?folder=faqdetail2&locale=" + kt.d.g();
                string = resources.getString(R.string.smart_bulb) + SSLClient.WHITE_SPACE + resources.getString(R.string.bulb_l510);
                deviceType = EnumDeviceType.TAPO_BULB.getDeviceType();
            } else if (strH.equals("L520")) {
                str2 = "https://www.tapo.com/app/#/faqDetail/204?folder=faqdetail2&locale=" + kt.d.g();
                string = resources.getString(R.string.smart_bulb) + SSLClient.WHITE_SPACE + resources.getString(R.string.bulb_l520);
                deviceType = EnumDeviceType.TAPO_BULB.getDeviceType();
            } else if (strH.equals("L530")) {
                str2 = "https://www.tapo.com/app/#/faqDetail/92?locale=" + kt.d.g();
                string = resources.getString(R.string.smart_bulb) + SSLClient.WHITE_SPACE + resources.getString(R.string.bulb_l530);
                deviceType = EnumDeviceType.TAPO_BULB.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.a().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqDetail/204?folder=faqdetail2&locale=" + kt.d.g();
                string = resources.getString(R.string.smart_bulb) + SSLClient.WHITE_SPACE + strH;
                deviceType = EnumDeviceType.TAPO_BULB.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.f().contains(strH)) {
                string = resources.getString(R.string.smart_light_strip) + SSLClient.WHITE_SPACE + strH;
                deviceType = EnumDeviceType.TAPO_BULB.getDeviceType();
                str2 = "https://www.tp-link.com/support/faq/3112/";
            } else if (com.tplink.iot.view.quicksetup.base.d.d().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqList2?categoryType=" + resources.getString(R.string.hub_param) + kt.d.a();
                string = resources.getString(R.string.iot_hubs);
                deviceType = EnumDeviceType.TAPO_HUB.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.i().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqList2?categoryType=" + resources.getString(R.string.sensor_param) + kt.d.a();
                string = resources.getString(R.string.iot_sensors);
                deviceType = EnumDeviceType.TAPO_SENSOR.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.j().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqList2?categoryType=" + resources.getString(R.string.switch_param) + kt.d.a();
                string = resources.getString(R.string.iot_switches);
                deviceType = EnumDeviceType.TAPO_SWITCH.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.m().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqList2?categoryType=" + resources.getString(R.string.switch_param) + kt.d.a();
                string = resources.getString(R.string.iot_switches);
                deviceType = EnumDeviceType.TAPO_SWITCH.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.b().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqList2?categoryType=" + resources.getString(R.string.camera_param) + kt.d.a();
                string = resources.getString(R.string.iot_cameras);
                deviceType = EnumDeviceType.TAPO_CAMERA.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.c().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqList2?categoryType=" + resources.getString(R.string.camera_param) + kt.d.a();
                string = resources.getString(R.string.iot_doorbells);
                deviceType = EnumDeviceType.TAPO_DOORBELL.getDeviceType();
            } else if (com.tplink.iot.view.quicksetup.base.d.h().contains(strH)) {
                str2 = "https://www.tapo.com/app/#/faqList2?categoryType=" + resources.getString(R.string.robot_vac_param) + kt.d.a();
                string = resources.getString(R.string.iot_robot_vacuums);
                deviceType = EnumDeviceType.ROBOVAC.getDeviceType();
            } else {
                str2 = null;
                string = null;
                deviceType = null;
            }
            str2 = "https://www.tp-link.com/support/faq/2985/";
        }
        if (TextUtils.isEmpty(str2)) {
            L(activity);
        } else {
            HelpAndFeedbackActivity.lh(activity, str2, string, deviceType, strH);
        }
    }

    public static void K(Activity activity, String str) {
        FeedbackActivity.Hh(activity, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) DeviceTypeListActivity.class));
    }

    public static void M(Context context, String str) {
        Intent intentKh = FurtherSelectDeviceModelActivity.kh(context, str);
        intentKh.setFlags(67108864);
        context.startActivity(intentKh);
    }

    public static void N(FragmentActivity fragmentActivity) {
        Intent intent = new Intent(fragmentActivity, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        fragmentActivity.startActivity(intent);
        fragmentActivity.finish();
    }

    public static void O(Activity activity) {
        InputMethodManager inputMethodManager;
        if (activity == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || !inputMethodManager.isActive() || activity.getCurrentFocus() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
    }

    public static void P(final Activity activity, final View view) {
        if (activity == null || view == null) {
            return;
        }
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        final int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        window.getDecorView().setSystemUiVisibility(systemUiVisibility | 1024 | 256);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        final int i11 = layoutParams.height;
        final int paddingTop = view.getPaddingTop();
        layoutParams.height += E(activity);
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + E(activity), view.getPaddingRight(), view.getPaddingBottom());
        final View decorView = activity.getWindow().getDecorView();
        decorView.post(new Runnable() { // from class: com.tplink.iot.view.quicksetup.base.h
            @Override // java.lang.Runnable
            public final void run() {
                j.h0(decorView, activity, systemUiVisibility, view, i11, paddingTop);
            }
        });
    }

    public static void Q(Activity activity) {
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 256);
    }

    public static boolean R(QuickSetupInfoBean quickSetupInfoBean) {
        return quickSetupInfoBean != null && k(quickSetupInfoBean.getComponentResult()) > 0;
    }

    public static boolean S(String str) {
        return !TextUtils.isEmpty(str) && str.matches("Tapo_Bulb_[A-Fa-f0-9]{4}");
    }

    public static boolean T(String str) {
        return str != null && str.equals(r());
    }

    public static boolean U(String str, String str2) {
        return X(str, str2);
    }

    public static boolean V(Integer num, Integer num2) {
        if (num == null || num2 == null) {
            return false;
        }
        return (-1800000 <= num.intValue() && num.intValue() <= 1800000 && -900000 <= num2.intValue() && num2.intValue() <= 900000) && (num2.intValue() != 0 || num.intValue() != 0);
    }

    private static boolean W(String str, EnumDeviceType enumDeviceType, String str2) {
        String str3;
        String str4 = (enumDeviceType.isKasa() || enumDeviceType.isTapoRemodelKasaType()) ? "Kasa_%s_[A-Fa-f0-9]{4}" : "Tapo_%s_[A-Fa-f0-9]{4}";
        if (EnumDeviceType.TAPO_PLUG == enumDeviceType || EnumDeviceType.TAPO_REMODEL_KASA_PLUG == enumDeviceType) {
            str3 = "Plug";
        } else {
            str3 = "Bulb";
            if (EnumDeviceType.TAPO_BULB == enumDeviceType) {
                if (jr.b.i(str2)) {
                    str3 = "Light Strip";
                }
            } else if (EnumDeviceType.TAPO_HUB == enumDeviceType || EnumDeviceType.TAPO_REMODEL_KASA_HUB == enumDeviceType) {
                str3 = "Hub";
            } else if (EnumDeviceType.TAPO_SWITCH == enumDeviceType || EnumDeviceType.TAPO_REMODEL_KASA_SWITCH == enumDeviceType) {
                str3 = "Switch";
            }
        }
        return !TextUtils.isEmpty(str) && str.matches(String.format(str4, str3));
    }

    public static boolean X(String str, String str2) {
        return W(str, ix.b.l(str2), str2);
    }

    private static boolean Y(Activity activity) {
        Display defaultDisplay = activity.getWindow().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        View decorView = activity.getWindow().getDecorView();
        if (2 == activity.getResources().getConfiguration().orientation) {
            if (point.x != decorView.findViewById(android.R.id.content).getWidth()) {
                return true;
            }
        } else {
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            if (rect.bottom != point.y) {
                return true;
            }
        }
        return false;
    }

    public static boolean Z(String str) {
        return !TextUtils.isEmpty(str) && str.matches("Tapo_Plug_[A-Fa-f0-9]{4}");
    }

    public static boolean a0(Context context) {
        PowerManager powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
        if (powerManager != null) {
            return powerManager.isPowerSaveMode();
        }
        return false;
    }

    public static boolean b0(String str, String str2) {
        if (str2 != null) {
            if (str2.equals(SSLClient.DOUBLE_QUOTATION + str + SSLClient.DOUBLE_QUOTATION)) {
                return true;
            }
        }
        return false;
    }

    public static boolean c0(String str) {
        return com.tplink.iot.view.quicksetup.base.d.B(str);
    }

    public static boolean d0(QuickSetupInfoBean quickSetupInfoBean) {
        return quickSetupInfoBean != null && A(quickSetupInfoBean.getComponentResult()) > 0;
    }

    public static boolean e0(QuickSetupInfoBundle quickSetupInfoBundle) {
        return quickSetupInfoBundle != null && A(quickSetupInfoBundle.getComponentResult()) > 0;
    }

    public static void f(Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(attributes);
        }
    }

    public static boolean f0(CommonQuickSetupBean commonQuickSetupBean) {
        return commonQuickSetupBean != null && A(commonQuickSetupBean.getComponentResult()) > 0;
    }

    public static void g(Activity activity, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = E(activity);
        view.setLayoutParams(layoutParams);
    }

    public static boolean g0(QuickSetupInfoBean quickSetupInfoBean) {
        return quickSetupInfoBean != null && F(quickSetupInfoBean.getComponentResult()) > 0;
    }

    private static boolean h(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        int i12 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i12 - displayMetrics2.widthPixels > 0 || i11 - displayMetrics2.heightPixels > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h0(View view, Activity activity, int i11, View view2, int i12, int i13) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        if (rect.top == 0) {
            Window window = activity.getWindow();
            window.clearFlags(Integer.MIN_VALUE);
            window.addFlags(67108864);
            view.setVisibility(i11);
            view2.getLayoutParams().height = i12;
            view2.setPadding(view2.getPaddingLeft(), i13, view2.getPaddingRight(), view2.getPaddingBottom());
        }
    }

    public static boolean i(String str, String str2) {
        if (!vb0.b.c(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        if (str2.length() >= 8 && str2.length() <= 64) {
            return vb0.b.b(str2);
        }
        return false;
    }

    public static void j(QuickSetupInfoBean quickSetupInfoBean) {
        if (quickSetupInfoBean == null || quickSetupInfoBean.getDeviceIdMD5() == null) {
            return;
        }
        ((QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(quickSetupInfoBean.getDeviceIdMD5(), QuickSetupRepository.class)).C1();
    }

    public static void j0(QuickSetupInfoBean quickSetupInfoBean, String str) {
        if (quickSetupInfoBean != null) {
            s.i(quickSetupInfoBean.getDeviceType(), quickSetupInfoBean.getDeviceModel(), str);
        }
    }

    public static int k(QuickSetupComponentResult quickSetupComponentResult) {
        return o(quickSetupComponentResult, "ble_whole_setup");
    }

    public static void k0(Activity activity, TextView textView, DeviceModel deviceModel, TDPCameraDevice tDPCameraDevice) {
        p0(activity, textView, deviceModel, tDPCameraDevice);
    }

    public static int l(Activity activity) {
        Resources resources = activity.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", AppPlatform.ANDROID);
        boolean z11 = 1 == activity.getResources().getConfiguration().orientation;
        if (identifier > 0 && z11 && h(activity) && Y(activity)) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void l0(Activity activity, int i11) {
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(activity.getResources().getColor(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(DeviceModel deviceModel) {
        return t.b() ? (deviceModel == DeviceModel.CAMERA_C100 || deviceModel == DeviceModel.CAMERA_C110 || deviceModel == DeviceModel.CAMERA_C200 || deviceModel == DeviceModel.CAMERA_C210 || deviceModel == DeviceModel.CAMERA_TC70) ? "OCI_HUkCINs" : "lNIPpRBnt4s" : "lNIPpRBnt4s";
    }

    public static void m0(final Activity activity, TextView textView) {
        if (activity == null || textView == null) {
            return;
        }
        String string = activity.getString(R.string.quicksetup_common_contact_us_end);
        w0.g(textView, activity.getString(R.string.quicksetup_common_contact_us_problem, string), string, ContextCompat.getColor(activity, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.quicksetup.base.i
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                j.L(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String n() {
        return t.b() ? "Ib7m7fBpewE" : "jff3lyZkGis";
    }

    public static void n0(Activity activity, TextView textView, String str) {
        o0(activity, textView, str, null, null);
    }

    private static int o(QuickSetupComponentResult quickSetupComponentResult, String str) {
        List<QuickSetupComponentBean> componentList;
        if (quickSetupComponentResult == null || (componentList = quickSetupComponentResult.getComponentList()) == null || componentList.isEmpty()) {
            return 0;
        }
        return p(q(componentList), str);
    }

    public static void o0(Activity activity, TextView textView, String str, @Nullable w0.i iVar, @Nullable w0.i iVar2) {
        if (activity == null || textView == null) {
            return;
        }
        if (t.b() && "P100".equals(str)) {
            w0.k(activity, textView, R.string.onboarding_fail_faq_tips, activity.getString(R.string.onboarding_video_guide), activity.getString(R.string.quicksetup_common_contact_us_end), ContextCompat.getColor(activity, R.color.common_iot_purple), ContextCompat.getColor(activity, R.color.common_iot_purple), new a(activity), new b(activity, str));
            return;
        }
        String upperCase = activity.getString(R.string.quicksetup_common_contact_us_end).toUpperCase();
        String string = activity.getString(R.string.quicksetup_common_contact_us_problem, upperCase);
        if (m.i()) {
            w0.g(textView, string, upperCase, ContextCompat.getColor(activity, R.color.common_iot_main_blue), new c(activity, str));
        } else {
            w0.g(textView, string, upperCase, ContextCompat.getColor(activity, R.color.common_iot_purple), new d(activity, str));
        }
    }

    private static int p(HashMap<String, Integer> map, String str) {
        Integer num;
        if (map == null || TextUtils.isEmpty(str) || !map.containsKey(str) || (num = map.get(str)) == null) {
            return 0;
        }
        return Math.max(num.intValue(), 0);
    }

    private static void p0(Activity activity, TextView textView, DeviceModel deviceModel, TDPCameraDevice tDPCameraDevice) {
        if (activity == null || textView == null) {
            return;
        }
        String string = activity.getString(R.string.onboarding_video_guide);
        String string2 = activity.getString(R.string.quicksetup_common_contact_us_end);
        if (deviceModel == DeviceModel.CAMERA_C500 || deviceModel == DeviceModel.CAMERA_C720) {
            w0.j(textView, activity.getString(R.string.quicksetup_common_contact_us_problem), string2, ContextCompat.getColor(activity, R.color.common_iot_purple), new e(activity));
        } else {
            w0.k(activity, textView, R.string.onboarding_fail_faq_tips, string, string2, ContextCompat.getColor(activity, R.color.common_iot_purple), ContextCompat.getColor(activity, R.color.common_iot_purple), new f(deviceModel, activity, tDPCameraDevice), new g(activity));
        }
    }

    private static HashMap<String, Integer> q(List<QuickSetupComponentBean> list) {
        HashMap<String, Integer> map = new HashMap<>();
        if (list != null && list.size() > 0) {
            for (QuickSetupComponentBean quickSetupComponentBean : list) {
                map.put(quickSetupComponentBean.getId(), Integer.valueOf(quickSetupComponentBean.getVerCode()));
            }
        }
        return map;
    }

    public static void q0(FragmentActivity fragmentActivity, TPMaterialDialogV2.d dVar) {
        r0(fragmentActivity, dVar);
    }

    public static String r() {
        int i11;
        String strL = wc0.i.k().l();
        if (strL == null || strL.isEmpty()) {
            return "";
        }
        if ("<unknown ssid>".equals(strL)) {
            return "<unknown ssid>";
        }
        int length = strL.length();
        return (length > 2 && strL.indexOf(SSLClient.DOUBLE_QUOTATION) == 0 && strL.lastIndexOf(SSLClient.DOUBLE_QUOTATION) == (i11 = length - 1)) ? strL.substring(1, i11) : strL;
    }

    private static TPMaterialDialogV2 r0(FragmentActivity fragmentActivity, TPMaterialDialogV2.d dVar) {
        if (fragmentActivity == null || fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
            return null;
        }
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(fragmentActivity).j(fragmentActivity.getString(R.string.quicksetup_quit_message_exit)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_plug_exit, R.color.common_iot_main_blue, new h(dVar, fragmentActivity)).g(8, 8).setCancelable(false).c(false).create();
        tPMaterialDialogV2Create.show();
        return tPMaterialDialogV2Create;
    }

    @NonNull
    public static String s(CommonQuickSetupBean commonQuickSetupBean) {
        String deviceIdMD5 = commonQuickSetupBean != null ? commonQuickSetupBean.getDeviceIdMD5() : "";
        return !TextUtils.isEmpty(deviceIdMD5) ? deviceIdMD5 : "";
    }

    public static TPMaterialDialogV2 s0(FragmentActivity fragmentActivity) {
        return t0(fragmentActivity, null);
    }

    public static String t(QuickSetupInfoBean quickSetupInfoBean) {
        QuickSetupComponentResult componentResult;
        QuickSetupComponentExtraInfoBean extraInfo;
        if (quickSetupInfoBean == null || (componentResult = quickSetupInfoBean.getComponentResult()) == null || (extraInfo = componentResult.getExtraInfo()) == null) {
            return null;
        }
        return extraInfo.getDeviceModel();
    }

    public static TPMaterialDialogV2 t0(FragmentActivity fragmentActivity, TPMaterialDialogV2.d dVar) {
        return r0(fragmentActivity, dVar);
    }

    public static String u(CommonQuickSetupBean commonQuickSetupBean) {
        QuickSetupComponentResult componentResult;
        QuickSetupComponentExtraInfoBean extraInfo;
        if (commonQuickSetupBean == null || (componentResult = commonQuickSetupBean.getComponentResult()) == null || (extraInfo = componentResult.getExtraInfo()) == null) {
            return null;
        }
        return extraInfo.getDeviceModel();
    }

    public static void u0(Activity activity) {
        InputMethodManager inputMethodManager;
        if (activity == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || !inputMethodManager.isActive() || activity.getCurrentFocus() == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 2);
    }

    @Nullable
    public static String v(@Nullable QuickSetupComponentResult quickSetupComponentResult) {
        QuickSetupComponentExtraInfoBean extraInfo;
        if (quickSetupComponentResult == null || (extraInfo = quickSetupComponentResult.getExtraInfo()) == null) {
            return null;
        }
        return extraInfo.getDeviceModel();
    }

    public static EnumDeviceType w(CommonQuickSetupBean commonQuickSetupBean) {
        QuickSetupComponentResult componentResult;
        QuickSetupComponentExtraInfoBean extraInfo;
        if (commonQuickSetupBean == null || (componentResult = commonQuickSetupBean.getComponentResult()) == null || (extraInfo = componentResult.getExtraInfo()) == null) {
            return null;
        }
        return EnumDeviceType.fromType(extraInfo.getDeviceType());
    }

    @Nullable
    public static String x(QuickSetupInfoBean quickSetupInfoBean) {
        QuickSetupComponentResult componentResult;
        QuickSetupComponentExtraInfoBean extraInfo;
        if (quickSetupInfoBean == null || (componentResult = quickSetupInfoBean.getComponentResult()) == null || (extraInfo = componentResult.getExtraInfo()) == null) {
            return null;
        }
        return extraInfo.getDeviceType();
    }

    public static int y(QuickSetupComponentResult quickSetupComponentResult) {
        return o(quickSetupComponentResult, "firmware");
    }

    public static int z(QuickSetupComponentResult quickSetupComponentResult) {
        return o(quickSetupComponentResult, "inherit");
    }
}
