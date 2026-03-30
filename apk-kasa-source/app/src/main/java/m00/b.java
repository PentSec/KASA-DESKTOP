package m00;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: TPLocationListener.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f82211a = b.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocationListener f82212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LocationManager f82213c;

    public b(LocationListener locationListener, LocationManager locationManager) {
        this.f82212b = locationListener;
        this.f82213c = locationManager;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        LocationManager locationManager = this.f82213c;
        if (locationManager != null) {
            try {
                locationManager.removeUpdates(this);
            } catch (SecurityException e11) {
                qb0.a.d(this.f82211a, Log.getStackTraceString(e11));
            }
        }
        LocationListener locationListener = this.f82212b;
        if (locationListener != null) {
            locationListener.onLocationChanged(location);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        LocationListener locationListener = this.f82212b;
        if (locationListener != null) {
            locationListener.onProviderDisabled(str);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        LocationListener locationListener = this.f82212b;
        if (locationListener != null) {
            locationListener.onProviderEnabled(str);
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i11, Bundle bundle) {
        LocationListener locationListener = this.f82212b;
        if (locationListener != null) {
            locationListener.onStatusChanged(str, i11, bundle);
        }
    }
}
