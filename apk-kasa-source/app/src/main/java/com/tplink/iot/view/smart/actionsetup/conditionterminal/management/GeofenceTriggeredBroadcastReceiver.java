package com.tplink.iot.view.smart.actionsetup.conditionterminal.management;

import android.app.Notification;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.IoTNetwork.repository.GeofencingRepository;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GeofenceTriggeredBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/management/GeofenceTriggeredBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/location/GeofencingEvent;", "geofencingEvent", "Lpf0/j;", "b", "a", "Landroid/content/Intent;", "intent", "onReceive", "", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofenceTriggeredBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String TAG = "GeofenceTriggeredBroadcastReceiver";

    private final void a(GeofencingEvent geofencingEvent) {
        GeofencingRepository geofencingRepository = (GeofencingRepository) s7.b.a(u10.a.g(), GeofencingRepository.class);
        List<Geofence> triggeringGeofences = geofencingEvent.getTriggeringGeofences();
        if (triggeringGeofences != null) {
            for (Geofence geofence : triggeringGeofences) {
                int geofenceTransition = geofencingEvent.getGeofenceTransition();
                if (geofenceTransition == 1) {
                    geofencingRepository.d0(com.tplink.libbaseui.base.core.h.f64140b, geofence.getRequestId(), "ENTER");
                } else if (geofenceTransition == 2) {
                    geofencingRepository.d0(com.tplink.libbaseui.base.core.h.f64140b, geofence.getRequestId(), "EXIT");
                }
            }
        }
    }

    private final void b(Context context, GeofencingEvent geofencingEvent) {
        String string;
        Geofence geofence;
        Geofence geofence2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
        Calendar calendar = Calendar.getInstance();
        int geofenceTransition = geofencingEvent.getGeofenceTransition();
        String requestId = null;
        if (geofenceTransition == 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Enter: ");
            List<Geofence> triggeringGeofences = geofencingEvent.getTriggeringGeofences();
            if (triggeringGeofences != null && (geofence = triggeringGeofences.get(0)) != null) {
                requestId = geofence.getRequestId();
            }
            sb2.append(requestId);
            sb2.append(" at ");
            sb2.append(simpleDateFormat.format(calendar.getTime()));
            string = sb2.toString();
        } else if (geofenceTransition != 2) {
            string = "Geo-Fence Event Triggered!!";
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Exit: ");
            List<Geofence> triggeringGeofences2 = geofencingEvent.getTriggeringGeofences();
            if (triggeringGeofences2 != null && (geofence2 = triggeringGeofences2.get(0)) != null) {
                requestId = geofence2.getRequestId();
            }
            sb3.append(requestId);
            sb3.append(" at ");
            sb3.append(simpleDateFormat.format(calendar.getTime()));
            string = sb3.toString();
        }
        qb0.a.d(this.TAG, string);
        if (m.j()) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
        j.g(notificationManagerCompatFrom, "from(context)");
        Notification notificationBuild = new NotificationCompat.Builder(context, "VERIFICATION_CHANNEL_ID").setContentTitle("Geo-Fence Event").setStyle(new NotificationCompat.BigTextStyle().bigText(string)).setSmallIcon(R.drawable.ic_tapo_msg).setColor(context.getResources().getColor(R.color.notification_action_button)).build();
        j.g(notificationBuild, "Builder(context, MFACons…\n                .build()");
        notificationManagerCompatFrom.notify((int) (System.currentTimeMillis() % ((long) 10000)), notificationBuild);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        GeofencingEvent geofencingEventFromIntent;
        if (context == null || intent == null || (geofencingEventFromIntent = GeofencingEvent.fromIntent(intent)) == null) {
            return;
        }
        if (geofencingEventFromIntent.hasError()) {
            qb0.a.f(this.TAG, a.f57349a.a(context, geofencingEventFromIntent.getErrorCode()));
        } else {
            b(context, geofencingEventFromIntent);
            a(geofencingEventFromIntent);
        }
    }
}
