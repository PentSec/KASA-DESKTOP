package com.tplink.hellotp.appwidget.onoff;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import com.tplink.libwidgetui.plugwidget.WidgetOnOffConfigureActivity;
import com.tplink.libwidgetui.view.WidgetClickActivity;
import df0.g;
import ed0.f;
import java.util.Arrays;
import zc0.d;
import zc0.e;

/* JADX INFO: loaded from: classes3.dex */
public class OnOffAppWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10651a = "OnOffAppWidgetProvider";

    class a implements g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10654c;

        a(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10652a = context;
            this.f10653b = appWidgetManager;
            this.f10654c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!bool.booleanValue()) {
                OnOffAppWidgetProvider.this.L(this.f10652a, this.f10653b, this.f10654c, EnumActionState.FAILURE, Boolean.FALSE);
                return;
            }
            OnOffAppWidgetProvider.this.L(this.f10652a, this.f10653b, this.f10654c, EnumActionState.SUCCESS, Boolean.FALSE);
            TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
            if (tPIoTClientManager != null) {
                tPIoTClientManager.V2();
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10656a;

        static {
            int[] iArr = new int[EnumActionState.values().length];
            f10656a = iArr;
            try {
                iArr[EnumActionState.PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10656a[EnumActionState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10656a[EnumActionState.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f10657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10658b;

        c(Context context, int i11) {
            this.f10657a = context;
            this.f10658b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            OnOffAppWidgetProvider.J(this.f10657a, this.f10658b);
        }
    }

    private void A(Context context, RemoteViews remoteViews, int i11) {
        Intent intentD = d(context, i11);
        intentD.setAction("com.tplink.tapo.ACTION_OFF_CLICK");
        remoteViews.setOnClickPendingIntent(d.button_off, f(context, i11, intentD));
    }

    private void B(Context context, RemoteViews remoteViews, int i11) {
        Intent intentD = d(context, i11);
        intentD.setAction("com.tplink.tapo.ACTION_ON_CLICK");
        remoteViews.setOnClickPendingIntent(d.button_on, f(context, i11, intentD));
    }

    private void C(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(d.text_error, 4);
        remoteViews.setViewVisibility(d.text_no_network, 8);
        int i12 = d.button_primary;
        remoteViews.setViewVisibility(i12, 0);
        remoteViews.setViewVisibility(d.no_network_layout, 8);
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_go_to_kasa));
        Intent intentB = b(context, i11);
        intentB.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.widget_invalid_case_root_view, c(context, i11, intentB));
    }

    private void D(Context context, RemoteViews remoteViews, int i11) {
        Intent intentB = b(context, i11);
        intentB.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.image_device, c(context, i11, intentB));
    }

    private void E(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(d.text_error, 8);
        remoteViews.setViewVisibility(d.text_no_network, 0);
        remoteViews.setViewVisibility(d.button_primary, 8);
        remoteViews.setViewVisibility(d.no_network_layout, 0);
        Intent intentB = b(context, i11);
        intentB.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.widget_invalid_case_root_view, c(context, i11, intentB));
    }

    private void F(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(d.text_error, context.getResources().getString(zc0.g.widgetui_error_device_does_not_exist));
        int i12 = d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_select_a_device));
        remoteViews.setOnClickPendingIntent(i12, PendingIntent.getActivity(context, i11, WidgetOnOffConfigureActivity.gh(context, i11), ed0.b.c(134217728)));
    }

    private void G(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(d.text_error, context.getResources().getString(zc0.g.widgetui_error_not_login));
        int i12 = d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_sign_in));
        Intent intentB = b(context, i11);
        intentB.putExtra("WIDGET_LAUNCH_PAGE", 0);
        remoteViews.setOnClickPendingIntent(i12, c(context, i11, intentB));
    }

    private void H(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(d.view_on_off_container_plug, 0);
        qb0.a.q(f10651a, "view_on_off_container VISIBLE");
        remoteViews.setViewVisibility(d.progress_view, 4);
        remoteViews.setViewVisibility(d.image_action_state, 4);
    }

    public static void I(Context context) {
        f.a(context, OnOffAppWidgetProvider.class);
    }

    public static void J(Context context, int i11) {
        f.b(context, OnOffAppWidgetProvider.class, i11);
        qb0.a.d(f10651a, "onReceive appWidgetId=" + i11);
    }

    private void K(Context context, AppWidgetManager appWidgetManager, int i11) {
        L(context, appWidgetManager, i11, EnumActionState.INITIAL, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(Context context, AppWidgetManager appWidgetManager, int i11, EnumActionState enumActionState, Boolean bool) {
        String str = f10651a;
        qb0.a.d(str, "updateAppWidget");
        if (!j80.b.b()) {
            qb0.a.d(str, "AppStateUtils.hasLoggedIn()=false");
            RemoteViews remoteViewsE = e(context);
            G(context, remoteViewsE, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsE);
            return;
        }
        if (!ed0.b.j(context)) {
            qb0.a.d(str, "no network!");
            RemoteViews remoteViewsE2 = e(context);
            E(context, remoteViewsE2, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsE2);
            return;
        }
        if (ed0.b.i()) {
            RemoteViews remoteViewsE3 = e(context);
            C(context, remoteViewsE3, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsE3);
            return;
        }
        String strT = t(context, i11);
        qb0.a.d(str, "deviceIdMD5==" + strT);
        if (strT == null || !ed0.b.h(strT)) {
            qb0.a.d(str, "Unable to find corresponding device for appWidgetId: " + i11);
            RemoteViews remoteViewsE4 = e(context);
            F(context, remoteViewsE4, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsE4);
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strT);
        if (baseALIoTDeviceW0 == null) {
            qb0.a.d(str, "Unable to find corresponding device for appWidgetId: " + i11);
            RemoteViews remoteViewsE5 = e(context);
            F(context, remoteViewsE5, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsE5);
            return;
        }
        if (!baseALIoTDeviceW0.isDeviceOffLine()) {
            RemoteViews remoteViewsG = g(context, strT, i11);
            v(context, remoteViewsG, i11, enumActionState);
            appWidgetManager.updateAppWidget(i11, remoteViewsG);
            return;
        }
        qb0.a.d(str, "DeviceOffLine appWidgetId: " + i11);
        RemoteViews remoteViewsE6 = e(context);
        w(context, remoteViewsE6, i11, baseALIoTDeviceW0);
        u(context, remoteViewsE6, i11);
        if (bool.booleanValue()) {
            j(context, baseALIoTDeviceW0);
        }
        appWidgetManager.updateAppWidget(i11, remoteViewsE6);
    }

    private Intent b(Context context, int i11) {
        Intent intent = new Intent();
        intent.setClass(context, WidgetClickActivity.class);
        return intent;
    }

    private PendingIntent c(Context context, int i11, Intent intent) {
        return PendingIntent.getActivity(context, ed0.a.a(), intent, ed0.b.c(134217728));
    }

    private Intent d(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) OnOffAppWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.putExtra("appWidgetId", i11);
        return intent;
    }

    private RemoteViews e(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? e.kasa_widget_plug_bulb_devices_invalid : e.widget_plug_bulb_devices_invalid);
    }

    private PendingIntent f(Context context, int i11, Intent intent) {
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    private RemoteViews g(Context context, String str, int i11) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), m.i() ? e.kasa_plug_widget_onoff : e.tapo_plug_widget_onoff);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 != null) {
            z(remoteViews, baseALIoTDeviceW0);
            y(context, remoteViews, baseALIoTDeviceW0, i11);
            x(context, remoteViews, baseALIoTDeviceW0);
        }
        D(context, remoteViews, i11);
        B(context, remoteViews, i11);
        A(context, remoteViews, i11);
        return remoteViews;
    }

    private EnumActionState h(Intent intent) {
        String stringExtra = intent.getStringExtra("com.tplink.kasa.EXTRA_ACTION_STATE");
        if (TextUtils.isEmpty(stringExtra)) {
            return EnumActionState.INITIAL;
        }
        EnumActionState enumActionStateFromValue = EnumActionState.fromValue(stringExtra);
        return enumActionStateFromValue == null ? EnumActionState.INITIAL : enumActionStateFromValue;
    }

    private int i(Intent intent) {
        return intent.getIntExtra("appWidgetId", -1);
    }

    private void j(Context context, BaseALIoTDevice baseALIoTDevice) {
        w00.a.c(context, baseALIoTDevice.getDeviceIdMD5());
    }

    private void k(Context context, Intent intent) {
        int i11 = i(intent);
        if (i11 != -1) {
            L(context, AppWidgetManager.getInstance(context), i11, h(intent), Boolean.valueOf(q(intent)));
        }
    }

    private void l(Context context, Intent intent) {
        int i11 = i(intent);
        if (i11 != -1) {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            EnumActionState enumActionState = EnumActionState.PROGRESS;
            Boolean bool = Boolean.FALSE;
            L(context, appWidgetManager, i11, enumActionState, bool);
            hd0.b.c(t(context, i11), r(intent)).o0(bf0.a.a()).t0(bool).G(new a(context, appWidgetManager, i11)).L0();
        }
    }

    private boolean m(Intent intent) {
        return intent != null && "com.tplink.kasa.ACTION_STATE_UPDATE".equalsIgnoreCase(intent.getAction());
    }

    private boolean n(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_CHECK_NETWORK_CLICK".equalsIgnoreCase(intent.getAction());
    }

    private boolean o(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_ICON_CLICK".equalsIgnoreCase(intent.getAction());
    }

    private boolean p(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_LOGIN_CLICK".equalsIgnoreCase(intent.getAction());
    }

    private boolean q(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_OFFLINE_CLICK".equalsIgnoreCase(intent.getAction());
    }

    private boolean r(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_ON_CLICK".equalsIgnoreCase(intent.getAction());
    }

    private boolean s(Intent intent) {
        return intent != null && ("com.tplink.tapo.ACTION_ON_CLICK".equalsIgnoreCase(intent.getAction()) || "com.tplink.tapo.ACTION_OFF_CLICK".equalsIgnoreCase(intent.getAction()));
    }

    @Nullable
    private String t(Context context, int i11) {
        String strM = ed0.e.m(context, i11);
        if (TextUtils.isEmpty(strM)) {
            return null;
        }
        return ac0.a.h(strM);
    }

    private void u(Context context, RemoteViews remoteViews, int i11) {
        Intent intentD = d(context, i11);
        intentD.setAction("com.tplink.tapo.ACTION_OFFLINE_CLICK");
        remoteViews.setOnClickPendingIntent(d.button_primary, f(context, i11, intentD));
    }

    private void v(Context context, RemoteViews remoteViews, int i11, EnumActionState enumActionState) {
        int i12 = b.f10656a[enumActionState.ordinal()];
        if (i12 == 1) {
            remoteViews.setViewVisibility(d.view_on_off_container_plug, 4);
            remoteViews.setViewVisibility(d.progress_view, 0);
            remoteViews.setViewVisibility(d.image_action_state, 4);
            qb0.a.q(f10651a, "PROGRESS");
            return;
        }
        if (i12 != 2 && i12 != 3) {
            H(remoteViews);
            return;
        }
        remoteViews.setViewVisibility(d.view_on_off_container_plug, 4);
        remoteViews.setViewVisibility(d.progress_view, 4);
        int i13 = m.i() ? zc0.c.widgetui_kasa_ic_action_success : zc0.c.widgetui_action_success;
        int i14 = m.i() ? zc0.c.widgetui_kasa_ic_action_fail : zc0.c.widgetui_action_fail;
        int i15 = d.image_action_state;
        if (enumActionState != EnumActionState.SUCCESS) {
            i13 = i14;
        }
        remoteViews.setImageViewResource(i15, i13);
        remoteViews.setViewVisibility(i15, 0);
        qb0.a.q(f10651a, "enumActionState=" + enumActionState);
        new Handler().postDelayed(new c(context, i11), 500L);
    }

    private void w(Context context, RemoteViews remoteViews, int i11, BaseALIoTDevice baseALIoTDevice) {
        remoteViews.setTextViewText(d.text_error, baseALIoTDevice.getDeviceName());
        remoteViews.setViewVisibility(d.text_no_network, 8);
        int i12 = d.button_primary;
        remoteViews.setViewVisibility(i12, 0);
        remoteViews.setViewVisibility(d.no_network_layout, 8);
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_device_offline));
    }

    private void x(Context context, RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice) {
        boolean zD = (baseALIoTDevice.isTapoProtocolEnergy() && (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) ? ld0.c.d((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()) : baseALIoTDevice.isDeviceOn();
        qb0.a.d(f10651a, "iotDevice.isDeviceOn() =" + zD);
        if (zD) {
            int i11 = d.button_on;
            remoteViews.setInt(i11, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_on);
            int i12 = d.button_off;
            remoteViews.setInt(i12, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_off);
            remoteViews.setTextColor(i11, context.getResources().getColor(zc0.b.white));
            remoteViews.setTextColor(i12, context.getResources().getColor(zc0.b.grey_empress));
            return;
        }
        int i13 = d.button_off;
        remoteViews.setInt(i13, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_on);
        int i14 = d.button_on;
        remoteViews.setInt(i14, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_off);
        remoteViews.setTextColor(i13, context.getResources().getColor(zc0.b.white));
        remoteViews.setTextColor(i14, context.getResources().getColor(zc0.b.grey_empress));
    }

    private void y(Context context, RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice, int i11) {
        qb0.a.d(f10651a, "deviceContext.getIoTDevice().getDeviceIcon()=" + baseALIoTDevice.getDeviceIcon());
        remoteViews.setImageViewBitmap(d.image_device, hd0.b.b(baseALIoTDevice.getDeviceIdMD5(), context));
    }

    private void z(RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice) {
        String deviceName = baseALIoTDevice.getDeviceName();
        qb0.a.d(f10651a, "iotDevice.getDeviceName() =" + baseALIoTDevice.getDeviceName());
        remoteViews.setTextViewText(d.text_title, deviceName);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        qb0.a.d(f10651a, "onDeleted - " + Arrays.toString(iArr));
        for (int i11 : iArr) {
            ed0.e.h(context, i11);
        }
        super.onDeleted(context, iArr);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        qb0.a.d(f10651a, "onDisabled");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        super.onEnabled(context);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str = f10651a;
        qb0.a.d(str, "onReceive" + intent.getAction());
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        qb0.a.d(str, "onReceive appWidgetId getIntExtra=" + intExtra);
        super.onReceive(context, intent);
        if (s(intent)) {
            l(context, intent);
            return;
        }
        if (m(intent)) {
            k(context, intent);
            return;
        }
        if (o(intent)) {
            ed0.b.g(context);
            return;
        }
        if (p(intent)) {
            ed0.b.f(context);
        } else if (n(intent)) {
            ed0.b.e(context, t(context, intExtra));
        } else if (q(intent)) {
            k(context, intent);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        qb0.a.d(f10651a, "onUpdate");
        for (int i11 : iArr) {
            K(context, appWidgetManager, i11);
        }
    }
}
