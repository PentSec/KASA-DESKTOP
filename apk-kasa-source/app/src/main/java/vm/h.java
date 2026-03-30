package vm;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.work.WorkRequest;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import u7.p;

/* JADX INFO: compiled from: LocationServicesProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f91672f = "h";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeZoneInfo f91673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final an.i f91674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LocationManager f91675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private vm.f f91676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f91677e;

    /* JADX INFO: compiled from: LocationServicesProvider.java */
    class a extends vm.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vm.e f91678b;

        a(vm.e eVar) {
            this.f91678b = eVar;
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(Location location) {
            h.this.m(location);
            vm.e eVar = this.f91678b;
            if (eVar != null) {
                eVar.onLocationChanged(location);
            }
        }

        @Override // vm.e, android.location.LocationListener
        public void onProviderDisabled(String str) {
            vm.e eVar = this.f91678b;
            if (eVar != null) {
                eVar.onProviderDisabled(str);
            }
        }

        @Override // vm.e, android.location.LocationListener
        public void onProviderEnabled(String str) {
            vm.e eVar = this.f91678b;
            if (eVar != null) {
                eVar.onProviderEnabled(str);
            }
        }

        @Override // vm.e, android.location.LocationListener
        public void onStatusChanged(String str, int i11, Bundle bundle) {
            vm.e eVar = this.f91678b;
            if (eVar != null) {
                eVar.onStatusChanged(str, i11, bundle);
            }
        }
    }

    /* JADX INFO: compiled from: LocationServicesProvider.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(h.f91672f, "onComplete update location");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(h.f91672f, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(h.f91672f, "onFailed create or update location lat long");
        }
    }

    /* JADX INFO: compiled from: LocationServicesProvider.java */
    class c implements OnSuccessListener<LocationSettingsResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ vm.g f91681a;

        c(vm.g gVar) {
            this.f91681a = gVar;
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(LocationSettingsResponse locationSettingsResponse) {
            r.a(h.f91672f, "Location Settings satisfied");
            this.f91681a.Z5();
        }
    }

    /* JADX INFO: compiled from: LocationServicesProvider.java */
    class d implements OnFailureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f91683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f91684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ vm.g f91685c;

        d(Activity activity, int i11, vm.g gVar) {
            this.f91683a = activity;
            this.f91684b = i11;
            this.f91685c = gVar;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(@NonNull Exception exc) {
            r.a(h.f91672f, "Location Setting not satisfied. Ask user to turn on Location Services");
            String str = h.f91672f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("LocationSettingResponse error code = ");
            ApiException apiException = (ApiException) exc;
            sb2.append(apiException.getStatusCode());
            r.b(str, sb2.toString());
            if (apiException.getStatusCode() == 8502) {
                r.a(h.f91672f, "Location Setting not available on the device");
            }
            if (exc instanceof ResolvableApiException) {
                try {
                    ((ResolvableApiException) exc).startResolutionForResult(this.f91683a, this.f91684b);
                    this.f91685c.Pc();
                } catch (IntentSender.SendIntentException e11) {
                    r.c(h.f91672f, "Exception:", e11);
                } catch (ClassCastException e12) {
                    r.c(h.f91672f, "Exception:", e12);
                }
            }
        }
    }

    /* JADX INFO: compiled from: LocationServicesProvider.java */
    class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: LocationServicesProvider.java */
    class f implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f91688a;

        f(Activity activity) {
            this.f91688a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            h.this.i(this.f91688a);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: LocationServicesProvider.java */
    private static class g implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private vm.e f91690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LocationManager f91691b;

        public g(vm.e eVar, LocationManager locationManager) {
            this.f91690a = eVar;
            this.f91691b = locationManager;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            LocationManager locationManager = this.f91691b;
            if (locationManager != null) {
                try {
                    locationManager.removeUpdates(this);
                } catch (SecurityException e11) {
                    r.b(h.f91672f, Log.getStackTraceString(e11));
                }
            }
            vm.e eVar = this.f91690a;
            if (eVar != null) {
                eVar.onLocationChanged(location);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            vm.e eVar = this.f91690a;
            if (eVar != null) {
                eVar.onProviderDisabled(str);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            vm.e eVar = this.f91690a;
            if (eVar != null) {
                eVar.onProviderEnabled(str);
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i11, Bundle bundle) {
            vm.e eVar = this.f91690a;
            if (eVar != null) {
                eVar.onStatusChanged(str, i11, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: vm.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationServicesProvider.java */
    public static class C0773h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f91692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f91693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private vm.e f91694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h f91695d;

        /* synthetic */ C0773h(h hVar, a aVar) {
            this(hVar);
        }

        public C0773h a(vm.e eVar) {
            this.f91694c = eVar;
            return this;
        }

        public void b() {
            if (this.f91693b) {
                this.f91695d.p(this.f91694c);
            } else if (this.f91692a) {
                this.f91695d.o(this.f91694c);
            } else {
                this.f91695d.t(this.f91694c);
            }
        }

        public C0773h c() {
            this.f91692a = true;
            return this;
        }

        public C0773h d() {
            this.f91693b = true;
            return this;
        }

        private C0773h(h hVar) {
            this.f91692a = false;
            this.f91693b = false;
            this.f91695d = hVar;
        }
    }

    public h(Context context, vm.f fVar, TimeZoneInfo timeZoneInfo, an.i iVar) {
        this.f91677e = context.getApplicationContext();
        this.f91675c = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.f91673a = timeZoneInfo;
        this.f91676d = fVar;
        this.f91674b = iVar;
    }

    private void a(vm.e eVar) {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        String bestProvider = this.f91675c.getBestProvider(criteria, true);
        if (TextUtils.isEmpty(bestProvider)) {
            bestProvider = "gps";
        }
        String str = bestProvider;
        LocationManager locationManager = this.f91675c;
        if (locationManager != null) {
            try {
                locationManager.requestLocationUpdates(str, 60000L, 1000.0f, new g(eVar, locationManager));
            } catch (SecurityException e11) {
                r.b(f91672f, Log.getStackTraceString(e11));
            }
        }
    }

    private LocationRequest h() {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.setInterval(WorkRequest.MIN_BACKOFF_MILLIS);
        locationRequest.setFastestInterval(WorkRequest.MIN_BACKOFF_MILLIS);
        locationRequest.setPriority(100);
        return locationRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Location location) {
        com.tplinkra.iot.authentication.model.Location location2 = new com.tplinkra.iot.authentication.model.Location();
        location2.setLatitude(Double.valueOf(location.getLatitude()));
        location2.setLongitude(Double.valueOf(location.getLongitude()));
        this.f91676d.e(location2, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(vm.e eVar) {
        Location locationR = r();
        if (!v(locationR)) {
            a(new a(eVar));
            return;
        }
        m(locationR);
        if (eVar != null) {
            eVar.onLocationChanged(locationR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(vm.e eVar) {
        if (i.c(this.f91676d.g())) {
            return;
        }
        o(eVar);
    }

    @Nullable
    private Location r() {
        if (this.f91675c == null) {
            return null;
        }
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        String bestProvider = this.f91675c.getBestProvider(criteria, true);
        if (TextUtils.isEmpty(bestProvider)) {
            bestProvider = "gps";
        }
        try {
            return this.f91675c.getLastKnownLocation(bestProvider);
        } catch (SecurityException e11) {
            r.b(f91672f, Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(vm.e eVar) {
        Location locationR = r();
        if (!v(locationR)) {
            a(eVar);
        } else if (eVar != null) {
            eVar.onLocationChanged(locationR);
        }
    }

    private boolean v(Location location) {
        if (location == null) {
            return false;
        }
        double longitude = location.getLongitude();
        double latitude = location.getLatitude();
        com.tplinkra.iot.authentication.model.Location location2 = new com.tplinkra.iot.authentication.model.Location();
        location2.setLongitude(Double.valueOf(longitude));
        location2.setLatitude(Double.valueOf(latitude));
        return i.c(location2) || !l();
    }

    public boolean g() {
        return Settings.Secure.getInt(this.f91677e.getContentResolver(), "location_mode", 0) != 0;
    }

    public void i(Activity activity) {
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        intent.setFlags(268435456);
        activity.startActivity(intent);
    }

    public AlertStyleDialogFragment j(Activity activity, int i11) {
        String string = activity.getString(p.wifi_setup_enable_location_setting_alert_text);
        AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(activity, i11);
        builderPc.setNegativeButton(p.button_cancel_uppercase, new e());
        builderPc.setPositiveButton(p.button_open_settings_uppercase, new f(activity));
        return AlertStyleDialogFragment.gd(null, string, builderPc);
    }

    public boolean k() {
        return an.i.h(this.f91677e, "android.permission.ACCESS_FINE_LOCATION");
    }

    public boolean l() {
        LocationManager locationManager = this.f91675c;
        if (locationManager != null) {
            return locationManager.isProviderEnabled("gps");
        }
        return false;
    }

    public void n(Activity activity, @NonNull vm.g gVar, int i11) {
        Task<LocationSettingsResponse> taskCheckLocationSettings = LocationServices.getSettingsClient(activity).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(h()).build());
        taskCheckLocationSettings.addOnSuccessListener(activity, new c(gVar));
        taskCheckLocationSettings.addOnFailureListener(activity, new d(activity, i11, gVar));
    }

    public void q() {
        com.tplinkra.iot.authentication.model.Location locationG = this.f91676d.g();
        if (i.d(locationG)) {
            return;
        }
        if (locationG == null) {
            locationG = new com.tplinkra.iot.authentication.model.Location();
        }
        locationG.setTimezoneId(this.f91673a.getTimezoneId());
        this.f91676d.d(locationG);
    }

    public C0773h s() {
        r.a(f91672f, "retrieveLocation()");
        return new C0773h(this, null);
    }

    @Nullable
    public Location u() {
        LocationManager locationManager = this.f91675c;
        if (locationManager == null) {
            return null;
        }
        try {
            return locationManager.getLastKnownLocation("passive");
        } catch (SecurityException e11) {
            r.b(f91672f, Log.getStackTraceString(e11));
            return null;
        }
    }
}
