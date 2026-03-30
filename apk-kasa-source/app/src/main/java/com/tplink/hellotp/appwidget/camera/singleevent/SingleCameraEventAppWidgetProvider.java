package com.tplink.hellotp.appwidget.camera.singleevent;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpmediaother.database.model.c;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libwidgetui.camerawidget.CameraWidgetConfigureActivity;
import com.tplink.libwidgetui.view.WidgetClickActivity;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.events.data.CameraEventData;
import df0.g;
import ed0.e;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import z70.o;
import zc0.d;
import zc0.f;
import ze0.q;

/* JADX INFO: loaded from: classes3.dex */
public class SingleCameraEventAppWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10615b = "SingleCameraEventAppWidgetProvider";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f10616a;

    class a implements g<List<Activity>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10621e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10622f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f10623g;

        a(Context context, String str, int i11, int i12, AppWidgetManager appWidgetManager, int i13, BaseALIoTDevice baseALIoTDevice) {
            this.f10617a = context;
            this.f10618b = str;
            this.f10619c = i11;
            this.f10620d = i12;
            this.f10621e = appWidgetManager;
            this.f10622f = i13;
            this.f10623g = baseALIoTDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<Activity> list) throws Exception {
            qb0.a.d("setCameraActivity", "" + list.size());
            SingleCameraEventAppWidgetProvider.this.f10616a = this.f10617a.getSharedPreferences(SingleCameraEventAppWidgetProvider.f10615b + "camera_timestamp_SP", 0);
            SharedPreferences.Editor editorEdit = SingleCameraEventAppWidgetProvider.this.f10616a.edit();
            if (list.size() > 0) {
                RemoteViews remoteViewsS = SingleCameraEventAppWidgetProvider.this.s(this.f10617a, this.f10618b, this.f10619c, list.get(0), this.f10620d);
                SingleCameraEventAppWidgetProvider.this.M(this.f10617a, remoteViewsS, this.f10619c);
                editorEdit.putLong("TIME_STAMP" + this.f10619c, list.get(0).getEvent().getTimestamp().longValue());
                editorEdit.apply();
                qb0.a.d(SingleCameraEventAppWidgetProvider.f10615b, "now ActivityTimestamp=" + list.get(0).getEvent().getTimestamp());
                SingleCameraEventAppWidgetProvider.this.Q(this.f10617a, list.get(0), remoteViewsS, d.tapo_camera_snapshot_image, this.f10619c, this.f10621e);
                return;
            }
            qb0.a.d(SingleCameraEventAppWidgetProvider.f10615b, "noActivity " + this.f10619c);
            if (this.f10622f == 0) {
                RemoteViews remoteViewsO = SingleCameraEventAppWidgetProvider.this.o(this.f10617a, this.f10623g);
                SingleCameraEventAppWidgetProvider.this.M(this.f10617a, remoteViewsO, this.f10619c);
                editorEdit.putLong("TIME_STAMP" + this.f10619c, -1L);
                editorEdit.apply();
                SingleCameraEventAppWidgetProvider.this.G(this.f10617a, remoteViewsO, this.f10619c, this.f10618b);
                this.f10621e.updateAppWidget(this.f10619c, remoteViewsO);
            }
        }
    }

    class b implements g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f10627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SharedPreferences.Editor f10628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f10629e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10630f;

        b(int i11, Context context, BaseALIoTDevice baseALIoTDevice, SharedPreferences.Editor editor, String str, AppWidgetManager appWidgetManager) {
            this.f10625a = i11;
            this.f10626b = context;
            this.f10627c = baseALIoTDevice;
            this.f10628d = editor;
            this.f10629e = str;
            this.f10630f = appWidgetManager;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d("setCameraActivity", "" + th2.getLocalizedMessage());
            qb0.a.d(SingleCameraEventAppWidgetProvider.f10615b, "noActivity " + this.f10625a);
            RemoteViews remoteViewsO = SingleCameraEventAppWidgetProvider.this.o(this.f10626b, this.f10627c);
            SingleCameraEventAppWidgetProvider.this.M(this.f10626b, remoteViewsO, this.f10625a);
            this.f10628d.putLong("TIME_STAMP" + this.f10625a, -1L);
            this.f10628d.apply();
            SingleCameraEventAppWidgetProvider.this.G(this.f10626b, remoteViewsO, this.f10625a, this.f10629e);
            this.f10630f.updateAppWidget(this.f10625a, remoteViewsO);
        }
    }

    class c implements g<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RemoteViews f10634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10636e;

        class a implements g<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RemoteViews f10638a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f10639b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f10640c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f10641d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ AppWidgetManager f10642e;

            /* JADX INFO: renamed from: com.tplink.hellotp.appwidget.camera.singleevent.SingleCameraEventAppWidgetProvider$c$a$a, reason: collision with other inner class name */
            class C0194a implements g<Boolean> {
                C0194a() {
                }

                @Override // df0.g
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(Boolean bool) throws Exception {
                    qb0.a.c("tapo camera sdcard status = ", bool);
                    if (bool.booleanValue()) {
                        a.this.f10638a.setViewVisibility(d.widget_camera_view_clips, 0);
                        a aVar = a.this;
                        SingleCameraEventAppWidgetProvider.this.U(aVar.f10639b, aVar.f10638a, aVar.f10640c, false, aVar.f10641d);
                    } else {
                        a.this.f10638a.setViewVisibility(d.widget_camera_view_clips, 4);
                    }
                    a aVar2 = a.this;
                    aVar2.f10642e.updateAppWidget(aVar2.f10640c, aVar2.f10638a);
                }
            }

            a(RemoteViews remoteViews, Context context, int i11, String str, AppWidgetManager appWidgetManager) {
                this.f10638a = remoteViews;
                this.f10639b = context;
                this.f10640c = i11;
                this.f10641d = str;
                this.f10642e = appWidgetManager;
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) throws Exception {
                qb0.a.c("tapo camera care status = ", bool);
                if (!bool.booleanValue()) {
                    dd0.b.f(this.f10641d).o0(bf0.a.a()).G(new C0194a()).L0();
                    return;
                }
                this.f10638a.setViewVisibility(d.widget_camera_view_clips, 0);
                SingleCameraEventAppWidgetProvider.this.U(this.f10639b, this.f10638a, this.f10640c, true, this.f10641d);
                this.f10642e.updateAppWidget(this.f10640c, this.f10638a);
            }
        }

        c(String str, Context context, RemoteViews remoteViews, int i11, AppWidgetManager appWidgetManager) {
            this.f10632a = str;
            this.f10633b = context;
            this.f10634c = remoteViews;
            this.f10635d = i11;
            this.f10636e = appWidgetManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Context context, RemoteViews remoteViews, String str, int i11, AppWidgetManager appWidgetManager, com.tplink.libtpmediaother.database.model.c cVar) {
            if (cVar == null || TextUtils.isEmpty(cVar.j())) {
                int i12 = d.tapo_camera_default_image;
                remoteViews.setImageViewResource(i12, f.widget_camera_empty);
                remoteViews.setViewVisibility(i12, 0);
                remoteViews.setInt(d.tapo_camera_snapshot_image, "setBackgroundColor", context.getResources().getColor(zc0.b.grey_20));
            } else {
                try {
                    remoteViews.setImageViewBitmap(d.tapo_camera_snapshot_image, com.bumptech.glide.c.u(context).f().R0(cVar.j()).E0(wb0.a.a(context, 250.0f), wb0.a.a(context, 170.0f)).get());
                } catch (InterruptedException | ExecutionException e11) {
                    Log.e("downloadAndSetImage", "Failed to load image", e11);
                }
            }
            dd0.b.a(str).o0(bf0.a.a()).G(new a(remoteViews, context, i11, str, appWidgetManager)).L0();
        }

        @Override // df0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) throws Exception {
            final String str = this.f10632a;
            final Context context = this.f10633b;
            final RemoteViews remoteViews = this.f10634c;
            final int i11 = this.f10635d;
            final AppWidgetManager appWidgetManager = this.f10636e;
            o.p(str, new h80.b() { // from class: com.tplink.hellotp.appwidget.camera.singleevent.a
                @Override // h80.b
                public final void a(Object obj) {
                    this.f10645a.c(context, remoteViews, str, i11, appWidgetManager, (c) obj);
                }
            });
        }
    }

    private int A(Context context, int i11) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f10615b + "camera_timestamp_SP", 0);
        this.f10616a = sharedPreferences;
        return sharedPreferences.getInt("PREVIEW_POSITION" + i11, 0);
    }

    private Long B(Context context, int i11) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f10615b + "camera_timestamp_SP", 0);
        this.f10616a = sharedPreferences;
        return Long.valueOf(sharedPreferences.getLong("TIME_STAMP" + i11, -1L));
    }

    @Nullable
    private String C(Context context, int i11) {
        String strK = e.k(context, i11);
        if (TextUtils.isEmpty(strK)) {
            return null;
        }
        return ac0.a.h(strK);
    }

    private void D(Context context, RemoteViews remoteViews, int i11, BaseALIoTDevice baseALIoTDevice) {
        Intent intentJ = j(context, i11);
        intentJ.putExtra("WIDGET_LAUNCH_PAGE", 2);
        intentJ.putExtra("troubleshooting_device_id_md5", baseALIoTDevice.getDeviceIdMD5());
        intentJ.putExtra("device_hw_ver", baseALIoTDevice.getDeviceHwVer());
        intentJ.putExtra("device_model", baseALIoTDevice.getDeviceModel());
        intentJ.putExtra("device_type", baseALIoTDevice.getDeviceType());
        remoteViews.setOnClickPendingIntent(d.go_to_troubleshooting_button, k(context, i11, intentJ));
    }

    private void E(RemoteViews remoteViews, int i11) {
        for (int i12 = 0; i12 < 6; i12++) {
            remoteViews.setImageViewResource(w(i12), zc0.c.widgetui_camera_dot_shape_not_choosed);
        }
        remoteViews.setImageViewResource(w(i11), zc0.c.widgetui_camera_dot_shape_choosed);
    }

    private void F(RemoteViews remoteViews, Activity activity) {
        String strN = dd0.a.n("" + (activity.getEvent().getTimestamp().longValue() / 1000), "HH:mm");
        qb0.a.d(f10615b, "timeStamp2Date =" + strN);
        remoteViews.setTextViewText(d.widget_camera_time, SSLClient.WHITE_SPACE + strN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(Context context, RemoteViews remoteViews, int i11, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        Intent intentJ = j(context, i11);
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            intentJ.putExtra("WIDGET_LAUNCH_PAGE", 3);
            intentJ.putExtra("EXTRA_KEY_DEVICE_ID", baseALIoTDeviceW0.getDeviceId());
            intentJ.putExtra("EXTRA_IS_WATCH_LIVE", false);
            intentJ.putExtra("EXTRA_FORCE_LANDSCAPE", false);
            intentJ.putExtra("EXTRA_SHOW_CLIP_STILL_PROCESSING", false);
            qb0.a.d(f10615b, "onReceive kasaCamera！");
        } else if (baseALIoTDeviceW0 instanceof ALCameraDevice) {
            qb0.a.d(f10615b, "onReceive tapoCamera！");
            intentJ.putExtra("WIDGET_LAUNCH_PAGE", 4);
            intentJ.putExtra("device_id_md5", str);
            intentJ.putExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_GO_LIVE", true);
        }
        remoteViews.setOnClickPendingIntent(d.widget_camera_go_live, k(context, i11, intentJ));
    }

    private void H(RemoteViews remoteViews, String str, Context context) {
        remoteViews.setImageViewBitmap(d.image_device, dd0.b.d(str, context));
    }

    private void I(RemoteViews remoteViews, String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        String deviceName = baseALIoTDeviceW0.getDeviceName();
        qb0.a.d(f10615b, "iotDevice.getDeviceName() =" + baseALIoTDeviceW0.getDeviceName());
        remoteViews.setTextViewText(d.text_title, deviceName);
    }

    private void J(Context context, RemoteViews remoteViews, int i11) {
        Intent intentM = m(context, i11);
        intentM.setAction("com.tplink.tapo.ACTION_CAMERA_NEXT_CLICK");
        remoteViews.setOnClickPendingIntent(d.tapo_camera_snapshot_next, r(context, i11, intentM));
    }

    private void K(Context context, RemoteViews remoteViews, int i11) {
        Intent intentM = m(context, i11);
        intentM.setAction("com.tplink.tapo.ACTION_CAMERA_PRE_CLICK");
        remoteViews.setOnClickPendingIntent(d.tapo_camera_snapshot_pre, r(context, i11, intentM));
    }

    private void L(Context context, RemoteViews remoteViews, int i11) {
        Intent intentJ = j(context, i11);
        intentJ.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.widget_go_to_app_root_view, k(context, i11, intentJ));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(Context context, RemoteViews remoteViews, int i11) {
        Intent intentJ = j(context, i11);
        intentJ.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.image_device, k(context, i11, intentJ));
    }

    private void N(Context context, int i11, Activity activity, Bundle bundle) {
        DeviceContextImpl deviceContext;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(C(context, i11));
        if ((baseALIoTDeviceW0 instanceof ALKasaDevice) && (deviceContext = ((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext()) != null && dd0.a.b(activity)) {
            Video videoJ = dd0.a.j(activity.getEvent().getData());
            Image imageG = dd0.a.g(activity.getEvent().getData());
            if (videoJ == null || imageG == null) {
                return;
            }
            if (((CameraEventData) activity.getEvent().getData()).getCloudStorageEnabled().booleanValue()) {
                String strL = u10.a.l();
                bundle.putString("EXTRA_CLIP_DATA", xc0.b.g(dd0.a.e(deviceContext, activity, Video.builder().resolution(videoJ.getResolution()).duration(videoJ.getDuration()).url(dd0.a.a(videoJ.getUrl(), strL)).streamUrl(dd0.a.a(videoJ.getStreamUrl(), strL)).size(videoJ.getSize()).build())));
            } else {
                bundle.putString("EXTRA_CLIP_DATA", xc0.b.g(dd0.a.d(deviceContext, activity, imageG)));
            }
            bundle.putString("EXTRA_FILTER", xc0.b.g(dd0.a.f(deviceContext)));
        }
    }

    private void O(Context context, RemoteViews remoteViews, int i11, Activity activity, String str) {
        Bundle bundle = new Bundle();
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        Intent intentJ = j(context, i11);
        if (m.i()) {
            N(context, i11, activity, bundle);
            bundle.putInt("WIDGET_LAUNCH_PAGE", 7);
        } else {
            T(activity, bundle);
            bundle.putInt("WIDGET_LAUNCH_PAGE", 8);
            if (baseALIoTDeviceW0 != null) {
                bundle.putString("EXTRA_KEY_DEVICE_ID", baseALIoTDeviceW0.getDeviceId());
            }
        }
        intentJ.putExtras(bundle);
        remoteViews.setOnClickPendingIntent(d.widget_camera_view_clips, k(context, i11, intentJ));
    }

    private void P(Context context, RemoteViews remoteViews, int i11) {
        Intent intentJ = j(context, i11);
        intentJ.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(d.widget_camera_no_network_rootview, k(context, i11, intentJ));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(Context context, Activity activity, RemoteViews remoteViews, int i11, int i12, AppWidgetManager appWidgetManager) {
        dd0.a.l(context, activity, remoteViews, i11, i12, appWidgetManager);
    }

    private void R(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setOnClickPendingIntent(d.select_device_button, PendingIntent.getActivity(context, i11, CameraWidgetConfigureActivity.c(context, i11), ed0.b.c(134217728)));
    }

    private void S(Context context, RemoteViews remoteViews, int i11) {
        Intent intentJ = j(context, i11);
        intentJ.putExtra("WIDGET_LAUNCH_PAGE", 0);
        remoteViews.setOnClickPendingIntent(d.sign_in_button, k(context, i11, intentJ));
    }

    private void T(Activity activity, Bundle bundle) {
        Video videoJ = dd0.a.j(activity.getEvent().getData());
        if (videoJ == null || videoJ.getStreamUrl() == null) {
            return;
        }
        bundle.putString("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_STREAM_URL", videoJ.getStreamUrl());
        bundle.putString("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_ID", activity.getEvent().getId());
        if (videoJ.getDuration() == null) {
            bundle.putLong("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_VIDEO_DURATION", -1L);
        } else {
            bundle.putLong("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_VIDEO_DURATION", videoJ.getDuration().longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(Context context, RemoteViews remoteViews, int i11, boolean z11, String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        Intent intentJ = j(context, i11);
        if (z11) {
            if (baseALIoTDeviceW0 instanceof ALCameraDevice) {
                intentJ.putExtra("WIDGET_LAUNCH_PAGE", 6);
                intentJ.putExtra("device_id_md5", str);
                qb0.a.d(f10615b, "onReceive tapoCamera！");
            }
        } else if (baseALIoTDeviceW0 instanceof ALCameraDevice) {
            intentJ.putExtra("WIDGET_LAUNCH_PAGE", 5);
            intentJ.putExtra("device_id_md5", str);
        }
        remoteViews.setOnClickPendingIntent(d.widget_camera_view_clips, k(context, i11, intentJ));
    }

    public static void V(Context context) {
        ed0.f.a(context, SingleCameraEventAppWidgetProvider.class);
    }

    public static void W(Context context, int i11) {
        ed0.f.b(context, SingleCameraEventAppWidgetProvider.class, i11);
        qb0.a.d(f10615b, "onReceive appWidgetId=" + i11);
    }

    @SuppressLint({"CheckResult"})
    private void X(Context context, AppWidgetManager appWidgetManager, int i11, int i12) {
        long jB;
        int i13;
        String str = f10615b;
        qb0.a.d(str, "updateAppWidget");
        if (!j80.b.b()) {
            qb0.a.d(str, "AppStateUtils.hasLoggedIn()=false");
            RemoteViews remoteViewsT = t(context);
            M(context, remoteViewsT, i11);
            S(context, remoteViewsT, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsT);
            return;
        }
        if (!ed0.b.j(context)) {
            qb0.a.d(str, "no network!");
            RemoteViews remoteViewsQ = q(context);
            M(context, remoteViewsQ, i11);
            P(context, remoteViewsQ, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsQ);
            return;
        }
        if (ed0.b.i()) {
            RemoteViews remoteViewsN = n(context);
            L(context, remoteViewsN, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsN);
            return;
        }
        String strC = C(context, i11);
        if (strC == null || !ed0.b.h(strC)) {
            qb0.a.q(str, "Unable to find corresponding device for appWidgetId: " + i11);
            RemoteViews remoteViewsP = p(context);
            M(context, remoteViewsP, i11);
            R(context, remoteViewsP, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsP);
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strC);
        if (baseALIoTDeviceW0 == null) {
            qb0.a.q(str, "iotDevice==null" + i11);
            return;
        }
        if (!m.i() && baseALIoTDeviceW0.isDeviceOffLine()) {
            qb0.a.d(str, "DeviceOffLine appWidgetId: " + i11);
            RemoteViews remoteViewsL = l(context, strC);
            M(context, remoteViewsL, i11);
            D(context, remoteViewsL, i11, baseALIoTDeviceW0);
            appWidgetManager.updateAppWidget(i11, remoteViewsL);
            return;
        }
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str + "camera_timestamp_SP", 0);
        this.f10616a = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (i12 == 0) {
            jB = -1L;
            editorEdit.putInt("PREVIEW_POSITION" + i11, 0);
            i13 = 0;
        } else {
            jB = B(context, i11);
            int iA = A(context, i11);
            if (i12 == 1) {
                if (iA == 5) {
                    return;
                }
                iA++;
                editorEdit.putInt("PREVIEW_POSITION" + i11, iA);
                z11 = true;
            } else if (iA == 0) {
                editorEdit.putInt("PREVIEW_POSITION" + i11, 0);
            } else {
                editorEdit.putInt("PREVIEW_POSITION" + i11, iA - 1);
                iA += -1;
            }
            i13 = iA;
        }
        editorEdit.apply();
        qb0.a.d(str, "position=" + i13);
        BaseALIoTDevice baseALIoTDeviceW02 = TPIoTClientManager.W0(strC);
        if (baseALIoTDeviceW02 instanceof ALKasaDevice) {
            a20.e.f(strC, jB, z11).o0(jf0.a.d()).E(new b(i11, context, baseALIoTDeviceW0, editorEdit, strC, appWidgetManager)).G(new a(context, strC, i11, i13, appWidgetManager, i12, baseALIoTDeviceW0)).L0();
        } else if (baseALIoTDeviceW02 instanceof ALCameraDevice) {
            RemoteViews remoteViewsU = u(context, strC, i11);
            M(context, remoteViewsU, i11);
            q.h0(1).o0(jf0.a.c()).G(new c(strC, context, remoteViewsU, i11, appWidgetManager)).L0();
        }
    }

    private Intent j(Context context, int i11) {
        Intent intent = new Intent();
        intent.setClass(context, WidgetClickActivity.class);
        return intent;
    }

    private PendingIntent k(Context context, int i11, Intent intent) {
        return PendingIntent.getActivity(context, ed0.a.a(), intent, ed0.b.c(134217728));
    }

    private RemoteViews l(Context context, String str) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_camera_check_device_offline : zc0.e.widget_camera_check_device_offline);
        I(remoteViews, str);
        H(remoteViews, str, context);
        return remoteViews;
    }

    private Intent m(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) SingleCameraEventAppWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.putExtra("appWidgetId", i11);
        return intent;
    }

    private RemoteViews n(Context context) {
        return new RemoteViews(context.getPackageName(), zc0.e.kasa_widget_camera_go_to_app);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RemoteViews o(Context context, BaseALIoTDevice baseALIoTDevice) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_camera_no_activities : zc0.e.widget_camera_no_activities);
        H(remoteViews, baseALIoTDevice.getDeviceIdMD5(), context);
        remoteViews.setTextViewText(d.text_title, baseALIoTDevice.getDeviceName());
        remoteViews.setTextViewText(d.widget_string_from_device_name, "[" + baseALIoTDevice.getDeviceName() + "]");
        return remoteViews;
    }

    private RemoteViews p(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_camera_select_a_device : zc0.e.widget_camera_select_a_device);
    }

    private RemoteViews q(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_camera_no_network : zc0.e.widget_camera_no_network);
    }

    private PendingIntent r(Context context, int i11, Intent intent) {
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RemoteViews s(Context context, String str, int i11, Activity activity, int i12) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_camera : zc0.e.tapo_widget_camera);
        I(remoteViews, str);
        H(remoteViews, str, context);
        F(remoteViews, activity);
        E(remoteViews, i12);
        K(context, remoteViews, i11);
        J(context, remoteViews, i11);
        G(context, remoteViews, i11, str);
        O(context, remoteViews, i11, activity, str);
        return remoteViews;
    }

    private RemoteViews t(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_camera_sign_in : zc0.e.widget_camera_sign_in);
    }

    private RemoteViews u(Context context, String str, int i11) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_camera : zc0.e.tapo_widget_camera);
        I(remoteViews, str);
        H(remoteViews, str, context);
        remoteViews.setViewVisibility(d.ll_detected_time, 4);
        remoteViews.setViewVisibility(d.ll_choose_views, 4);
        remoteViews.setViewVisibility(d.tapo_camera_snapshot_pre, 8);
        remoteViews.setViewVisibility(d.tapo_camera_snapshot_next, 8);
        G(context, remoteViews, i11, str);
        return remoteViews;
    }

    private int v(Intent intent) {
        return intent.getIntExtra("appWidgetId", -1);
    }

    private int w(int i11) {
        if (i11 == 0) {
            return d.camera_snapshot_pos_0;
        }
        if (i11 == 1) {
            return d.camera_snapshot_pos_1;
        }
        if (i11 == 2) {
            return d.camera_snapshot_pos_2;
        }
        if (i11 == 3) {
            return d.camera_snapshot_pos_3;
        }
        if (i11 == 4) {
            return d.camera_snapshot_pos_4;
        }
        if (i11 != 5) {
            return -1;
        }
        return d.camera_snapshot_pos_5;
    }

    private void x(Context context, Intent intent) {
        int iV = v(intent);
        if (iV != -1) {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            if (y(intent)) {
                qb0.a.d(f10615b, "handleOnReceiveClickActionPreNext  isClickActionPre");
                X(context, appWidgetManager, iV, 2);
            } else {
                qb0.a.d(f10615b, "handleOnReceiveClickActionPreNext  isClickActionNext");
                X(context, appWidgetManager, iV, 1);
            }
        }
    }

    private boolean y(Intent intent) {
        return intent != null && "com.tplink.tapo.ACTION_CAMERA_PRE_CLICK".equalsIgnoreCase(intent.getAction());
    }

    private boolean z(Intent intent) {
        return intent != null && ("com.tplink.tapo.ACTION_CAMERA_PRE_CLICK".equalsIgnoreCase(intent.getAction()) || "com.tplink.tapo.ACTION_CAMERA_NEXT_CLICK".equalsIgnoreCase(intent.getAction()));
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        qb0.a.d(f10615b, "onDeleted - " + Arrays.toString(iArr));
        for (int i11 : iArr) {
            e.f(context, i11);
        }
        super.onDeleted(context, iArr);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        qb0.a.d(f10615b, "onDisabled");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        super.onEnabled(context);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str = f10615b;
        qb0.a.d(str, "onReceive" + intent.getAction());
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        qb0.a.d(str, "onReceive appWidgetId getIntExtra=" + intExtra + "deviceidmd5=" + C(context, intExtra));
        super.onReceive(context, intent);
        if (z(intent)) {
            x(context, intent);
            return;
        }
        if (!"com.tplink.tapo.ACTION_VIEW_CLIPS_GO_TO_CLOUD_CLICK".equals(intent.getAction())) {
            if ("com.tplink.tapo.ACTION_VIEW_CLIPS_GO_TO_PLAYBACK_CLICK".equals(intent.getAction())) {
                String strC = C(context, intExtra);
                if (TPIoTClientManager.W0(strC) instanceof ALCameraDevice) {
                    h10.a.c(context, strC);
                    return;
                }
                return;
            }
            if ("com.tplink.tapo.ACTION_CAMERA_GO_LIVE_CLICK".equals(intent.getAction())) {
                String strC2 = C(context, intExtra);
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strC2);
                if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
                    qb0.a.d(str, "onReceive kasaCamera！");
                    return;
                } else {
                    if (baseALIoTDeviceW0 instanceof ALCameraDevice) {
                        qb0.a.d(str, "onReceive tapoCamera！");
                        h10.a.a(context, strC2);
                        return;
                    }
                    return;
                }
            }
            if ("com.tplink.tapo.ACTION_LOGIN_CLICK".equals(intent.getAction())) {
                ed0.b.f(context);
                return;
            } else if ("com.tplink.tapo.ACTION_CHECK_NETWORK_CLICK".equals(intent.getAction())) {
                ed0.b.e(context, C(context, intExtra));
                return;
            } else {
                if ("com.tplink.tapo.ACTION_GO_MAINPAGE_CLICK".equals(intent.getAction())) {
                    ed0.b.g(context);
                    return;
                }
                return;
            }
        }
        String strC3 = C(context, intExtra);
        BaseALIoTDevice baseALIoTDeviceW02 = TPIoTClientManager.W0(strC3);
        if (!(baseALIoTDeviceW02 instanceof ALKasaDevice)) {
            if (baseALIoTDeviceW02 instanceof ALCameraDevice) {
                h10.a.b(context, strC3);
                qb0.a.d(str, "onReceive tapoCamera！");
                return;
            }
            return;
        }
        ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDeviceW02;
        if (m.i()) {
            String stringExtra = intent.getStringExtra("EXTRA_CLIP_DATA");
            String stringExtra2 = intent.getStringExtra("EXTRA_FILTER");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                b10.a.b(context, stringExtra, stringExtra2);
            }
        } else {
            String stringExtra3 = intent.getStringExtra("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_STREAM_URL");
            String stringExtra4 = intent.getStringExtra("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_ID");
            long longExtra = intent.getLongExtra("com.tplink.tapo.EXTRA_CAMERA_ACTIVITY_DATA_VIDEO_DURATION", 0L);
            qb0.a.d(str, "onReceive kasaCamera！" + stringExtra3 + "  " + stringExtra4 + "  " + longExtra);
            b10.a.d(context, aLKasaDevice.getDeviceId(), stringExtra3, stringExtra4, longExtra);
        }
        qb0.a.d(str, "onReceive kasaCamera！");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        qb0.a.d(f10615b, "onUpdate");
        for (int i11 : iArr) {
            X(context, appWidgetManager, i11, 0);
        }
    }
}
