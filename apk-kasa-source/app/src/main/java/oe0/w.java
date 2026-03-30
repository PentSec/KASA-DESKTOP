package oe0;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import java.util.List;

/* JADX INFO: compiled from: BLEScanService.java */
/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f84153a;

    /* JADX INFO: compiled from: BLEScanService.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final w f84154a = new w();
    }

    public static w c() {
        return a.f84154a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String d(List list) throws Exception {
        BluetoothDevice bluetoothDeviceA;
        return (list.isEmpty() || (bluetoothDeviceA = ((k) list.get(0)).a()) == null || bluetoothDeviceA.getAddress() == null) ? "" : bluetoothDeviceA.getAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() throws Exception {
        this.f84153a = null;
    }

    public ze0.q<String> f(Application application, t tVar) {
        return g(application, tVar).i0(new df0.l() { // from class: oe0.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return w.d((List) obj);
            }
        });
    }

    public ze0.q<List<k>> g(Application application, t tVar) {
        h();
        s sVar = new s(application, tVar);
        this.f84153a = sVar;
        return sVar.t().A(new df0.a() { // from class: oe0.v
            @Override // df0.a
            public final void run() throws Exception {
                this.f84152a.e();
            }
        });
    }

    public void h() {
        s sVar = this.f84153a;
        if (sVar != null) {
            sVar.u();
            this.f84153a = null;
        }
    }
}
