package com.tplink.hellotp.appwidget.scenes.single;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import com.tplink.libwidgetui.singleshortcutwidget.SingleShortcutAppWidgetConfigureActivity;
import com.tplink.libwidgetui.view.WidgetClickActivity;
import ed0.f;
import java.util.ArrayList;
import java.util.Arrays;
import zc0.c;
import zc0.d;
import zc0.e;
import zc0.g;

/* JADX INFO: loaded from: classes3.dex */
public class SingleSceneWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10713a = "SingleSceneWidgetProvider";

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10714a;

        static {
            int[] iArr = new int[EnumActionState.values().length];
            f10714a = iArr;
            try {
                iArr[EnumActionState.PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10714a[EnumActionState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10714a[EnumActionState.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f10715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10716b;

        b(Context context, int i11) {
            this.f10715a = context;
            this.f10716b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleSceneWidgetProvider.D(this.f10715a, this.f10716b);
        }
    }

    private void A(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setImageViewResource(d.iv_shortcut_icon, c.widgetui_icon_warning);
        remoteViews.setTextViewText(d.tv_shortcut_name, context.getResources().getString(g.widgetui_sign_in));
        Intent intentB = b(context, i11);
        intentB.putExtra("WIDGET_LAUNCH_PAGE", 0);
        remoteViews.setOnClickPendingIntent(d.ll_root, c(context, i11, intentB));
    }

    private void B(Context context, RemoteViews remoteViews, int i11, SmartInfo smartInfo) {
        remoteViews.setViewVisibility(d.progress_view, 4);
        remoteViews.setViewVisibility(d.iv_action_state, 4);
        remoteViews.setViewVisibility(d.iv_shortcut_icon, 0);
        if (m.i()) {
            remoteViews.setViewVisibility(d.layout_scene_icon, 0);
        }
        remoteViews.setViewVisibility(d.tv_shortcut_name, 0);
        t(context, remoteViews, i11, smartInfo);
    }

    public static void C(Context context) {
        f.a(context, SingleSceneWidgetProvider.class);
    }

    public static void D(Context context, int i11) {
        f.b(context, SingleSceneWidgetProvider.class, i11);
    }

    private void E(Context context, AppWidgetManager appWidgetManager, int i11) {
        F(context, appWidgetManager, i11, EnumActionState.INITIAL);
    }

    private void F(Context context, AppWidgetManager appWidgetManager, int i11, EnumActionState enumActionState) {
        RemoteViews remoteViewsF = f(context);
        if (!j80.b.b()) {
            qb0.a.d(f10713a, "AppStateUtils.hasLoggedInAndNotLogout() = false");
            A(context, remoteViewsF, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF);
            return;
        }
        if (!ed0.b.j(context)) {
            qb0.a.d(f10713a, "no network!");
            w(context, remoteViewsF, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF);
            return;
        }
        if (jd0.a.e()) {
            qb0.a.f(f10713a, "ShortcutListEmpty");
            v(context, remoteViewsF, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF);
            return;
        }
        SmartInfo smartInfoQ = q(context, i11);
        if (smartInfoQ == null) {
            qb0.a.f(f10713a, "Unable to find the Shortcut, Shortcut info is null");
            x(context, remoteViewsF, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF);
            return;
        }
        String str = f10713a;
        qb0.a.d(str, "Widget id - " + i11);
        qb0.a.d(str, "Action State - " + enumActionState.getValue());
        qb0.a.d(str, "Shortcut id - " + smartInfoQ.getId());
        r(context, remoteViewsF, i11, enumActionState, smartInfoQ);
        appWidgetManager.updateAppWidget(i11, remoteViewsF);
    }

    private boolean a(Intent intent) {
        return (intent == null || intent.getExtras() == null || !intent.getExtras().containsKey("com.tplink.tapo.EXTRA_FAILED_DEVICES")) ? false : true;
    }

    private Intent b(Context context, int i11) {
        Intent intent = new Intent();
        intent.setClass(context, WidgetClickActivity.class);
        return intent;
    }

    private PendingIntent c(Context context, int i11, Intent intent) {
        return PendingIntent.getActivity(context, i11, intent, ed0.b.c(134217728));
    }

    private PendingIntent d(Context context, int i11, SmartInfo smartInfo) {
        Intent intent = new Intent(context, (Class<?>) SingleSceneWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.setAction("com.tplink.tapo.ACTION_ITEM_CLICK");
        intent.putExtra("appWidgetId", i11);
        intent.putExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME", smartInfo.getName());
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    private PendingIntent e(Context context, int i11, String str, ArrayList<String> arrayList) {
        qb0.a.q(f10713a, "Failed Devices: " + xc0.b.k(arrayList));
        Intent intent = new Intent(context, (Class<?>) SingleSceneWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.setAction("com.tplink.tapo.ACTION_LAUNCH_MAIN_PAGE");
        intent.putStringArrayListExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES", arrayList);
        intent.putExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME", str);
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    private RemoteViews f(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? e.layout_kasa_single_shortcut_appwidget : e.layout_tapo_single_shortcut_appwidget);
    }

    private void g(Context context, int i11, @NonNull String str, String str2) {
        new gd0.e(context, true).e(str, i11, str2);
        F(context, AppWidgetManager.getInstance(context), i11, EnumActionState.PROGRESS);
    }

    private EnumActionState h(Intent intent) {
        String stringExtra = intent.getStringExtra("com.tplink.tapo.EXTRA_ACTION_STATE");
        if (TextUtils.isEmpty(stringExtra)) {
            return EnumActionState.INITIAL;
        }
        EnumActionState enumActionStateFromValue = EnumActionState.fromValue(stringExtra);
        return enumActionStateFromValue == null ? EnumActionState.INITIAL : enumActionStateFromValue;
    }

    private int i(Intent intent) {
        return intent.getIntExtra("appWidgetId", 0);
    }

    private ArrayList<String> j(Intent intent) {
        return intent.getExtras().getStringArrayList("com.tplink.tapo.EXTRA_FAILED_DEVICES");
    }

    private String k(Intent intent) {
        return intent.getExtras().getString("com.tplink.tapo.EXTRA_SHORTCUT_NAME");
    }

    private void l(Context context, Intent intent) {
        int i11 = i(intent);
        if (i11 != 0) {
            EnumActionState enumActionStateH = h(intent);
            if (enumActionStateH == EnumActionState.FAILURE && a(intent)) {
                u(context, i11, intent);
            } else {
                F(context, AppWidgetManager.getInstance(context), i11, enumActionStateH);
            }
        }
    }

    private void m(Context context, Intent intent) {
        int i11 = i(intent);
        String str = f10713a;
        qb0.a.d(str, "Pressed widget id - " + i11);
        if (i11 != 0) {
            String strP = p(context, i11);
            if (TextUtils.isEmpty(strP)) {
                return;
            }
            String strK = k(intent);
            g(context, i11, strP, strK);
            qb0.a.q(str, "Exec shortcut - id: " + strP + " shortcut name: " + strK);
        }
    }

    private boolean n(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_STATE_UPDATE".equalsIgnoreCase(intent.getAction());
    }

    private boolean o(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_ITEM_CLICK".equalsIgnoreCase(intent.getAction());
    }

    @Nullable
    private String p(Context context, int i11) {
        String strO = ed0.e.o(context, i11);
        if (TextUtils.isEmpty(strO)) {
            return jd0.a.k(context, i11);
        }
        jd0.a.o(context, i11, strO);
        return strO;
    }

    @Nullable
    private SmartInfo q(Context context, int i11) {
        String strP = p(context, i11);
        if (TextUtils.isEmpty(strP)) {
            return null;
        }
        return jd0.a.i(strP);
    }

    private void r(Context context, RemoteViews remoteViews, int i11, EnumActionState enumActionState, SmartInfo smartInfo) {
        int i12 = a.f10714a[enumActionState.ordinal()];
        if (i12 == 1) {
            remoteViews.setViewVisibility(d.iv_shortcut_icon, 4);
            if (m.i()) {
                remoteViews.setViewVisibility(d.layout_scene_icon, 4);
            }
            remoteViews.setViewVisibility(d.progress_view, 0);
            remoteViews.setViewVisibility(d.iv_action_state, 4);
            remoteViews.setViewVisibility(d.tv_shortcut_name, 0);
            return;
        }
        if (i12 != 2 && i12 != 3) {
            B(context, remoteViews, i11, smartInfo);
            return;
        }
        remoteViews.setViewVisibility(d.iv_shortcut_icon, 4);
        if (m.i()) {
            remoteViews.setViewVisibility(d.layout_scene_icon, 4);
        }
        remoteViews.setViewVisibility(d.progress_view, 4);
        remoteViews.setViewVisibility(d.tv_shortcut_name, 0);
        int i13 = m.i() ? c.widgetui_kasa_ic_action_success : c.widgetui_action_success;
        int i14 = m.i() ? c.widgetui_kasa_ic_action_fail : c.widgetui_action_fail;
        int i15 = d.iv_action_state;
        EnumActionState enumActionState2 = EnumActionState.SUCCESS;
        if (enumActionState != enumActionState2) {
            i13 = i14;
        }
        remoteViews.setImageViewResource(i15, i13);
        remoteViews.setViewVisibility(i15, 0);
        new Handler().postDelayed(new b(context, i11), enumActionState == enumActionState2 ? 1000 : 5000);
    }

    private void s(Context context, int i11, RemoteViews remoteViews, SmartInfo smartInfo) {
        remoteViews.setOnClickPendingIntent(d.ll_root, d(context, i11, smartInfo));
    }

    private void t(Context context, RemoteViews remoteViews, int i11, SmartInfo smartInfo) {
        z(remoteViews, smartInfo);
        y(context, remoteViews, smartInfo, i11);
        s(context, i11, remoteViews, smartInfo);
    }

    private void u(Context context, int i11, Intent intent) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), m.i() ? e.layout_kasa_single_shortcut_appwidget : e.layout_tapo_single_shortcut_appwidget);
        remoteViews.setViewVisibility(d.iv_shortcut_icon, 4);
        if (m.i()) {
            remoteViews.setViewVisibility(d.layout_scene_icon, 4);
        }
        int i12 = d.iv_action_state;
        remoteViews.setViewVisibility(i12, 0);
        remoteViews.setViewVisibility(d.progress_view, 4);
        int i13 = d.tv_shortcut_name;
        remoteViews.setViewVisibility(i13, 0);
        remoteViews.setImageViewResource(i12, c.widgetui_action_fail);
        remoteViews.setTextViewText(i13, context.getString(g.widgetui_app_widget_scene_failed_error));
        remoteViews.setOnClickPendingIntent(d.ll_root, e(context, i11, k(intent), j(intent)));
        AppWidgetManager.getInstance(context).updateAppWidget(i11, remoteViews);
        new Handler().postDelayed(new b(context, i11), 5000L);
    }

    private void v(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(d.tv_shortcut_name, context.getResources().getString(g.widgetui_go_to_kasa));
        Intent intentB = b(context, i11);
        intentB.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.ll_root, c(context, i11, intentB));
    }

    private void w(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setImageViewResource(d.iv_shortcut_icon, zc0.f.icon_network_unstable);
        remoteViews.setTextViewText(d.tv_shortcut_name, context.getResources().getString(g.home_network_unstable));
        Intent intentB = b(context, i11);
        intentB.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.ll_root, c(context, i11, intentB));
    }

    private void x(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setImageViewResource(d.iv_shortcut_icon, c.widgetui_icon_warning);
        remoteViews.setTextViewText(d.tv_shortcut_name, context.getResources().getString(g.widgetui_select_a_shortcut));
        remoteViews.setOnClickPendingIntent(d.ll_root, PendingIntent.getActivity(context, i11, SingleShortcutAppWidgetConfigureActivity.vh(context, i11), ed0.b.c(134217728)));
    }

    private void y(Context context, RemoteViews remoteViews, SmartInfo smartInfo, int i11) {
        jd0.a.l(context, smartInfo.getAvatarUrl(), d.iv_shortcut_icon, remoteViews, i11);
    }

    private void z(RemoteViews remoteViews, SmartInfo smartInfo) {
        remoteViews.setTextViewText(d.tv_shortcut_name, smartInfo.getName());
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        qb0.a.d(f10713a, "onDeleted: " + Arrays.toString(iArr));
        for (int i11 : iArr) {
            jd0.a.h(context, i11);
            ed0.e.j(context, i11);
        }
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        qb0.a.d(f10713a, "onReceive intent: " + intent.toString());
        if (o(intent)) {
            m(context, intent);
            return;
        }
        if (n(intent)) {
            l(context, intent);
            return;
        }
        if ("com.tplink.tapo.ACTION_LOGIN_CLICK".equals(intent.getAction())) {
            ed0.b.f(context);
            return;
        }
        if ("com.tplink.tapo.ACTION_LAUNCH_MAIN_PAGE".equals(intent.getAction())) {
            jd0.a.f(context, intent);
        } else if ("com.tplink.tapo.ACTION_GO_MAINPAGE_CLICK".equals(intent.getAction())) {
            ed0.b.g(context);
        } else {
            super.onReceive(context, intent);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        qb0.a.d(f10713a, "onUpdate - " + Arrays.toString(iArr));
        for (int i11 : iArr) {
            E(context, appWidgetManager, i11);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
    }
}
