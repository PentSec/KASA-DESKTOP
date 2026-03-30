package com.tplink.iot.view.smart.actionsetup.conditionterminal.management;

import android.content.Context;
import com.google.android.gms.common.api.ApiException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GeofenceErrorMessages.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005J\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/management/a;", "", "Landroid/content/Context;", "context", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "b", "", "errorCode", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f57349a = new a();

    private a() {
    }

    public final String a(Context context, int errorCode) {
        j.h(context, "context");
        context.getResources();
        switch (errorCode) {
            case 1000:
                return "Geofence service is not available now.";
            case 1001:
                return "Your app has registered too many geofences.";
            case 1002:
                return "You have provided too many PendingIntents to the addGeofences() call.";
            default:
                return "Unknown error: the Geofence service is not available now.";
        }
    }

    public final String b(Context context, Exception e11) {
        j.h(context, "context");
        j.h(e11, "e");
        return e11 instanceof ApiException ? a(context, ((ApiException) e11).getStatusCode()) : "Unknown error: the Geofence service is not available now.";
    }
}
