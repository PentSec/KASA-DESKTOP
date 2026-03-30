package com.tplink.iot.kasame.geofencing.dialog;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.kasa_android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u00012\u00020\u0002:\u0001\u0006B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\"\u0010\r\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingService;", "Landroid/app/Service;", "Lcom/google/android/gms/location/LocationListener;", "", "startId", "Lpf0/j;", "a", "Landroid/content/Intent;", "intent", "b", "c", "onCreate", "flags", "onStartCommand", "Landroid/os/IBinder;", "onBind", "onDestroy", "Landroid/location/Location;", FirebaseAnalytics.Param.LOCATION, "onLocationChanged", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationProviderClient", "", "Z", "isLocationUpdateRunning", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingService extends Service implements LocationListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f46078d = com.tplink.hellotp.service.b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FusedLocationProviderClient fusedLocationProviderClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isLocationUpdateRunning;

    private final void a(int i11) {
        NotificationCompat.Builder onlyAlertOnce = new NotificationCompat.Builder(this, "VERIFICATION_CHANNEL_ID").setContentTitle(getString(R.string.geofencing_enhanced_location)).setStyle(new NotificationCompat.BigTextStyle().bigText(getString(R.string.enhanced_location_notification_message))).setSmallIcon(R.drawable.ic_tapo_msg).setColor(getResources().getColor(R.color.notification_action_button)).setPriority(1).setOnlyAlertOnce(true);
        kotlin.jvm.internal.j.g(onlyAlertOnce, "Builder(this, MFAConstan…  .setOnlyAlertOnce(true)");
        onlyAlertOnce.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) EnhancedLocationActivity.class), z70.b.d() ? 167772160 : 134217728));
        startForeground(100, onlyAlertOnce.build());
    }

    private final void b(Intent intent) {
        c();
        if (!this.isLocationUpdateRunning && ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            this.isLocationUpdateRunning = true;
            int intExtra = intent != null ? intent.getIntExtra("LOCATION_REQUEST_PRIORITY", 100) : 100;
            int intExtra2 = intent != null ? intent.getIntExtra("LOCATION_REQUEST_FREQUENCY", 60) : 60;
            FusedLocationProviderClient fusedLocationProviderClient = this.fusedLocationProviderClient;
            if (fusedLocationProviderClient != null) {
                fusedLocationProviderClient.requestLocationUpdates(new LocationRequest.Builder(intExtra, ((long) intExtra2) * 1000).build(), this, (Looper) null);
            }
        }
    }

    private final void c() {
        this.isLocationUpdateRunning = false;
        FusedLocationProviderClient fusedLocationProviderClient = this.fusedLocationProviderClient;
        if (fusedLocationProviderClient != null) {
            fusedLocationProviderClient.removeLocationUpdates(this);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        c();
        super.onDestroy();
    }

    @Override // com.google.android.gms.location.LocationListener
    public void onLocationChanged(Location location) {
        kotlin.jvm.internal.j.h(location, "location");
        qb0.a.d("GeofencingService", "location updated");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (kotlin.jvm.internal.j.c(intent != null ? intent.getAction() : null, "START_FOREGROUND_ACTION")) {
            a(startId);
            b(intent);
            return 1;
        }
        if (kotlin.jvm.internal.j.c(intent != null ? intent.getAction() : null, "UPDATE_LOCATION_REQUEST")) {
            b(intent);
            return 1;
        }
        if (!kotlin.jvm.internal.j.c(intent != null ? intent.getAction() : null, "STOP_FOREGROUND_ACTION")) {
            return 1;
        }
        stopSelfResult(startId);
        c();
        return 1;
    }
}
