package uk;

import android.net.NetworkInfo;
import x7.f;
import x7.l;

/* JADX INFO: compiled from: ManualJoinWifiStatusChangeListenerAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f90925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f90926b;

    /* JADX INFO: compiled from: ManualJoinWifiStatusChangeListenerAdapter.java */
    public interface a {
        void A5();
    }

    public b(l lVar, a aVar) {
        this.f90925a = lVar;
        this.f90926b = aVar;
    }

    @Override // x7.f
    public void y3(String str) {
        if (this.f90925a.n(NetworkInfo.DetailedState.OBTAINING_IPADDR).equalsIgnoreCase(str)) {
            this.f90926b.A5();
        }
    }

    @Override // x7.f
    public void Rf(String str) {
    }
}
