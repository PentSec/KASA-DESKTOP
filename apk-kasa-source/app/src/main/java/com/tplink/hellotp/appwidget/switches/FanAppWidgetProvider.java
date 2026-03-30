package com.tplink.hellotp.appwidget.switches;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import com.tplink.libwidgetui.switchwidget.SwitchFanWidgetConfigureActivity;
import com.tplink.libwidgetui.view.WidgetClickActivity;
import df0.g;
import ed0.f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class FanAppWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10717b = "FanAppWidgetProvider";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f10718a;

    class a implements g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10721c;

        a(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10719a = context;
            this.f10720b = appWidgetManager;
            this.f10721c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                FanAppWidgetProvider.this.J(this.f10719a, this.f10720b, this.f10721c, EnumActionState.SUCCESS);
            } else {
                FanAppWidgetProvider.this.J(this.f10719a, this.f10720b, this.f10721c, EnumActionState.FAILURE);
            }
        }
    }

    class b implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10726d;

        b(int i11, Context context, AppWidgetManager appWidgetManager, int i12) {
            this.f10723a = i11;
            this.f10724b = context;
            this.f10725c = appWidgetManager;
            this.f10726d = i12;
        }

        @Override // df0.a
        public void run() throws Exception {
            qb0.a.d(FanAppWidgetProvider.f10717b, "setTapoDeviceSpeedLevel succ" + this.f10723a);
            FanAppWidgetProvider.this.J(this.f10724b, this.f10725c, this.f10726d, EnumActionState.SUCCESS);
        }
    }

    class c implements g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10730c;

        c(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10728a = context;
            this.f10729b = appWidgetManager;
            this.f10730c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d(FanAppWidgetProvider.f10717b, "setTapoDeviceSpeedLevel fail");
            FanAppWidgetProvider.this.J(this.f10728a, this.f10729b, this.f10730c, EnumActionState.FAILURE);
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10732a;

        static {
            int[] iArr = new int[EnumActionState.values().length];
            f10732a = iArr;
            try {
                iArr[EnumActionState.PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10732a[EnumActionState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10732a[EnumActionState.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f10733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10734b;

        e(Context context, int i11) {
            this.f10733a = context;
            this.f10734b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            FanAppWidgetProvider.I(this.f10733a, this.f10734b);
        }
    }

    private void A(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(zc0.d.text_error, context.getResources().getString(zc0.g.widgetui_error_not_login));
        int i12 = zc0.d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_sign_in));
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 0);
        remoteViews.setOnClickPendingIntent(i12, d(context, i11, intentC));
    }

    private void B(Context context, RemoteViews remoteViews, int i11, BaseALIoTDevice baseALIoTDevice, EnumActionState enumActionState) {
        qb0.a.d(f10717b, "setSpeedLevel");
        C(context, i11, remoteViews, zc0.d.speed_item_0, 1, "com.tplink.tapo.ACTION_ITEM0_CLICK");
        C(context, i11, remoteViews, zc0.d.speed_item_1, 2, "com.tplink.tapo.ACTION_ITEM1_CLICK");
        C(context, i11, remoteViews, zc0.d.speed_item_2, 3, "com.tplink.tapo.ACTION_ITEM2_CLICK");
        C(context, i11, remoteViews, zc0.d.speed_item_3, 4, "com.tplink.tapo.ACTION_ITEM3_CLICK");
    }

    private void C(Context context, int i11, RemoteViews remoteViews, int i12, int i13, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("com.tplink.tapo.EXTRA_SPEED_LEVEL_DATA", i13);
        Intent intentE = e(context, i11);
        intentE.setAction(str);
        intentE.putExtras(bundle);
        remoteViews.setOnClickPendingIntent(i12, g(context, i11, intentE));
    }

    private void D(RemoteViews remoteViews, Context context, BaseALIoTDevice baseALIoTDevice, int i11) {
        remoteViews.setTextViewText(zc0.d.text_title, baseALIoTDevice.getDeviceName());
        int iK = k(baseALIoTDevice);
        K(remoteViews, iK);
        remoteViews.setImageViewResource(zc0.d.iv_fan_type_indicator, l(iK));
        remoteViews.setImageViewBitmap(zc0.d.image_device, ad0.b.a(baseALIoTDevice.getDeviceIdMD5(), context));
        qb0.a.d(f10717b, "setupRemoteViewsForDeviceInfo " + baseALIoTDevice.getDeviceIcon());
    }

    private void E(RemoteViews remoteViews, Context context, BaseALIoTDevice baseALIoTDevice, int i11, EnumActionState enumActionState) {
        this.f10718a = context.getSharedPreferences(f10717b + "fan_view_SP", 0);
        y(context, remoteViews, i11);
        s(context, remoteViews, baseALIoTDevice);
        if (this.f10718a.getBoolean("SPEED_OR_SWITCH" + i11, false)) {
            remoteViews.setViewVisibility(zc0.d.view_speed_container, 4);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_fan, 0);
            AppWidgetManager.getInstance(context).updateAppWidget(i11, remoteViews);
        } else {
            remoteViews.setViewVisibility(zc0.d.view_speed_container, 0);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_fan, 4);
            B(context, remoteViews, i11, baseALIoTDevice, enumActionState);
        }
    }

    private void F(RemoteViews remoteViews, Context context, int i11) {
        Intent intentE = e(context, i11);
        intentE.setAction("com.tplink.tapo.ACTION_CHANGE_SPEED");
        remoteViews.setOnClickPendingIntent(zc0.d.iv_fan_type_indicator, g(context, i11, intentE));
    }

    private void G(RemoteViews remoteViews, int i11) {
        if (this.f10718a.getBoolean("SPEED_OR_SWITCH" + i11, false)) {
            remoteViews.setViewVisibility(zc0.d.view_speed_container, 4);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_fan, 0);
        } else {
            remoteViews.setViewVisibility(zc0.d.view_speed_container, 0);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_fan, 4);
        }
        remoteViews.setViewVisibility(zc0.d.iv_fan_type_indicator, 0);
        remoteViews.setViewVisibility(zc0.d.progress_view, 4);
        remoteViews.setViewVisibility(zc0.d.image_action_state, 4);
    }

    public static void H(Context context) {
        f.a(context, FanAppWidgetProvider.class);
    }

    public static void I(Context context, int i11) {
        f.b(context, FanAppWidgetProvider.class, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(Context context, AppWidgetManager appWidgetManager, int i11, EnumActionState enumActionState) {
        if (!j80.b.b()) {
            qb0.a.d(f10717b, "AppStateUtils.hasLoggedIn()=false");
            RemoteViews remoteViewsF = f(context);
            A(context, remoteViewsF, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF);
            return;
        }
        if (!ed0.b.j(context)) {
            qb0.a.d(f10717b, "no network!");
            RemoteViews remoteViewsF2 = f(context);
            x(context, remoteViewsF2, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF2);
            return;
        }
        String strQ = q(context, i11);
        if (ed0.b.i()) {
            RemoteViews remoteViewsF3 = f(context);
            v(context, remoteViewsF3, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF3);
            return;
        }
        String str = f10717b;
        qb0.a.d(str, "deviceIdMD5==" + strQ);
        if (strQ == null || !ed0.b.h(strQ)) {
            qb0.a.d(str, "Unable to find corresponding device for appWidgetId: " + i11);
            RemoteViews remoteViewsF4 = f(context);
            z(context, remoteViewsF4, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF4);
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strQ);
        if (baseALIoTDeviceW0 == null) {
            qb0.a.q(str, "iotDevice==null" + i11);
            return;
        }
        RemoteViews remoteViewsH = h(context);
        D(remoteViewsH, context, baseALIoTDeviceW0, i11);
        F(remoteViewsH, context, i11);
        w(context, remoteViewsH, i11);
        if (enumActionState.getValue().equals(EnumActionState.INITIAL.getValue())) {
            E(remoteViewsH, context, baseALIoTDeviceW0, i11, enumActionState);
        }
        r(context, remoteViewsH, i11, enumActionState);
        appWidgetManager.updateAppWidget(i11, remoteViewsH);
    }

    private void K(RemoteViews remoteViews, int i11) {
        if (i11 == 1) {
            remoteViews.setViewVisibility(zc0.d.speed_item_0_layer, 0);
            remoteViews.setViewVisibility(zc0.d.speed_item_1_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_2_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_3_layer, 8);
            return;
        }
        if (i11 == 2) {
            remoteViews.setViewVisibility(zc0.d.speed_item_0_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_1_layer, 0);
            remoteViews.setViewVisibility(zc0.d.speed_item_2_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_3_layer, 8);
            return;
        }
        if (i11 == 3) {
            remoteViews.setViewVisibility(zc0.d.speed_item_0_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_1_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_2_layer, 0);
            remoteViews.setViewVisibility(zc0.d.speed_item_3_layer, 8);
            return;
        }
        if (i11 != 4) {
            remoteViews.setViewVisibility(zc0.d.speed_item_0_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_1_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_2_layer, 8);
            remoteViews.setViewVisibility(zc0.d.speed_item_3_layer, 8);
            return;
        }
        remoteViews.setViewVisibility(zc0.d.speed_item_0_layer, 8);
        remoteViews.setViewVisibility(zc0.d.speed_item_1_layer, 8);
        remoteViews.setViewVisibility(zc0.d.speed_item_2_layer, 8);
        remoteViews.setViewVisibility(zc0.d.speed_item_3_layer, 0);
    }

    private Intent c(Context context, int i11) {
        Intent intent = new Intent();
        intent.setClass(context, WidgetClickActivity.class);
        return intent;
    }

    private PendingIntent d(Context context, int i11, Intent intent) {
        return PendingIntent.getActivity(context, ed0.a.a(), intent, ed0.b.c(134217728));
    }

    private Intent e(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) FanAppWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.putExtra("appWidgetId", i11);
        return intent;
    }

    private RemoteViews f(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_plug_bulb_devices_invalid : zc0.e.widget_plug_bulb_devices_invalid);
    }

    private PendingIntent g(Context context, int i11, Intent intent) {
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    private RemoteViews h(Context context) {
        return new RemoteViews(context.getPackageName(), zc0.e.kasa_widget_fan);
    }

    private EnumActionState i(Intent intent) {
        String stringExtra = intent.getStringExtra("com.tplink.kasa.EXTRA_ACTION_STATE");
        if (TextUtils.isEmpty(stringExtra)) {
            return EnumActionState.INITIAL;
        }
        EnumActionState enumActionStateFromValue = EnumActionState.fromValue(stringExtra);
        return enumActionStateFromValue == null ? EnumActionState.INITIAL : enumActionStateFromValue;
    }

    private int j(Intent intent) {
        return intent.getIntExtra("appWidgetId", -1);
    }

    private int k(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTWiFiSwitchDevice)) {
            return 0;
        }
        return ((IoTWiFiSwitchDevice) baseALIoTDevice.getLocalIoTDevice()).getFanSpeedLevel();
    }

    private int l(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? zc0.c.ic_fan_level_1 : zc0.c.ic_fan_level_4 : zc0.c.ic_fan_level_3 : zc0.c.ic_fan_level_2 : zc0.c.ic_fan_level_1;
    }

    private void m(Context context, Intent intent) {
        int iJ = j(intent);
        StringBuilder sb2 = new StringBuilder();
        String str = f10717b;
        sb2.append(str);
        sb2.append("fan_view_SP");
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(sb2.toString(), 0);
        this.f10718a = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (this.f10718a.getBoolean("SPEED_OR_SWITCH" + iJ, false)) {
            editorEdit.putBoolean("SPEED_OR_SWITCH" + iJ, false);
        } else {
            editorEdit.putBoolean("SPEED_OR_SWITCH" + iJ, true);
            z11 = true;
        }
        editorEdit.apply();
        qb0.a.d(str, "SPEED_OR_SWITCH =" + z11);
        if (iJ != -1) {
            J(context, AppWidgetManager.getInstance(context), iJ, EnumActionState.INITIAL);
            qb0.a.d(str, "handleListItemClickAction " + iJ);
        }
    }

    private void n(Context context, Intent intent) {
        int iJ = j(intent);
        if (iJ != -1) {
            J(context, AppWidgetManager.getInstance(context), iJ, i(intent));
            qb0.a.d(f10717b, "handleOnReceiveActionStateUpdate " + iJ);
        }
    }

    private void o(Context context, Intent intent, boolean z11) {
        qb0.a.d(f10717b, "handleOnReceiveClickActionOnOff " + z11);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        int iJ = j(intent);
        J(context, appWidgetManager, iJ, EnumActionState.PROGRESS);
        hd0.b.c(q(context, iJ), z11).o0(bf0.a.a()).t0(Boolean.FALSE).G(new a(context, appWidgetManager, iJ)).L0();
    }

    private void p(Context context, Intent intent) {
        int iJ = j(intent);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        String strQ = q(context, iJ);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strQ);
        J(context, appWidgetManager, iJ, EnumActionState.PROGRESS);
        if (baseALIoTDeviceW0 instanceof ALIoTDevice) {
            int intExtra = intent.getIntExtra("com.tplink.tapo.EXTRA_SPEED_LEVEL_DATA", 1);
            qb0.a.d(f10717b, "handleOnReceiveClickActionSpeedLevel " + intExtra);
            f30.d.m(strQ, intExtra).u(bf0.a.a()).m(new c(context, appWidgetManager, iJ)).l(new b(intExtra, context, appWidgetManager, iJ)).C();
        }
    }

    @Nullable
    private String q(Context context, int i11) {
        String strL = ed0.e.l(context, i11);
        if (TextUtils.isEmpty(strL)) {
            return null;
        }
        return ac0.a.h(strL);
    }

    private void r(Context context, RemoteViews remoteViews, int i11, EnumActionState enumActionState) {
        int i12 = d.f10732a[enumActionState.ordinal()];
        if (i12 == 1) {
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_fan, 4);
            remoteViews.setViewVisibility(zc0.d.view_speed_container, 4);
            remoteViews.setViewVisibility(zc0.d.iv_fan_type_indicator, 4);
            remoteViews.setViewVisibility(zc0.d.progress_view, 0);
            remoteViews.setViewVisibility(zc0.d.image_action_state, 4);
            return;
        }
        if (i12 != 2 && i12 != 3) {
            G(remoteViews, i11);
            return;
        }
        remoteViews.setViewVisibility(zc0.d.view_on_off_container_fan, 4);
        remoteViews.setViewVisibility(zc0.d.view_speed_container, 4);
        remoteViews.setViewVisibility(zc0.d.iv_fan_type_indicator, 4);
        remoteViews.setViewVisibility(zc0.d.progress_view, 4);
        int i13 = m.i() ? zc0.c.widgetui_kasa_ic_action_success : zc0.c.widgetui_action_success;
        int i14 = m.i() ? zc0.c.widgetui_kasa_ic_action_fail : zc0.c.widgetui_action_fail;
        int i15 = zc0.d.image_action_state;
        if (enumActionState != EnumActionState.SUCCESS) {
            i13 = i14;
        }
        remoteViews.setImageViewResource(i15, i13);
        remoteViews.setViewVisibility(i15, 0);
        new Handler().postDelayed(new e(context, i11), 500L);
        qb0.a.d(f10717b, "setActionStateView " + i11);
    }

    private void s(Context context, RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice) {
        boolean zIsDeviceOn = baseALIoTDevice.isDeviceOn();
        qb0.a.d(f10717b, "iotDevice.isDeviceOn() =" + baseALIoTDevice.isDeviceOn());
        if (zIsDeviceOn) {
            int i11 = zc0.d.bulb_button_on;
            remoteViews.setInt(i11, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_on);
            int i12 = zc0.d.bulb_button_off;
            remoteViews.setInt(i12, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_off);
            remoteViews.setTextColor(i11, context.getResources().getColor(zc0.b.white));
            remoteViews.setTextColor(i12, context.getResources().getColor(zc0.b.grey_empress));
            return;
        }
        int i13 = zc0.d.bulb_button_off;
        remoteViews.setInt(i13, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_on);
        int i14 = zc0.d.bulb_button_on;
        remoteViews.setInt(i14, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_off);
        remoteViews.setTextColor(i13, context.getResources().getColor(zc0.b.white));
        remoteViews.setTextColor(i14, context.getResources().getColor(zc0.b.grey_empress));
    }

    private void t(Context context, RemoteViews remoteViews, int i11) {
        Intent intentE = e(context, i11);
        intentE.setAction("com.tplink.tapo.ACTION_OFF_CLICK");
        remoteViews.setOnClickPendingIntent(zc0.d.bulb_button_off, g(context, i11, intentE));
    }

    private void u(Context context, RemoteViews remoteViews, int i11) {
        Intent intentE = e(context, i11);
        intentE.setAction("com.tplink.tapo.ACTION_ON_CLICK");
        remoteViews.setOnClickPendingIntent(zc0.d.bulb_button_on, g(context, i11, intentE));
    }

    private void v(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(zc0.d.text_error, 4);
        remoteViews.setViewVisibility(zc0.d.text_no_network, 8);
        int i12 = zc0.d.button_primary;
        remoteViews.setViewVisibility(i12, 0);
        remoteViews.setViewVisibility(zc0.d.no_network_layout, 8);
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_go_to_kasa));
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(zc0.d.widget_invalid_case_root_view, d(context, i11, intentC));
    }

    private void w(Context context, RemoteViews remoteViews, int i11) {
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(zc0.d.image_device, d(context, i11, intentC));
    }

    private void x(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(zc0.d.text_error, 8);
        remoteViews.setViewVisibility(zc0.d.text_no_network, 0);
        remoteViews.setViewVisibility(zc0.d.button_primary, 8);
        remoteViews.setViewVisibility(zc0.d.no_network_layout, 0);
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(zc0.d.widget_invalid_case_root_view, d(context, i11, intentC));
    }

    private void y(Context context, RemoteViews remoteViews, int i11) {
        u(context, remoteViews, i11);
        t(context, remoteViews, i11);
    }

    private void z(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(zc0.d.text_error, context.getResources().getString(zc0.g.widgetui_error_device_does_not_exist));
        int i12 = zc0.d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_select_a_device));
        remoteViews.setOnClickPendingIntent(i12, PendingIntent.getActivity(context, i11, SwitchFanWidgetConfigureActivity.c(context, i11), ed0.b.c(134217728)));
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        qb0.a.d(f10717b, "onDeleted - " + Arrays.toString(iArr));
        for (int i11 : iArr) {
            ed0.e.g(context, i11);
        }
        super.onDeleted(context, iArr);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        qb0.a.d(f10717b, "intent.getAction()=" + intent.getAction());
        if (intent.getAction() == null) {
        }
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "com.tplink.tapo.ACTION_ON_CLICK":
                o(context, intent, true);
                break;
            case "com.tplink.tapo.ACTION_ITEM0_CLICK":
            case "com.tplink.tapo.ACTION_ITEM1_CLICK":
            case "com.tplink.tapo.ACTION_ITEM2_CLICK":
            case "com.tplink.tapo.ACTION_ITEM3_CLICK":
                p(context, intent);
                break;
            case "com.tplink.tapo.ACTION_ICON_CLICK":
                ed0.b.g(context);
                break;
            case "com.tplink.tapo.ACTION_OFF_CLICK":
                o(context, intent, false);
                break;
            case "com.tplink.tapo.ACTION_CHECK_NETWORK_CLICK":
                ed0.b.e(context, q(context, intent.getIntExtra("appWidgetId", -1)));
                break;
            case "com.tplink.tapo.ACTION_CHANGE_SPEED":
                m(context, intent);
                break;
            case "com.tplink.tapo.ACTION_LOGIN_CLICK":
                ed0.b.f(context);
                break;
            case "com.tplink.kasa.ACTION_STATE_UPDATE":
                n(context, intent);
                break;
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i11 : iArr) {
            J(context, appWidgetManager, i11, EnumActionState.INITIAL);
            qb0.a.d(f10717b, "onUpdate " + i11);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
    }
}
