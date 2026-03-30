package ad0;

import a20.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.VectorDrawable;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.bumptech.glide.h;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.lightingeffects.impl.ExpandLightingEffectRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import nf0.d;
import zc0.c;
import zc0.f;
import zc0.g;

/* JADX INFO: compiled from: WidgetBulbHandleUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f343a = new d(c.app_widget_image_pill_mask);

    public static void a(RemoteViews remoteViews, int i11, int i12, int i13, LightState lightState, Context context, boolean z11, boolean z12) {
        remoteViews.setViewVisibility(i11, 0);
        remoteViews.setViewVisibility(i12, 0);
        if (bd0.b.b(lightState)) {
            qb0.a.d("bindKasaPresetView", "isLightingEffectMode=true");
            s(remoteViews, i11, i12, lightState, context);
        } else {
            qb0.a.d("bindKasaPresetView", "isLightingEffectMode=false");
            remoteViews.setImageViewBitmap(i11, k(lightState, context, z11, z12, i13));
            remoteViews.setViewVisibility(i12, 8);
        }
        if (lightState.getBrightness() == null || z11 || z12) {
            return;
        }
        qb0.a.d("bindKasaPresetView", "hasColorSupported=false");
        remoteViews.setTextViewText(i13, String.valueOf(lightState.getBrightness()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(RemoteViews remoteViews, int i11, int i12, int i13, LightStateBean lightStateBean, Context context, boolean z11, boolean z12) {
        Bitmap bitmap;
        int i14 = 0;
        remoteViews.setViewVisibility(i11, 0);
        remoteViews.setViewVisibility(i12, 0);
        if (lightStateBean.getLightingEffectData() != null) {
            qb0.a.d("bindTapoPresetView", "isLightingEffectMode=true");
            LightingEffectData lightingEffectData = lightStateBean.getLightingEffectData();
            if (lightingEffectData != null) {
                if (cd0.a.a(lightingEffectData)) {
                    qb0.a.d("bindTapoPresetView", "颜色自定义混合？");
                    ArrayList<Integer> arrayListH = h(lightingEffectData.sequence);
                    if (!z12) {
                        qb0.a.d("bindTapoPresetView", "颜色平分混合");
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            Integer[] numArr = lightingEffectData.segments;
                            if (i14 >= numArr.length) {
                                break;
                            }
                            if (i14 == 0) {
                                arrayList.add(numArr[i14]);
                            } else {
                                arrayList.add(Integer.valueOf(numArr[i14].intValue() - lightingEffectData.segments[i14 - 1].intValue()));
                            }
                            i14++;
                        }
                        remoteViews.setImageViewBitmap(i11, d(arrayList, arrayListH, context));
                        remoteViews.setViewVisibility(i12, 8);
                    }
                } else {
                    ArrayList<Integer> arrayListH2 = h(lightingEffectData.display_colors);
                    qb0.a.d("bindTapoPresetView", "预定义图片custom" + lightingEffectData.custom);
                    if (lightingEffectData.custom.intValue() == 0) {
                        qb0.a.d("bindTapoPresetView", "预定义图片name" + lightingEffectData.name);
                        try {
                            bitmap = (Bitmap) com.bumptech.glide.c.u(context.getApplicationContext()).f().L0(ed0.b.a(n(context, lightingEffectData.name))).p0(true).s0(f343a).E0(a30.d.a(42, context), a30.d.a(28, context)).get();
                        } catch (InterruptedException | ExecutionException e11) {
                            e11.printStackTrace();
                            bitmap = null;
                        }
                        remoteViews.setImageViewBitmap(i12, bitmap);
                        remoteViews.setViewVisibility(i11, 8);
                    } else if (!z12) {
                        qb0.a.d("bindTapoPresetView", "颜色平分混合");
                        ArrayList arrayList2 = new ArrayList();
                        while (i14 < arrayListH2.size()) {
                            arrayList2.add(1);
                            i14++;
                        }
                        remoteViews.setImageViewBitmap(i11, d(arrayList2, arrayListH2, context));
                        remoteViews.setViewVisibility(i12, 8);
                    }
                }
            }
        } else {
            qb0.a.d("bindKasaPresetView", "isLightingEffectMode=false");
            remoteViews.setImageViewBitmap(i11, l(lightStateBean, context, z11, z12));
            remoteViews.setViewVisibility(i12, 8);
        }
        if (z11) {
            return;
        }
        qb0.a.d("bindKasaPresetView", "hasColorSupported=false");
        remoteViews.setTextViewText(i13, String.valueOf(lightStateBean.getBrightness()));
    }

    public static LightState c() {
        LightState lightState = new LightState();
        lightState.setMode(LightMode.NORMAL);
        lightState.setRelayState(1);
        lightState.setBrightness(1);
        return lightState;
    }

    private static Bitmap d(ArrayList<Integer> arrayList, ArrayList<Integer> arrayList2, Context context) {
        return e(arrayList, arrayList2, context, true);
    }

    private static Bitmap e(ArrayList<Integer> arrayList, ArrayList<Integer> arrayList2, Context context, boolean z11) {
        int iA = a30.d.a(52, context);
        int iA2 = a30.d.a(28, context);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA, iA2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setStrokeWidth(5.0f);
        RectF rectF = new RectF(0.0f, 0.0f, iA, iA2);
        float fA = a30.d.a(1, context);
        RectF rectF2 = new RectF(((iA * 1) / 14) + 0.0f, ((iA2 * 1) / 10) + 0.0f, ((iA * 13) / 14) - 0.0f, (r9 / 10) - 0.0f);
        float f11 = (iA * 11) / 56;
        float f12 = (iA2 * 9) / 40;
        float f13 = (iA * 45) / 56;
        float f14 = (iA2 * 31) / 40;
        RectF rectF3 = new RectF(f11 + 0.0f, f12 + 0.0f, f13 - 0.0f, f14 - 0.0f);
        RectF rectF4 = new RectF(f11 + fA, f12 + fA, f13 - fA, f14 - fA);
        int i11 = 0;
        int iIntValue = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            iIntValue += arrayList.get(i12).intValue();
        }
        float f15 = -180.0f;
        while (i11 < arrayList.size()) {
            paint.setColor(arrayList2.get(i11).intValue());
            float fIntValue = 360.0f;
            if (iIntValue != 0) {
                fIntValue = 360.0f * (arrayList.get(i11).intValue() / iIntValue);
            }
            float f16 = fIntValue;
            canvas.drawArc(rectF, f15, f16, true, paint);
            f15 += f16;
            i11++;
            rectF3 = rectF3;
        }
        RectF rectF5 = rectF3;
        paint.setColor(-1);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iA, iA2, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap2).drawRoundRect(rectF2, a30.d.a(100, context), a30.d.a(100, context), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, paint);
        bitmapCreateBitmap2.recycle();
        if (z11) {
            paint.setXfermode(null);
            paint.setColor(context.getResources().getColor(zc0.b.widget_grey));
            canvas.drawRoundRect(rectF5, a30.d.a(100, context), a30.d.a(100, context), paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            paint.setColor(-1);
            canvas.drawRoundRect(rectF4, a30.d.a(100, context), a30.d.a(100, context), paint);
        }
        paint.setXfermode(null);
        return bitmapCreateBitmap;
    }

    private static int f(Integer num) {
        return ColorUtils.HSLToColor(new float[]{48.0f, Utils.J(num, 1) / 100.0f, 0.77f});
    }

    private static Integer g(Integer[] numArr) {
        int[] iArrP = p(Utils.J(numArr[0], 0), Utils.J(numArr[1], 0) / 100.0f, 1.0f);
        qb0.a.d("getColorFromHSB", "r=" + iArrP[0] + "g=" + iArrP[1] + "b=" + iArrP[2]);
        return Integer.valueOf(Color.rgb(iArrP[0], iArrP[1], iArrP[2]));
    }

    private static ArrayList<Integer> h(Integer[][] numArr) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (Integer[] numArr2 : numArr) {
            arrayList.add(g(numArr2));
        }
        return arrayList;
    }

    public static AutoLightBean i(IoTLightStripDevice ioTLightStripDevice) {
        return new AutoLightBean(true, (ioTLightStripDevice == null || ioTLightStripDevice.getAutoMode() == null) ? AutoLightBean.MODE_LIGHT_TRACK : ioTLightStripDevice.getAutoMode());
    }

    public static LocalIoTBaseDevice j(String str) {
        ThingBaseRepository thingBaseRepositoryI = c30.b.i(str);
        if (thingBaseRepositoryI instanceof AbstractThingRepository) {
            return ((AbstractThingRepository) thingBaseRepositoryI).getDeviceInfoLiveData().getValue();
        }
        if (thingBaseRepositoryI instanceof AbstractSubThingRepository) {
            return ((AbstractSubThingRepository) thingBaseRepositoryI).getDeviceInfoLiveData().getValue();
        }
        return null;
    }

    private static Bitmap k(LightState lightState, Context context, boolean z11, boolean z12, int i11) {
        int iB = z12 ? 0 : com.tplink.libwidgetui.bulbwidget.kasaapirepo.a.b(lightState, z11);
        qb0.a.d("bindKasaPresetView", "color=" + iB);
        if (iB == 0) {
            return bd0.a.a((VectorDrawable) context.getResources().getDrawable(c.widgetui_preset_auto_white_img));
        }
        qb0.a.d("bindKasaPresetView", "setColorFilter=" + iB);
        GradientDrawable gradientDrawable = (GradientDrawable) context.getResources().getDrawable(c.widget_preset_item_bgd);
        gradientDrawable.setColor(iB);
        gradientDrawable.setStroke(a30.d.a(1, context), context.getResources().getColor(zc0.b.widget_grey));
        return bd0.a.a(gradientDrawable);
    }

    private static Bitmap l(LightStateBean lightStateBean, Context context, boolean z11, boolean z12) {
        int iD = z12 ? 0 : com.tplink.libbaseui.base.utils.b.d(lightStateBean);
        if (!z11 && !z12) {
            iD = f(Integer.valueOf(lightStateBean.getBrightness()));
        }
        qb0.a.d("bindTapoPresetView", "color=" + iD);
        if (iD == 0) {
            return bd0.a.a((VectorDrawable) context.getResources().getDrawable(c.widgetui_preset_auto_white_img));
        }
        qb0.a.d("bindTapoPresetView", "setColorFilter=" + iD);
        GradientDrawable gradientDrawable = (GradientDrawable) context.getResources().getDrawable(c.widget_preset_item_bgd);
        gradientDrawable.setColor(iD);
        gradientDrawable.setStroke(a30.d.a(1, context), context.getResources().getColor(zc0.b.widget_grey));
        return bd0.a.a(gradientDrawable);
    }

    public static List<SimpleSectionedRecyclerViewAdapter.c> m(List<BaseALIoTDevice> list, Context context) {
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (list.get(i12).isBulb() && !list.get(i12).isDeviceOffLine()) {
                i11++;
                z11 = true;
            }
        }
        if (z11) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(0, context.getString(g.iot_bulbs)));
        }
        boolean z12 = false;
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            if ((((list.get(i14) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i14)).isKasaSwitchDimmer()) || ((list.get(i14) instanceof ALIoTDevice) && ((ALIoTDevice) list.get(i14)).isTapoRemodelKasaDimmer())) && !list.get(i14).isDeviceOffLine()) {
                i13++;
                z12 = true;
            }
        }
        if (z12) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11, context.getString(g.iot_switches)));
        }
        boolean z13 = false;
        int i15 = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            if ((list.get(i16) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i16)).isKasaPlugDimmer() && !list.get(i16).isDeviceOffLine()) {
                i15++;
                z13 = true;
            }
        }
        if (z13) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11 + i13, context.getString(g.iot_plugs)));
        }
        boolean z14 = false;
        for (int i17 = 0; i17 < list.size(); i17++) {
            if ((list.get(i17).isBulb() || ((list.get(i17) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i17)).isKasaDimmer())) && list.get(i17).isDeviceOffLine()) {
                z14 = true;
            }
        }
        if (z14) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11 + i15 + i13, context.getString(g.subg_qs_offline_device)));
        }
        return arrayList;
    }

    private static Drawable n(Context context, String str) {
        return k80.a.f80703l.r(context, str);
    }

    public static boolean o(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        LocalIoTBaseDevice localIoTBaseDeviceJ = j(str);
        if (localIoTBaseDeviceJ != null) {
            qb0.a.b("hasSetLocationInfo: " + localIoTBaseDeviceJ.getNickname() + SSLClient.WHITE_SPACE + localIoTBaseDeviceJ.isHasSetLocationInfo());
        } else {
            qb0.a.b("hasSetLocationInfo: null device false");
        }
        return localIoTBaseDeviceJ != null && localIoTBaseDeviceJ.isHasSetLocationInfo();
    }

    public static int[] p(float f11, float f12, float f13) {
        float f14;
        float f15 = f11 / 60.0f;
        int i11 = (int) (f15 % 6.0f);
        float f16 = f15 - i11;
        float f17 = (1.0f - f12) * f13;
        float f18 = (1.0f - (f16 * f12)) * f13;
        float f19 = (1.0f - ((1.0f - f16) * f12)) * f13;
        if (i11 == 0) {
            f17 = f19;
            f19 = f17;
        } else if (i11 != 1) {
            if (i11 == 2) {
                f14 = f17;
                f17 = f13;
            } else if (i11 == 3) {
                f19 = f13;
                f13 = f17;
                f17 = f18;
            } else if (i11 == 4) {
                f14 = f19;
                f19 = f13;
            } else if (i11 != 5) {
                f13 = 0.0f;
                f19 = 0.0f;
                f17 = 0.0f;
            } else {
                f19 = f18;
            }
            f13 = f14;
        } else {
            f19 = f17;
            f17 = f13;
            f13 = f18;
        }
        return new int[]{(int) (((double) f13) * 255.0d), (int) (((double) f17) * 255.0d), (int) (((double) f19) * 255.0d)};
    }

    public static boolean q(@Nullable ALKasaDevice aLKasaDevice, DeviceContext deviceContext) {
        if (aLKasaDevice == null) {
            return false;
        }
        return e.i(deviceContext);
    }

    public static boolean r(ALIoTDevice aLIoTDevice) {
        if (aLIoTDevice == null || aLIoTDevice.getLocalIoTDevice() == null) {
            return true;
        }
        return aLIoTDevice.getLocalIoTDevice().isSupportComponent(EnumIoTComponent.AUTO_LIGHT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void s(RemoteViews remoteViews, int i11, int i12, LightState lightState, Context context) {
        if (lightState.getLightingEffectState().getType().equals(ExpandLightingEffectRequest.PREDEFINED)) {
            try {
                h<Bitmap> hVarR0 = com.bumptech.glide.c.u(context.getApplicationContext()).f().R0(lightState.getLightingEffectState().getImageUrl());
                int i13 = f.icon_lighting_effect_scene;
                remoteViews.setImageViewBitmap(i12, (Bitmap) hVarR0.n(i13).g0(i13).s0(f343a).E0(a30.d.a(42, context), a30.d.a(28, context)).get());
                remoteViews.setViewVisibility(i11, 8);
                return;
            } catch (InterruptedException | ExecutionException e11) {
                e11.printStackTrace();
                return;
            }
        }
        List<Integer> colorList = lightState.getLightingEffectState().getColorList();
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < colorList.size(); i14++) {
            arrayList.add(1);
        }
        ArrayList arrayList2 = new ArrayList(colorList);
        if (!m.i() || bd0.b.a(lightState)) {
            remoteViews.setImageViewBitmap(i11, d(arrayList, arrayList2, context));
        } else {
            remoteViews.setImageViewBitmap(i11, e(arrayList, arrayList2, context, false));
        }
        remoteViews.setViewVisibility(i12, 8);
    }

    public static List<BaseALIoTDevice> t(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).isBulb() && !list.get(i11).isDeviceOffLine()) {
                arrayList2.add(list.get(i11));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        for (int i12 = 0; i12 < list.size(); i12++) {
            if ((((list.get(i12) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i12)).isKasaSwitchDimmer()) || ((list.get(i12) instanceof ALIoTDevice) && ((ALIoTDevice) list.get(i12)).isTapoRemodelKasaDimmer())) && !list.get(i12).isDeviceOffLine()) {
                arrayList2.add(list.get(i12));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        for (int i13 = 0; i13 < list.size(); i13++) {
            if ((list.get(i13) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i13)).isKasaPlugDimmer() && !list.get(i13).isDeviceOffLine()) {
                arrayList2.add(list.get(i13));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        for (int i14 = 0; i14 < list.size(); i14++) {
            if ((list.get(i14).isBulb() || (((list.get(i14) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i14)).isKasaDimmer()) || ((list.get(i14) instanceof ALIoTDevice) && ((ALIoTDevice) list.get(i14)).isTapoRemodelKasaDimmer()))) && list.get(i14).isDeviceOffLine()) {
                arrayList2.add(list.get(i14));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        return arrayList;
    }
}
