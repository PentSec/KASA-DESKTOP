package com.tplink.hellotp.appwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.tplink.hellotp.appwidget.MainAppWidgetProvider;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import com.tplink.libwidgetui.multishortcutswidget.MultiShortcutsRemoteViewsService;
import com.tplink.libwidgetui.multishortcutswidget.a;
import com.tplink.libwidgetui.view.WidgetClickActivity;
import ed0.f;
import j80.b;
import java.util.ArrayList;
import java.util.Arrays;
import w10.c;
import zc0.d;
import zc0.e;
import zc0.g;

/* JADX INFO: loaded from: classes3.dex */
public class MainAppWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10613b = "MainAppWidgetProvider";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10614a = new a();

    private void A(RemoteViews remoteViews, Context context, int i11) {
        Intent intentJ = j(context, i11);
        qb0.a.d(f10613b, "setupRemoteViewForScenes " + i11);
        PendingIntent pendingIntentG = g(context, i11);
        int i12 = d.gridview_shortcuts;
        remoteViews.setRemoteAdapter(i12, intentJ);
        remoteViews.setEmptyView(i12, d.layout_empty);
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.tv_goto_tapo, d(context, i11, intentC));
        remoteViews.setPendingIntentTemplate(i12, pendingIntentG);
    }

    public static void B(Context context) {
        qb0.a.d(f10613b, "triggerAppWidgetUpdate called");
        int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context.getPackageName(), MainAppWidgetProvider.class.getName()));
        String packageName = context.getPackageName();
        Intent intent = new Intent(context, (Class<?>) MainAppWidgetProvider.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("appWidgetIds", appWidgetIds);
        intent.setPackage(packageName);
        context.sendBroadcast(intent);
    }

    public static void C(Context context, int i11) {
        qb0.a.d(f10613b, "triggerAppWidgetUpdate called for widget - " + i11);
        f.b(context, MainAppWidgetProvider.class, i11);
    }

    private void D(Context context, AppWidgetManager appWidgetManager, int i11) {
        E(context, appWidgetManager, i11, EnumActionState.INITIAL);
    }

    private void E(Context context, AppWidgetManager appWidgetManager, int i11, EnumActionState enumActionState) {
        String str = f10613b;
        qb0.a.d(str, "updating widget id - " + i11);
        qb0.a.d(str, "action state - " + enumActionState.getValue());
        if (!b.b()) {
            qb0.a.d(str, "AppStateUtils.hasLoggedInAndNotLogout() = false");
            RemoteViews remoteViewsE = e(context);
            x(context, remoteViewsE, i11);
            z(context, remoteViewsE, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsE);
            return;
        }
        if (!ed0.b.j(context)) {
            qb0.a.d(str, "no network!");
            RemoteViews remoteViewsF = f(context);
            x(context, remoteViewsF, i11);
            y(context, remoteViewsF, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsF);
            return;
        }
        RemoteViews remoteViewsK = k(context);
        x(context, remoteViewsK, i11);
        A(remoteViewsK, context, i11);
        if (m.i() && v()) {
            remoteViewsK.setTextViewText(d.tv_tip, context.getString(g.widgetui_migrate_guide));
        }
        if (enumActionState == EnumActionState.INITIAL) {
            remoteViewsK.setViewVisibility(d.disabled_layout_view, 4);
        } else {
            remoteViewsK.setViewVisibility(d.disabled_layout_view, 4);
        }
        appWidgetManager.updateAppWidget(i11, remoteViewsK);
        F(appWidgetManager, i11);
    }

    private void F(AppWidgetManager appWidgetManager, int i11) {
        appWidgetManager.notifyAppWidgetViewDataChanged(i11, d.gridview_shortcuts);
    }

    private boolean b(Intent intent) {
        return (intent == null || intent.getExtras() == null || !intent.getExtras().containsKey("com.tplink.tapo.EXTRA_FAILED_DEVICES")) ? false : true;
    }

    private Intent c(Context context, int i11) {
        Intent intent = new Intent();
        intent.setClass(context, WidgetClickActivity.class);
        return intent;
    }

    private PendingIntent d(Context context, int i11, Intent intent) {
        return PendingIntent.getActivity(context, ed0.a.a(), intent, ed0.b.c(134217728));
    }

    private RemoteViews e(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? e.kasa_widget_multi_smart_actions_login : e.widget_multi_smart_actions_login);
    }

    private RemoteViews f(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? e.kasa_widget_multi_smart_actions_no_network : e.widget_multi_smart_actions_no_network);
    }

    private PendingIntent g(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) MainAppWidgetProvider.class);
        intent.setAction("com.tplink.tapo.ACTION_ITEM_CLICK");
        intent.setPackage(context.getPackageName());
        intent.putExtra("appWidgetId", i11);
        intent.setData(Uri.parse(intent.toUri(1)));
        return PendingIntent.getBroadcast(context, 0, intent, ed0.b.d(134217728));
    }

    private PendingIntent h(Context context, int i11, String str, ArrayList<String> arrayList) {
        qb0.a.q(f10613b, "Failed Devices: " + xc0.b.k(arrayList));
        Intent intent = new Intent(context, (Class<?>) MainAppWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.setAction("com.tplink.tapo.ACTION_LAUNCH_MAIN_PAGE");
        intent.putStringArrayListExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES", arrayList);
        intent.putExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME", str);
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    private PendingIntent i(Context context, int i11) {
        int[] iArr = {i11};
        String packageName = context.getPackageName();
        Intent intent = new Intent(context, (Class<?>) MainAppWidgetProvider.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("appWidgetIds", iArr);
        intent.setPackage(packageName);
        return PendingIntent.getBroadcast(context, 0, intent, ed0.b.c(134217728));
    }

    private Intent j(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) MultiShortcutsRemoteViewsService.class);
        intent.putExtra("appWidgetId", i11);
        intent.setData(Uri.parse(intent.toUri(1)));
        return intent;
    }

    private RemoteViews k(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? e.layout_kasa_multi_shortcuts_appwidget : e.layout_tapo_multi_shortcuts_appwidget);
    }

    private EnumActionState l(Intent intent) {
        String stringExtra = intent.getStringExtra("com.tplink.tapo.EXTRA_ACTION_STATE");
        if (TextUtils.isEmpty(stringExtra)) {
            return EnumActionState.INITIAL;
        }
        EnumActionState enumActionStateFromValue = EnumActionState.fromValue(stringExtra);
        return enumActionStateFromValue == null ? EnumActionState.INITIAL : enumActionStateFromValue;
    }

    private int m(Intent intent) {
        return intent.getIntExtra("appWidgetId", 0);
    }

    private ArrayList<String> n(Intent intent) {
        return intent.getExtras().getStringArrayList("com.tplink.tapo.EXTRA_FAILED_DEVICES");
    }

    private String o(Intent intent) {
        return intent.getExtras().getString("com.tplink.tapo.EXTRA_SHORTCUT_NAME");
    }

    private void p(Context context, Intent intent) {
        int iM = m(intent);
        if (iM != 0) {
            EnumActionState enumActionStateL = l(intent);
            if (enumActionStateL == EnumActionState.FAILURE && b(intent)) {
                w(context, iM, intent);
            } else {
                E(context, AppWidgetManager.getInstance(context), iM, enumActionStateL);
            }
        }
    }

    private void q(Context context, Intent intent, int i11) {
        qb0.a.d(f10613b, "click action");
        String stringExtra = intent.getStringExtra("com.tplink.iot.EXTRA_ITEM_ID");
        String stringExtra2 = intent.getStringExtra("com.tplink.iot.EXTRA_ITEM_NAME");
        gd0.e eVar = new gd0.e(context, false);
        a aVar = this.f10614a;
        EnumActionState enumActionState = EnumActionState.PROGRESS;
        aVar.e(stringExtra, i11, enumActionState);
        a.d(true);
        eVar.e(stringExtra, i11, stringExtra2);
        E(context, AppWidgetManager.getInstance(context), i11, enumActionState);
    }

    private boolean r(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_STATE_UPDATE".equalsIgnoreCase(intent.getAction());
    }

    private boolean s(Intent intent) {
        return intent != null && intent.getAction().equalsIgnoreCase("com.tplink.tapo.ACTION_ITEM_CLICK");
    }

    private boolean t(Intent intent) {
        return intent != null && "android.appwidget.action.APPWIDGET_UPDATE".equalsIgnoreCase(intent.getAction());
    }

    private boolean v() {
        return c.y() == -1 || c.y() == 0;
    }

    private void w(final Context context, final int i11, Intent intent) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), m.i() ? e.kasa_widget_all_scenes_failed : e.tapo_widget_all_scenes_failed);
        remoteViews.setOnClickPendingIntent(d.go_to_kasa_button, h(context, i11, o(intent), n(intent)));
        remoteViews.setOnClickPendingIntent(d.ok_button, i(context, i11));
        AppWidgetManager.getInstance(context).updateAppWidget(i11, remoteViews);
        this.f10614a.c(i11);
        new Handler().postDelayed(new Runnable() { // from class: z7.a
            @Override // java.lang.Runnable
            public final void run() {
                MainAppWidgetProvider.C(context, i11);
            }
        }, 5000L);
    }

    private void x(Context context, RemoteViews remoteViews, int i11) {
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.image_device, d(context, i11, intentC));
    }

    private void y(Context context, RemoteViews remoteViews, int i11) {
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.widget_multi_shortcuts_root_view, d(context, i11, intentC));
    }

    private void z(Context context, RemoteViews remoteViews, int i11) {
        Intent intentC = c(context, i11);
        intentC.putExtra("WIDGET_LAUNCH_PAGE", 0);
        remoteViews.setOnClickPendingIntent(d.widget_shortcuts_sign_in_button, d(context, i11, intentC));
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iM = m(intent);
        if (s(intent)) {
            q(context, intent, iM);
            return;
        }
        if (t(intent)) {
            qb0.a.d(f10613b, "widget update");
            a.d(false);
            super.onReceive(context, intent);
        } else if (r(intent)) {
            qb0.a.d(f10613b, "action state update");
            p(context, intent);
        } else {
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
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        qb0.a.d(f10613b, "widget ids to update - " + Arrays.toString(iArr));
        for (int i11 : iArr) {
            D(context, appWidgetManager, i11);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
    }
}
