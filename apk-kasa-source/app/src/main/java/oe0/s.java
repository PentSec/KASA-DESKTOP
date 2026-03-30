package oe0;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BLEScanClient.java */
/* JADX INFO: loaded from: classes4.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BluetoothAdapter f84143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f84144b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.subjects.c<List<k>> f84147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f84148f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f84145c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<k> f84146d = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BluetoothAdapter.LeScanCallback f84149g = new a();

    /* JADX INFO: compiled from: BLEScanClient.java */
    class a implements BluetoothAdapter.LeScanCallback {
        a() {
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i11, byte[] bArr) {
            if (bluetoothDevice == null || bluetoothDevice.getAddress() == null || s.this.f84145c.contains(bluetoothDevice.getAddress())) {
                return;
            }
            s.this.f84145c.add(bluetoothDevice.getAddress());
            s.this.f84146d.add(new k(i11, bluetoothDevice));
        }
    }

    s(Application application, t tVar) {
        BluetoothManager bluetoothManager = (BluetoothManager) application.getSystemService("bluetooth");
        if (bluetoothManager != null) {
            this.f84143a = bluetoothManager.getAdapter();
        }
        this.f84144b = tVar;
        this.f84147e = PublishSubject.x1();
        this.f84148f = new io.reactivex.disposables.a();
    }

    private List<k> j() {
        if (!this.f84146d.isEmpty()) {
            Collections.sort(this.f84146d, new Comparator() { // from class: oe0.r
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return s.m((k) obj, (k) obj2);
                }
            });
        }
        return this.f84146d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (!this.f84147e.t1() && !this.f84147e.u1()) {
            this.f84147e.onComplete();
        }
        io.reactivex.disposables.a aVar = this.f84148f;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Throwable th2) {
        if (!this.f84147e.t1() && !this.f84147e.u1()) {
            this.f84147e.onError(th2);
        }
        io.reactivex.disposables.a aVar = this.f84148f;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int m(k kVar, k kVar2) {
        return kVar2.b() - kVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(io.reactivex.disposables.b bVar) throws Exception {
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(Long l11) throws Exception {
        List<k> listJ = j();
        if (!listJ.isEmpty()) {
            this.f84147e.onNext(listJ);
            k();
        } else if (l11.longValue() == 1) {
            this.f84147e.onNext(listJ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t p(Boolean bool) throws Exception {
        s();
        return this.f84147e.v1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() throws Exception {
        k();
        u();
    }

    private void r() {
        UUID[] uuidArr = {UUID.fromString(this.f84144b.a())};
        BluetoothAdapter bluetoothAdapter = this.f84143a;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.startLeScan(uuidArr, this.f84149g);
        }
    }

    private void s() {
        this.f84148f.c(ze0.q.e0(5000L, TimeUnit.MILLISECONDS).W0(2L).H(new df0.g() { // from class: oe0.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f84139a.n((io.reactivex.disposables.b) obj);
            }
        }).O0(new df0.g() { // from class: oe0.o
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f84140a.o((Long) obj);
            }
        }, new df0.g() { // from class: oe0.p
            @Override // df0.g
            public final void accept(Object obj) {
                this.f84141a.l((Throwable) obj);
            }
        }, new df0.a() { // from class: oe0.q
            @Override // df0.a
            public final void run() {
                this.f84142a.k();
            }
        }));
    }

    ze0.q<List<k>> t() {
        return ze0.q.h0(Boolean.TRUE).P(new df0.l() { // from class: oe0.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f84137a.p((Boolean) obj);
            }
        }).t0(new ArrayList()).A(new df0.a() { // from class: oe0.m
            @Override // df0.a
            public final void run() throws Exception {
                this.f84138a.q();
            }
        });
    }

    void u() {
        BluetoothAdapter bluetoothAdapter = this.f84143a;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.stopLeScan(this.f84149g);
        }
    }
}
