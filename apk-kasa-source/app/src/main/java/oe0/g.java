package oe0;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.os.Handler;
import android.os.Looper;
import com.tplink.tpble.EnumBLEStatus;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BLEGatt.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f84105q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f84106r = 18;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final List<byte[]> f84107s = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f84108t = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f84109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothAdapter f84110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BluetoothGatt f84111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BluetoothGattCharacteristic f84112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BluetoothGattCharacteristic f84113e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private j f84120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f84121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f84122n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f84114f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f84115g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f84116h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f84117i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f84118j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f84119k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.subjects.c<h> f84123o = PublishSubject.x1();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final BluetoothGattCallback f84124p = new a();

    /* JADX INFO: compiled from: BLEGatt.java */
    class a extends BluetoothGattCallback {
        a() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            g.this.I(bluetoothGattCharacteristic);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i11) {
            int length;
            if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(g.this.f84120l.c())) {
                g.this.f84116h = false;
                if (i11 == 0) {
                    if (bluetoothGattCharacteristic.getValue() != null && (length = bluetoothGattCharacteristic.getValue().length) > 20 && length > g.f84106r) {
                        int unused = g.f84106r = length;
                        if (g.f84106r >= g.this.f84120l.b()) {
                            int unused2 = g.f84106r = g.this.f84120l.b() - 5;
                        }
                    }
                    g.this.I(bluetoothGattCharacteristic);
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i11) {
            if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(g.this.f84120l.e())) {
                if (g.f84107s != null && g.f84107s.size() > 0) {
                    g.f84107s.remove(0);
                }
                g.this.f84116h = false;
                if (g.f84107s == null || g.f84107s.size() <= 0) {
                    g.this.f84117i = false;
                    boolean unused = g.f84108t = false;
                } else {
                    g.this.f84117i = true;
                    g.this.L();
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i11, int i12) {
            if (i11 == 0) {
                if (i12 != 2) {
                    if (i12 == 0) {
                        g.this.D(new h(12, "bluetooth state disconnected"));
                        return;
                    } else {
                        g.this.D(new h(13, "bluetooth state unknown"));
                        return;
                    }
                }
                g.this.f84119k = 0;
                g.this.f84121m = true;
                if (x.a().b("request_mtu_fail", 0) >= 2) {
                    g.this.f84111c.discoverServices();
                    return;
                } else {
                    g.this.f84111c.requestMtu(g.this.f84120l.b());
                    return;
                }
            }
            if (!g.this.f84121m && g.this.f84119k < 5) {
                g.o(g.this);
                g.this.x();
                g.this.y();
            } else {
                if (!g.this.f84121m || g.this.f84111c == null) {
                    g.this.D(new h(9, "bluetooth state fail and bluetooth is not connected"));
                    return;
                }
                g.this.F();
                g.this.f84111c.disconnect();
                g.this.f84111c = null;
                g.this.H(new h(10, "bluetooth state fail and bluetooth is connected"));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i11, int i12) {
            if (i12 == 0) {
                x.a().d("request_mtu_fail", 0);
                g.this.f84111c.discoverServices();
            } else {
                int iB = x.a().b("request_mtu_fail", 0);
                if (iB < 2) {
                    x.a().d("request_mtu_fail", iB + 1);
                }
                g.this.D(new h(11, "bluetooth mtu changed fail"));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i11) {
            if (i11 == 0) {
                g.this.A(bluetoothGatt.getServices());
            } else {
                g.this.D(new h(8, "bluetooth services discover failed"));
            }
        }
    }

    g(j jVar, b bVar) {
        this.f84120l = jVar;
        this.f84122n = bVar;
        Application applicationA = i.b().a();
        this.f84109a = applicationA;
        BluetoothManager bluetoothManager = (BluetoothManager) applicationA.getSystemService("bluetooth");
        if (bluetoothManager != null) {
            this.f84110b = bluetoothManager.getAdapter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(List<BluetoothGattService> list) {
        for (BluetoothGattService bluetoothGattService : list) {
            if (bluetoothGattService.getUuid().toString().equalsIgnoreCase(this.f84120l.d())) {
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                    if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(this.f84120l.c())) {
                        this.f84112d = bluetoothGattCharacteristic;
                        this.f84114f = true;
                    } else if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(this.f84120l.e())) {
                        this.f84113e = bluetoothGattCharacteristic;
                        this.f84115g = true;
                    }
                    if (this.f84114f && this.f84115g) {
                        this.f84118j = true;
                        E();
                        return;
                    }
                }
            }
        }
        if (!this.f84114f) {
            D(new h(6, "bluetooth is not readable"));
        }
        if (this.f84115g) {
            return;
        }
        D(new h(7, "bluetooth is not writable"));
    }

    private void B(h hVar) {
        io.reactivex.subjects.c<h> cVar = this.f84123o;
        if (cVar != null) {
            cVar.onNext(hVar);
            if (this.f84123o.t1() || this.f84123o.u1()) {
                return;
            }
            this.f84123o.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        int i11 = f84105q;
        if (i11 >= 10) {
            f84105q = 0;
        } else {
            f84105q = i11 + 1;
            L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(h hVar) {
        F();
        x();
        H(hVar);
    }

    private void E() {
        B(new h(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        this.f84118j = false;
        this.f84114f = false;
        this.f84115g = false;
        this.f84116h = false;
        this.f84121m = false;
        f84108t = false;
        this.f84117i = false;
        this.f84119k = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(h hVar) {
        B(hVar);
        b bVar = this.f84122n;
        if (bVar != null) {
            bVar.b(hVar, EnumBLEStatus.BLE_STATUS_DISCONNECTED);
            this.f84122n = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (bluetoothGattCharacteristic != null) {
            J(bluetoothGattCharacteristic.getValue());
        }
    }

    private void J(byte[] bArr) {
        b bVar = this.f84122n;
        if (bVar == null || bArr == null || bArr.length <= 0) {
            return;
        }
        bVar.e(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        List<byte[]> list = f84107s;
        synchronized (list) {
            if (list.size() > 0) {
                byte[] bArr = list.get(0);
                if (bArr != null && bArr.length != 0) {
                    if (M(bArr)) {
                        f84105q = 0;
                    } else {
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: oe0.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f84103a.C();
                            }
                        }, 100L);
                    }
                }
            }
        }
    }

    private boolean M(byte[] bArr) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f84113e;
        if (bluetoothGattCharacteristic == null || this.f84111c == null || this.f84116h) {
            return false;
        }
        this.f84116h = true;
        bluetoothGattCharacteristic.setWriteType(2);
        this.f84113e.setValue(bArr);
        return this.f84111c.writeCharacteristic(this.f84113e);
    }

    static /* synthetic */ int o(g gVar) {
        int i11 = gVar.f84119k;
        gVar.f84119k = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        BluetoothGatt bluetoothGatt = this.f84111c;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
            this.f84111c = null;
        }
    }

    boolean G() {
        BluetoothGatt bluetoothGatt;
        if (!this.f84118j || this.f84110b == null || (bluetoothGatt = this.f84111c) == null || this.f84116h) {
            return false;
        }
        if (this.f84117i) {
            L();
            return false;
        }
        this.f84116h = true;
        return bluetoothGatt.readCharacteristic(this.f84112d);
    }

    void K(byte[] bArr) {
        int i11;
        if (!this.f84118j || bArr == null || bArr.length == 0) {
            return;
        }
        if (bArr.length <= f84106r) {
            f84107s.add(bArr);
            this.f84117i = true;
        } else {
            int i12 = 0;
            while (true) {
                int length = bArr.length;
                i11 = f84106r;
                if (i12 >= length / i11) {
                    break;
                }
                int i13 = i11 * i12;
                i12++;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i11 * i12);
                if (bArrCopyOfRange.length > 0) {
                    f84107s.add(bArrCopyOfRange);
                    this.f84117i = true;
                }
            }
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i11 * i12, bArr.length);
            if (bArrCopyOfRange2.length > 0) {
                f84107s.add(bArrCopyOfRange2);
                this.f84117i = true;
            }
        }
        if (f84108t) {
            return;
        }
        f84108t = true;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: oe0.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f84104a.L();
            }
        }, 200L);
    }

    ze0.t<h> y() {
        if (this.f84110b == null) {
            D(new h(2, "Bluetooth Adapter is null"));
            return this.f84123o;
        }
        if (this.f84120l.a() == null) {
            D(new h(3, "Bluetooth Address is null"));
            return this.f84123o;
        }
        BluetoothGatt bluetoothGatt = this.f84111c;
        if (bluetoothGatt != null) {
            if (!bluetoothGatt.connect()) {
                D(new h(4, "Bluetooth reConnect fail"));
            }
            return this.f84123o;
        }
        BluetoothDevice remoteDevice = this.f84110b.getRemoteDevice(this.f84120l.a());
        if (remoteDevice == null) {
            D(new h(5, "Bluetooth device is null"));
            return this.f84123o;
        }
        if (this.f84111c != null) {
            F();
            x();
        }
        this.f84111c = remoteDevice.connectGatt(this.f84109a, false, this.f84124p);
        return this.f84123o;
    }

    void z() {
        F();
        BluetoothGatt bluetoothGatt = this.f84111c;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
        }
    }
}
