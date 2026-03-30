package dd0;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bumptech.glide.c;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasaapi.widgetapi.camera.CameraMediaData;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.common.listing.StringFilter;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;
import com.tplinkra.network.common.URLBuilder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutionException;
import zc0.g;

/* JADX INFO: compiled from: CameraWidgetHandleUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(String str, String str2) {
        try {
            URLBuilder uRLBuilder = new URLBuilder(str);
            uRLBuilder.a("token", str2);
            return uRLBuilder.b().toString();
        } catch (Exception e11) {
            Log.e("appendUserTokenToUrl", "Get url fail", e11);
            return "";
        }
    }

    public static boolean b(Activity activity) {
        if (activity == null || activity.getDevice() == null) {
            return false;
        }
        return ((activity.getEvent().getData() instanceof CameraEventData) || (activity.getEvent().getData() instanceof VideoSummaryEventData)) && g(activity.getEvent().getData()) != null;
    }

    @WorkerThread
    private static void c(RemoteViews remoteViews, Activity activity, int i11, Context context, AppWidgetManager appWidgetManager, int i12) {
        Bitmap bitmap;
        try {
            String strA = a(g(activity.getEvent().getData()).getUrl(), i());
            qb0.a.d("downloadAndSetImage", "imageURL=" + strA);
            bitmap = c.u(context).f().R0(strA).E0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
        } catch (InterruptedException | ExecutionException e11) {
            Log.e("downloadAndSetImage", "Failed to load image", e11);
            bitmap = null;
        }
        remoteViews.setImageViewBitmap(i11, bitmap);
        appWidgetManager.updateAppWidget(i12, remoteViews);
    }

    public static CameraMediaData d(DeviceContext deviceContext, Activity activity, Image image) {
        return CameraMediaData.a().l(deviceContext.getDeviceId()).k(deviceContext.getDeviceAlias()).m(activity.getEvent().getId()).p(activity.getEvent().getTimestamp()).o(image).j(activity.getId()).n(CameraMediaData.MediaType.SNAP_SHOT).i();
    }

    public static CameraMediaData e(DeviceContext deviceContext, Activity activity, Video video) {
        return CameraMediaData.a().l(deviceContext.getDeviceId()).k(deviceContext.getDeviceAlias()).m(activity.getEvent().getId()).p(activity.getEvent().getTimestamp()).q(video).j(activity.getId()).n(CameraMediaData.MediaType.VIDEO).i();
    }

    public static StringFilter f(DeviceContext deviceContext) {
        StringFilter stringFilter = new StringFilter();
        stringFilter.setKey("device.deviceId");
        stringFilter.setEq(deviceContext.getDeviceId());
        return stringFilter;
    }

    @Nullable
    public static Image g(EventData eventData) {
        if (eventData instanceof CameraEventData) {
            return ((CameraEventData) eventData).getSnapshot();
        }
        if (eventData instanceof VideoSummaryEventData) {
            return ((VideoSummaryEventData) eventData).getSnapshot();
        }
        return null;
    }

    public static List<SimpleSectionedRecyclerViewAdapter.c> h(List<BaseALIoTDevice> list, Context context) {
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (list.get(i12).isCamera() && !list.get(i12).isDeviceOffLine()) {
                i11++;
                z11 = true;
            }
        }
        if (z11) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(0, context.getString(g.iot_cameras)));
        }
        boolean z12 = false;
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (list.get(i13).isCamera() && list.get(i13).isDeviceOffLine()) {
                z12 = true;
            }
        }
        if (z12) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11, context.getString(g.subg_qs_offline_device)));
        }
        return arrayList;
    }

    public static String i() {
        TCAccountBean tCAccountBeanE;
        zp.a aVarG = u10.a.g();
        String token = (aVarG == null || (tCAccountBeanE = aVarG.e()) == null) ? null : tCAccountBeanE.getToken();
        return token == null ? "" : token;
    }

    @Nullable
    public static Video j(EventData eventData) {
        if (eventData instanceof CameraEventData) {
            return ((CameraEventData) eventData).getVideo();
        }
        if (eventData instanceof VideoSummaryEventData) {
            return ((VideoSummaryEventData) eventData).getVideo();
        }
        return null;
    }

    public static List<BaseALIoTDevice> k(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).isCamera() && !list.get(i11).isDeviceOffLine()) {
                arrayList.add(list.get(i11));
            }
        }
        ed0.b.k(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (list.get(i12).isCamera() && list.get(i12).isDeviceOffLine()) {
                arrayList2.add(list.get(i12));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        return arrayList;
    }

    public static void l(Context context, Activity activity, RemoteViews remoteViews, int i11, int i12, AppWidgetManager appWidgetManager) {
        m(remoteViews, activity, i11, context, appWidgetManager, i12);
    }

    private static void m(RemoteViews remoteViews, Activity activity, int i11, Context context, AppWidgetManager appWidgetManager, int i12) {
        if (b(activity)) {
            c(remoteViews, activity, i11, context, appWidgetManager, i12);
        }
    }

    public static String n(String str, String str2) {
        if (str == null || str.isEmpty() || str.equals("null")) {
            return "";
        }
        if (str2 == null || str2.isEmpty()) {
            str2 = "yyyy-MM-dd HH:mm:ss";
        }
        return new SimpleDateFormat(str2).format(new Date(Long.valueOf(str + "000").longValue()));
    }
}
