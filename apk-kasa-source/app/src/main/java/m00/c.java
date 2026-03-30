package m00;

import android.app.Application;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import df0.l;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TPLocationManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c f82214e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f82215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocationManager f82216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m00.b f82217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.subjects.c<DeviceLocationInfo> f82218d = PublishSubject.x1();

    /* JADX INFO: compiled from: TPLocationManager.java */
    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            c.this.o();
        }
    }

    /* JADX INFO: compiled from: TPLocationManager.java */
    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            c.this.o();
        }
    }

    /* JADX INFO: renamed from: m00.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPLocationManager.java */
    class C0603c implements l<Boolean, t<DeviceLocationInfo>> {
        C0603c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<DeviceLocationInfo> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? c.this.m() : q.h0(new DeviceLocationInfo());
        }
    }

    private String e() {
        String bestProvider;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        try {
            bestProvider = this.f82216b.getBestProvider(criteria, true);
        } catch (Exception unused) {
            bestProvider = null;
        }
        return TextUtils.isEmpty(bestProvider) ? "gps" : bestProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DeviceLocationInfo f(Location location) {
        if (location != null) {
            int longitude = (int) (location.getLongitude() * 10000.0d);
            int latitude = (int) (location.getLatitude() * 10000.0d);
            if (l(longitude, latitude)) {
                return new DeviceLocationInfo(Integer.valueOf(longitude), Integer.valueOf(latitude));
            }
        }
        return new DeviceLocationInfo();
    }

    public static c h() {
        if (f82214e == null) {
            synchronized (c.class) {
                if (f82214e == null) {
                    f82214e = new c();
                }
            }
        }
        return f82214e;
    }

    private Location j(Context context) {
        List<String> providers;
        Location lastKnownLocation;
        if (this.f82216b == null) {
            return null;
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return null;
        }
        try {
            providers = this.f82216b.getProviders(true);
        } catch (Exception unused) {
            providers = null;
        }
        if (providers == null || providers.isEmpty()) {
            return null;
        }
        Iterator<String> it = providers.iterator();
        Location location = null;
        while (it.hasNext()) {
            try {
                lastKnownLocation = this.f82216b.getLastKnownLocation(it.next());
            } catch (SecurityException unused2) {
                lastKnownLocation = null;
            }
            if (lastKnownLocation != null && (location == null || lastKnownLocation.getAccuracy() < location.getAccuracy())) {
                location = lastKnownLocation;
            }
        }
        return location;
    }

    private boolean l(int i11, int i12) {
        return (-1800000 <= i11 && i11 <= 1800000 && -900000 <= i12 && i12 <= 900000) && (i12 != 0 || i11 != 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t<DeviceLocationInfo> m() {
        Location locationJ = j(this.f82215a);
        if (locationJ == null) {
            locationJ = p();
        }
        return locationJ != null ? q.h0(f(locationJ)) : n();
    }

    private t<DeviceLocationInfo> n() {
        if (this.f82216b == null) {
            return q.h0(new DeviceLocationInfo());
        }
        String strE = e();
        m00.b bVar = new m00.b(new d(), this.f82216b);
        this.f82217c = bVar;
        try {
            this.f82216b.requestLocationUpdates(strE, 60000L, 1000.0f, bVar);
            return this.f82218d;
        } catch (SecurityException unused) {
            return q.h0(new DeviceLocationInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        m00.b bVar;
        LocationManager locationManager = this.f82216b;
        if (locationManager == null || (bVar = this.f82217c) == null) {
            return;
        }
        try {
            locationManager.removeUpdates(bVar);
        } catch (Exception unused) {
        }
    }

    private Location p() {
        if (this.f82216b == null) {
            return null;
        }
        try {
            return this.f82216b.getLastKnownLocation(e());
        } catch (SecurityException unused) {
            return null;
        }
    }

    public q<DeviceLocationInfo> g(long j11) {
        return q.h0(Boolean.valueOf(m00.a.a(this.f82215a))).P(new C0603c()).c1(j11, TimeUnit.MILLISECONDS).t0(new DeviceLocationInfo()).C(new b()).A(new a());
    }

    @Nullable
    public DeviceLocationInfo i() {
        Location locationJ = j(this.f82215a);
        if (locationJ == null) {
            locationJ = p();
        }
        if (locationJ != null) {
            return f(locationJ);
        }
        return null;
    }

    public void k(Application application) {
        this.f82215a = application;
        this.f82216b = (LocationManager) application.getSystemService(FirebaseAnalytics.Param.LOCATION);
    }

    /* JADX INFO: compiled from: TPLocationManager.java */
    class d implements LocationListener {
        d() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            c.this.f82218d.onNext(c.this.f(location));
            if (c.this.f82218d.t1() || c.this.f82218d.u1()) {
                return;
            }
            c.this.f82218d.onComplete();
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i11, Bundle bundle) {
        }
    }
}
