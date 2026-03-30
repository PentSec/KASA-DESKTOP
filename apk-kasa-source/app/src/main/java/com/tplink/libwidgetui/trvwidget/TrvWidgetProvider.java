package com.tplink.libwidgetui.trvwidget;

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
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import com.tplink.libwidgetui.view.WidgetClickActivity;
import df0.g;
import ed0.f;
import java.util.List;
import ld0.n;
import zc0.c;
import zc0.d;
import zc0.e;

/* JADX INFO: loaded from: classes6.dex */
public class TrvWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f71569a = "TrvWidgetProvider";

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71570a;

        static {
            int[] iArr = new int[EnumActionState.values().length];
            f71570a = iArr;
            try {
                iArr[EnumActionState.PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71570a[EnumActionState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71570a[EnumActionState.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f71571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f71572b;

        b(Context context, int i11) {
            this.f71571a = context;
            this.f71572b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            TrvWidgetProvider.F(this.f71571a, this.f71572b);
        }
    }

    private void A(Context context, RemoteViews remoteViews, int i11) {
        Intent intentE = e(context, i11);
        intentE.setAction("com.tplink.tapo.ACTION_OFF_CLICK");
        remoteViews.setOnClickPendingIntent(d.iv_power_off, g(context, i11, intentE));
    }

    private void B(Context context, RemoteViews remoteViews, int i11) {
        Intent intentE = e(context, i11);
        intentE.setAction("com.tplink.tapo.ACTION_ON_CLICK");
        remoteViews.setOnClickPendingIntent(d.iv_power_on, g(context, i11, intentE));
    }

    private void C(RemoteViews remoteViews, Context context, BaseALIoTDevice baseALIoTDevice, int i11) {
        remoteViews.setTextViewText(d.text_title, baseALIoTDevice.getDeviceName());
        remoteViews.setImageViewBitmap(d.image_device, ad0.b.a(baseALIoTDevice.getDeviceIdMD5(), context));
        qb0.a.d(f71569a, "setupRemoteViewsForDeviceInfo " + baseALIoTDevice.getDeviceIcon());
    }

    private void D(RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(d.fl_main, 0);
        remoteViews.setViewVisibility(d.fl_action_state, 4);
    }

    public static void E(Context context) {
        f.a(context, TrvWidgetProvider.class);
    }

    public static void F(Context context, int i11) {
        f.b(context, TrvWidgetProvider.class, i11);
    }

    private void G(Context context, AppWidgetManager appWidgetManager, int i11, EnumActionState enumActionState) {
        if (!j80.b.b()) {
            qb0.a.d(f71569a, "AppStateUtils.hasLoggedIn()=false");
            RemoteViews remoteViewsF = f(context);
            w(context, remoteViewsF, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF);
            return;
        }
        if (!ed0.b.j(context)) {
            qb0.a.d(f71569a, "no network!");
            RemoteViews remoteViewsF2 = f(context);
            u(context, remoteViewsF2, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF2);
            return;
        }
        if (ed0.b.i()) {
            RemoteViews remoteViewsF3 = f(context);
            s(context, remoteViewsF3, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF3);
            return;
        }
        String strP = p(context, i11);
        String str = f71569a;
        qb0.a.d(str, "deviceIdMD5==" + strP);
        if (strP == null || !ed0.b.h(strP)) {
            qb0.a.d(str, "Unable to find corresponding device for appWidgetId: " + i11);
            RemoteViews remoteViewsF4 = f(context);
            v(context, remoteViewsF4, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF4);
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strP);
        if (baseALIoTDeviceW0 == null) {
            qb0.a.q(str, "iotDevice==null" + i11);
            return;
        }
        if (!m.i() && baseALIoTDeviceW0.isDeviceOffLine()) {
            qb0.a.d(str, "DeviceOffLine appWidgetId: " + i11);
            RemoteViews remoteViewsF5 = f(context);
            r(context, remoteViewsF5, i11, baseALIoTDeviceW0);
            appWidgetManager.updateAppWidget(i11, remoteViewsF5);
            return;
        }
        RemoteViews remoteViewsH = h(context);
        C(remoteViewsH, context, baseALIoTDeviceW0, i11);
        B(context, remoteViewsH, i11);
        A(context, remoteViewsH, i11);
        y(context, remoteViewsH, i11);
        x(context, remoteViewsH, i11);
        z(context, remoteViewsH, baseALIoTDeviceW0);
        t(context, remoteViewsH, i11);
        q(context, remoteViewsH, i11, enumActionState);
        appWidgetManager.updateAppWidget(i11, remoteViewsH);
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
        Intent intent = new Intent(context, (Class<?>) TrvWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.putExtra("appWidgetId", i11);
        return intent;
    }

    private RemoteViews f(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? e.kasa_widget_plug_bulb_devices_invalid : e.widget_plug_bulb_devices_invalid);
    }

    private PendingIntent g(Context context, int i11, Intent intent) {
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    private RemoteViews h(Context context) {
        return new RemoteViews(context.getPackageName(), e.kasa_widget_trv);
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

    private void k(Context context, Intent intent) {
        int iJ = j(intent);
        if (iJ != -1) {
            G(context, AppWidgetManager.getInstance(context), iJ, i(intent));
            qb0.a.d(f71569a, "handleOnReceiveActionStateUpdate " + iJ);
        }
    }

    private void l(final Context context, Intent intent, boolean z11) {
        qb0.a.d(f71569a, "handleOnReceiveClickActionOnOff " + z11);
        final AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        final int iJ = j(intent);
        G(context, appWidgetManager, iJ, EnumActionState.PROGRESS);
        n.x(p(context, iJ), z11).o0(bf0.a.a()).t0(Boolean.FALSE).G(new g() { // from class: ld0.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f81787a.n(context, appWidgetManager, iJ, (Boolean) obj);
            }
        }).L0();
    }

    private void m(final Context context, Intent intent, boolean z11) {
        final AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        final int iJ = j(intent);
        G(context, appWidgetManager, iJ, EnumActionState.PROGRESS);
        n.y(p(context, iJ), z11).R0(jf0.a.c()).o0(bf0.a.a()).G(new g() { // from class: ld0.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f81791a.o(context, appWidgetManager, iJ, (Boolean) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Context context, AppWidgetManager appWidgetManager, int i11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            G(context, appWidgetManager, i11, EnumActionState.SUCCESS);
        } else {
            G(context, appWidgetManager, i11, EnumActionState.FAILURE);
        }
        r10.d.H0().q(p(context, i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(Context context, AppWidgetManager appWidgetManager, int i11, Boolean bool) throws Exception {
        G(context, appWidgetManager, i11, bool.booleanValue() ? EnumActionState.SUCCESS : EnumActionState.FAILURE);
        r10.d.H0().q(p(context, i11));
    }

    @Nullable
    private String p(Context context, int i11) {
        return ed0.g.a(context, f71569a, i11);
    }

    private void q(Context context, RemoteViews remoteViews, int i11, EnumActionState enumActionState) {
        int i12 = a.f71570a[enumActionState.ordinal()];
        if (i12 == 1) {
            remoteViews.setViewVisibility(d.fl_main, 4);
            remoteViews.setViewVisibility(d.fl_action_state, 0);
            remoteViews.setViewVisibility(d.progress_view, 0);
            remoteViews.setViewVisibility(d.image_action_state, 4);
            return;
        }
        if (i12 != 2 && i12 != 3) {
            D(remoteViews, i11);
            return;
        }
        remoteViews.setViewVisibility(d.fl_main, 4);
        remoteViews.setViewVisibility(d.fl_action_state, 0);
        remoteViews.setViewVisibility(d.progress_view, 4);
        int i13 = m.i() ? c.widgetui_kasa_ic_action_success : c.widgetui_action_success;
        int i14 = m.i() ? c.widgetui_kasa_ic_action_fail : c.widgetui_action_fail;
        int i15 = d.image_action_state;
        if (enumActionState != EnumActionState.SUCCESS) {
            i13 = i14;
        }
        remoteViews.setImageViewResource(i15, i13);
        remoteViews.setViewVisibility(i15, 0);
        new Handler().postDelayed(new b(context, i11), 500L);
        qb0.a.d(f71569a, "setActionStateView " + i11);
    }

    private void r(Context context, RemoteViews remoteViews, int i11, BaseALIoTDevice baseALIoTDevice) {
        remoteViews.setTextViewText(d.text_error, baseALIoTDevice.getDeviceName());
        int i12 = d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_device_offline));
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 2);
        intentC.putExtra("troubleshooting_device_id_md5", baseALIoTDevice.getDeviceIdMD5());
        intentC.putExtra("device_hw_ver", baseALIoTDevice.getDeviceHwVer());
        intentC.putExtra("device_model", baseALIoTDevice.getDeviceModel());
        intentC.putExtra("device_type", baseALIoTDevice.getDeviceType());
        remoteViews.setOnClickPendingIntent(i12, d(context, i11, intentC));
    }

    private void s(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(d.text_error, 4);
        remoteViews.setViewVisibility(d.text_no_network, 8);
        int i12 = d.button_primary;
        remoteViews.setViewVisibility(i12, 0);
        remoteViews.setViewVisibility(d.no_network_layout, 8);
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_go_to_kasa));
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.widget_invalid_case_root_view, d(context, i11, intentC));
    }

    private void t(Context context, RemoteViews remoteViews, int i11) {
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.image_device, d(context, i11, intentC));
        Intent intentC2 = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.tv_goto_kasa, d(context, i11, intentC2));
    }

    private void u(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(d.text_error, 8);
        remoteViews.setViewVisibility(d.text_no_network, 0);
        remoteViews.setViewVisibility(d.button_primary, 8);
        remoteViews.setViewVisibility(d.no_network_layout, 0);
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.widget_invalid_case_root_view, d(context, i11, intentC));
    }

    private void v(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(d.text_error, context.getResources().getString(zc0.g.widgetui_error_device_does_not_exist));
        int i12 = d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_select_a_device));
        remoteViews.setOnClickPendingIntent(i12, PendingIntent.getActivity(context, i11, TrvWidgetConfigureActivity.d(context, i11), ed0.b.c(134217728)));
    }

    private void w(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(d.text_error, context.getResources().getString(zc0.g.widgetui_error_not_login));
        int i12 = d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_sign_in));
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 0);
        remoteViews.setOnClickPendingIntent(i12, d(context, i11, intentC));
    }

    private void x(Context context, RemoteViews remoteViews, int i11) {
        Intent intentE = e(context, i11);
        intentE.setAction("com.tplink.tapo.ACTION_DECREMENT_CLICK");
        remoteViews.setOnClickPendingIntent(d.iv_decrement, g(context, i11, intentE));
    }

    private void y(Context context, RemoteViews remoteViews, int i11) {
        Intent intentE = e(context, i11);
        intentE.setAction("com.tplink.tapo.ACTION_INCREMENT_CLICK");
        remoteViews.setOnClickPendingIntent(d.iv_increment, g(context, i11, intentE));
    }

    private void z(Context context, RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return;
        }
        IoTSubDevice ioTSubDevice = (IoTSubDevice) baseALIoTDevice.getLocalIoTDevice();
        EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
        List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates();
        String strA = trvStates != null ? ld0.c.a(ioTSubDevice.getCurrentTemp(), enumTempUnit) : "--";
        int i11 = d.tv_current_temp;
        remoteViews.setTextViewText(i11, context.getString(zc0.g.widgetui_kasa_trv_inside_temp, strA));
        if (trvStates != null && trvStates.contains(EnumTRVState.SHUTDOWN)) {
            remoteViews.setViewVisibility(d.fl_main, 0);
            remoteViews.setViewVisibility(d.fl_action_state, 4);
            remoteViews.setViewVisibility(d.ll_heating, 4);
            remoteViews.setViewVisibility(d.ll_off, 4);
            remoteViews.setViewVisibility(d.fl_sleep_mode, 0);
            remoteViews.setViewVisibility(d.fl_other, 4);
            remoteViews.setViewVisibility(i11, 0);
            return;
        }
        if (ld0.c.c(ioTSubDevice)) {
            remoteViews.setViewVisibility(d.fl_main, 0);
            remoteViews.setViewVisibility(d.fl_action_state, 4);
            remoteViews.setViewVisibility(d.ll_heating, 4);
            remoteViews.setViewVisibility(d.ll_off, 0);
            remoteViews.setViewVisibility(d.fl_sleep_mode, 4);
            remoteViews.setViewVisibility(d.fl_other, 4);
            remoteViews.setViewVisibility(i11, 0);
            return;
        }
        if (!ld0.c.d(ioTSubDevice)) {
            remoteViews.setViewVisibility(d.fl_main, 0);
            remoteViews.setViewVisibility(d.fl_action_state, 4);
            remoteViews.setViewVisibility(d.ll_heating, 4);
            remoteViews.setViewVisibility(d.ll_off, 4);
            remoteViews.setViewVisibility(d.fl_sleep_mode, 4);
            remoteViews.setViewVisibility(d.fl_other, 0);
            remoteViews.setViewVisibility(i11, 4);
            return;
        }
        remoteViews.setViewVisibility(d.fl_main, 0);
        remoteViews.setViewVisibility(d.fl_action_state, 4);
        remoteViews.setViewVisibility(d.ll_heating, 0);
        remoteViews.setViewVisibility(d.ll_off, 4);
        remoteViews.setViewVisibility(d.fl_sleep_mode, 4);
        remoteViews.setViewVisibility(d.fl_other, 4);
        remoteViews.setViewVisibility(i11, 0);
        int minControlTemp = ioTSubDevice.getMinControlTemp();
        remoteViews.setProgressBar(d.pb_heat_temp, ioTSubDevice.getMaxControlTemp() - minControlTemp, ioTSubDevice.getTargetTemp() - minControlTemp, false);
        remoteViews.setTextViewText(d.tv_exp_temp, context.getString(zc0.g.trv_heating_to_v2, ld0.c.a(ioTSubDevice.getTargetTemp(), enumTempUnit)));
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        qb0.a.d(f71569a, "intent.getAction()=" + intent.getAction());
        if (intent.getAction() == null) {
        }
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "com.tplink.tapo.ACTION_ON_CLICK":
                l(context, intent, true);
                break;
            case "com.tplink.tapo.ACTION_ICON_CLICK":
                ed0.b.g(context);
                break;
            case "com.tplink.tapo.ACTION_DECREMENT_CLICK":
                m(context, intent, false);
                break;
            case "com.tplink.tapo.ACTION_OFF_CLICK":
                l(context, intent, false);
                break;
            case "com.tplink.tapo.ACTION_CHECK_NETWORK_CLICK":
                ed0.b.e(context, p(context, intent.getIntExtra("appWidgetId", -1)));
                break;
            case "com.tplink.tapo.ACTION_LOGIN_CLICK":
                ed0.b.f(context);
                break;
            case "com.tplink.tapo.ACTION_INCREMENT_CLICK":
                m(context, intent, true);
                break;
            case "com.tplink.kasa.ACTION_STATE_UPDATE":
                k(context, intent);
                break;
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i11 : iArr) {
            G(context, appWidgetManager, i11, EnumActionState.INITIAL);
            qb0.a.d(f71569a, "onUpdate " + i11);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
    }
}
