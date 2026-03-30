package com.tplink.iot.view.smart.actionsetup.conditionterminal;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import com.google.android.gms.common.GoogleApiAvailability;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.PlaceInfo;
import com.tplink.iot.kasame.geofencing.dialog.GeofencingService;
import com.tplink.kasa_android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0012\u001a\u00020\u0004H\u0007J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0016\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/f;", "", "Landroid/content/Context;", "context", "", "e", "f", "b", "g", "h", "j", "Lcom/tplink/iot/cloud/bean/smart/common/PlaceInfo;", "placeInfo", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "place", "Lpf0/j;", "c", "k", "i", "n", "m", "", "radius", "", "maxRadiusInPixel", "", "d", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f57333a = new f();

    private f() {
    }

    public static final boolean b(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        return e(context) && z70.t.e(context) && j(context);
    }

    public static final void c(PlaceInfo placeInfo, Place place) {
        kotlin.jvm.internal.j.h(place, "place");
        if (placeInfo == null) {
            return;
        }
        place.setLatitude(placeInfo.getLatitude());
        place.setLongitude(placeInfo.getLongitude());
        place.setRadix(placeInfo.getRadix());
        place.setName(placeInfo.getName());
        place.setVersion(placeInfo.getVersion());
    }

    public static final boolean e(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        return Build.VERSION.SDK_INT >= 29 ? an.i.h(context, "android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION") : an.i.h(context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static final boolean f(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        return Build.VERSION.SDK_INT >= 29 ? an.i.h(context, "android.permission.ACCESS_BACKGROUND_LOCATION") : an.i.h(context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static final boolean g(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        return an.i.h(context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static final boolean h(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        return z70.t.e(context);
    }

    public static final boolean i() {
        return w10.c.e0();
    }

    public static final boolean j(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0;
    }

    public static final void k(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(context);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.setMessage(R.string.geofencing_gms_not_supported).l(R.string.button_got_it, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.e
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                f.l(tPLongMaterialDialogV2Create, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(TPLongMaterialDialogV2 mUnavailableDialog, View view) {
        kotlin.jvm.internal.j.h(mUnavailableDialog, "$mUnavailableDialog");
        mUnavailableDialog.dismiss();
    }

    public static final void m(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        if (w10.c.r().booleanValue() && b(context)) {
            Intent intent = new Intent(context, (Class<?>) GeofencingService.class);
            intent.setAction("START_FOREGROUND_ACTION");
            int iQ = w10.c.q();
            if (iQ == 0) {
                iQ = 100;
            }
            int iP = w10.c.p();
            if (iP == 0) {
                iP = 60;
            }
            intent.putExtra("LOCATION_REQUEST_PRIORITY", iQ);
            intent.putExtra("LOCATION_REQUEST_FREQUENCY", iP);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        }
    }

    public static final void n(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        Intent intent = new Intent(context, (Class<?>) GeofencingService.class);
        intent.setAction("STOP_FOREGROUND_ACTION");
        context.startService(intent);
    }

    public final float d(double radius, int maxRadiusInPixel) {
        return ((int) (((double) 16) - (Math.log(radius / ((double) maxRadiusInPixel)) / Math.log(2.0d)))) - 0.5f;
    }
}
