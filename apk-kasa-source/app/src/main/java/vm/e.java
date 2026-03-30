package vm;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.tplink.hellotp.util.r;

/* JADX INFO: compiled from: LocationListenerAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f91663a = "e";

    @Override // android.location.LocationListener
    public abstract void onLocationChanged(Location location);

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        r.a(f91663a, "onProviderDisabled - provider = " + str);
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        r.a(f91663a, "onProviderEnabled - provider = " + str);
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i11, Bundle bundle) {
        r.a(f91663a, "onStatusChanged - provider = " + str + " status = " + i11);
    }
}
