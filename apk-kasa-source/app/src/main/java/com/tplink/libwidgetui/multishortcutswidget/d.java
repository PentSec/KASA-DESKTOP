package com.tplink.libwidgetui.multishortcutswidget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.tplink.hellotp.appwidget.MainAppWidgetProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import df0.g;
import gd0.f;
import java.util.ArrayList;
import java.util.List;
import zc0.e;

/* JADX INFO: compiled from: MultiShortcutsRemoteViewsFactory.java */
/* JADX INFO: loaded from: classes6.dex */
class d implements RemoteViewsService.RemoteViewsFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f71517e = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f71518a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71521d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<f> f71520c = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.libwidgetui.multishortcutswidget.a f71519b = new com.tplink.libwidgetui.multishortcutswidget.a();

    /* JADX INFO: compiled from: MultiShortcutsRemoteViewsFactory.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71522a;

        static {
            int[] iArr = new int[EnumActionState.values().length];
            f71522a = iArr;
            try {
                iArr[EnumActionState.FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71522a[EnumActionState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71522a[EnumActionState.PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MultiShortcutsRemoteViewsFactory.java */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f71523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f71524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.tplink.libwidgetui.multishortcutswidget.a f71525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f71526d;

        b(Context context, int i11, com.tplink.libwidgetui.multishortcutswidget.a aVar, String str) {
            this.f71523a = context;
            this.f71524b = i11;
            this.f71525c = aVar;
            this.f71526d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d(d.f71517e, "resetting scene to initial state and triggering widget update");
            this.f71525c.e(this.f71526d, this.f71524b, EnumActionState.INITIAL);
            MainAppWidgetProvider.C(this.f71523a, this.f71524b);
        }
    }

    public d(Context context, Intent intent) {
        this.f71518a = context;
        this.f71521d = intent.getIntExtra("appWidgetId", 0);
    }

    private void d(RemoteViews remoteViews, f fVar) {
        qb0.a.d(f71517e, "bindView");
        remoteViews.setTextViewText(zc0.d.sceneNameView, fVar.d());
        jd0.a.n(this.f71518a, fVar.b(), zc0.d.sceneIconImageView, remoteViews, this.f71521d);
        m(remoteViews, fVar);
        l(remoteViews, fVar);
    }

    private List<SmartInfo> e() {
        return jd0.a.c();
    }

    private f f(int i11) {
        if (!this.f71520c.isEmpty()) {
            try {
                return this.f71520c.get(i11);
            } catch (IndexOutOfBoundsException e11) {
                Log.e(f71517e, Log.getStackTraceString(e11));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Throwable th2) throws Exception {
        qb0.a.f(f71517e, "Failed to load shortcuts: " + th2.getMessage());
    }

    private void h() {
        j();
        qb0.a.d(f71517e, "loadShortcutsAsynchronously: " + xc0.b.g(this.f71520c));
        jd0.a.g().G(new g() { // from class: com.tplink.libwidgetui.multishortcutswidget.b
            @Override // df0.g
            public final void accept(Object obj) {
                this.f71516a.k((List) obj);
            }
        }).E(new g() { // from class: com.tplink.libwidgetui.multishortcutswidget.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                d.g((Throwable) obj);
            }
        }).L0();
    }

    private void i() {
        j();
        List<SmartInfo> listB = jd0.a.g().t0(e()).b();
        if (listB != null) {
            k(listB);
        }
        qb0.a.d(f71517e, "loadScenesSynchronously: " + xc0.b.i(this.f71520c));
    }

    private void j() {
        List<SmartInfo> listE = e();
        if (!listE.isEmpty()) {
            k(listE);
        }
        qb0.a.d(f71517e, "loadShortcutsFromCache: " + xc0.b.i(this.f71520c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(List<SmartInfo> list) {
        qb0.a.d(f71517e, "seedViewModelsFrom");
        ArrayList arrayList = new ArrayList();
        for (SmartInfo smartInfo : list) {
            arrayList.add(f.a(smartInfo.getId(), smartInfo.getName(), smartInfo.getAvatarUrl()));
        }
        this.f71520c.clear();
        this.f71520c.addAll(arrayList);
    }

    private void l(RemoteViews remoteViews, f fVar) {
        Bundle bundle = new Bundle();
        bundle.putString("com.tplink.iot.EXTRA_ITEM_ID", fVar.c());
        bundle.putString("com.tplink.iot.EXTRA_ITEM_NAME", fVar.d());
        Intent intent = new Intent();
        intent.putExtras(bundle);
        remoteViews.setOnClickFillInIntent(zc0.d.sceneItem, intent);
    }

    private void m(RemoteViews remoteViews, f fVar) {
        EnumActionState enumActionStateA = this.f71519b.a(fVar.c(), this.f71521d);
        int i11 = a.f71522a[enumActionStateA.ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                remoteViews.setViewVisibility(zc0.d.progress_view, 0);
                remoteViews.setViewVisibility(zc0.d.scene_button_layout, 4);
                return;
            } else {
                remoteViews.setViewVisibility(zc0.d.progress_view, 4);
                remoteViews.setViewVisibility(zc0.d.scene_button_layout, 0);
                remoteViews.setViewVisibility(zc0.d.image_action_state, 4);
                return;
            }
        }
        remoteViews.setViewVisibility(zc0.d.progress_view, 4);
        remoteViews.setViewVisibility(zc0.d.scene_button_layout, 4);
        int i12 = m.i() ? zc0.c.widgetui_kasa_ic_action_success : zc0.c.widgetui_action_success;
        int i13 = m.i() ? zc0.c.widgetui_kasa_ic_action_fail : zc0.c.widgetui_action_fail;
        int i14 = zc0.d.image_action_state;
        EnumActionState enumActionState = EnumActionState.SUCCESS;
        if (enumActionStateA != enumActionState) {
            i12 = i13;
        }
        remoteViews.setImageViewResource(i14, i12);
        remoteViews.setViewVisibility(i14, 0);
        Log.d(f71517e, "triggering post delayed UI update");
        new Handler(Looper.getMainLooper()).postDelayed(new b(this.f71518a, this.f71521d, this.f71519b, fVar.c()), enumActionStateA == enumActionState ? 1000 : 5000);
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public int getCount() {
        return this.f71520c.size();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public RemoteViews getLoadingView() {
        return null;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public RemoteViews getViewAt(int i11) {
        qb0.a.d(f71517e, "getViewAt position=" + i11);
        RemoteViews remoteViews = new RemoteViews(this.f71518a.getPackageName(), m.i() ? e.kasa_widget_scene_item : e.tapo_widget_scene_item);
        f fVarF = f(i11);
        if (fVarF != null) {
            d(remoteViews, fVarF);
        }
        return remoteViews;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public int getViewTypeCount() {
        return 1;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onCreate() {
        this.f71519b.c(this.f71521d);
        qb0.a.d(f71517e, "onCreate");
        h();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onDataSetChanged() {
        qb0.a.d(f71517e, "onDataSetChanged called");
        if (!j80.b.b() || this.f71519b.b()) {
            return;
        }
        i();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onDestroy() {
        this.f71520c.clear();
        this.f71519b.c(this.f71521d);
    }
}
