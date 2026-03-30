package ce0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tplink.tdp.bean.BaseTDPDevice;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import df0.l;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.subjects.PublishSubject;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.zip.CRC32;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TDPClient.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramChannel f1944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Selector f1945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InetSocketAddress f1946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private de0.b f1947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.subjects.c<BaseTDPDevice> f1948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f1949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ConnectivityManager f1950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Network f1952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f1953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CompletableSubject f1954k;

    /* JADX INFO: compiled from: TDPClient.java */
    @RequiresApi(api = 21)
    static class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f1955a;

        a(k kVar) {
            this.f1955a = kVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            qb0.a.d("TDP", "TDPNetworkCallback." + network.toString());
            this.f1955a.f1952i = network;
            this.f1955a.f1954k.onComplete();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i11) {
            super.onLosing(network, i11);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
        }
    }

    public k(Context context, boolean z11) {
        this(context, z11, null);
    }

    private void A(long j11) {
        this.f1949f.c(q.f1(j11, TimeUnit.MILLISECONDS).M0(new df0.g() { // from class: ce0.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1943a.s((Long) obj);
            }
        }));
    }

    private <T extends BaseTDPDevice> void B(ee0.b<T> bVar) {
        this.f1949f.c(q.h0(bVar).R0(jf0.a.c()).A(new df0.a() { // from class: ce0.h
            @Override // df0.a
            public final void run() throws IOException {
                this.f1941a.m();
            }
        }).N0(new df0.g() { // from class: ce0.i
            @Override // df0.g
            public final void accept(Object obj) throws IOException {
                this.f1942a.q((ee0.b) obj);
            }
        }, new f(this)));
    }

    private <T extends BaseTDPDevice> void C(final de0.c<T> cVar, final boolean z11) {
        io.reactivex.disposables.a aVar = this.f1949f;
        CompletableSubject completableSubject = this.f1954k;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aVar.c(completableSubject.H(300L, timeUnit).v().d(q.f0(0L, cVar.a(), 0L, cVar.c(), timeUnit).H(new df0.g() { // from class: ce0.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1934a.t(cVar, z11, (io.reactivex.disposables.b) obj);
            }
        })).O0(new df0.g() { // from class: ce0.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1937a.u((Long) obj);
            }
        }, new f(this), new df0.a() { // from class: ce0.g
            @Override // df0.a
            public final void run() throws Exception {
                this.f1939a.v(cVar);
            }
        }));
    }

    private void E() {
        a aVar;
        ConnectivityManager connectivityManager = this.f1950g;
        if (connectivityManager == null || (aVar = this.f1953j) == null) {
            return;
        }
        connectivityManager.unregisterNetworkCallback(aVar);
        this.f1953j = null;
    }

    private boolean F(de0.b bVar, byte[] bArr, int i11) {
        if (bVar.f() <= 0) {
            return false;
        }
        int iD = bVar.d();
        System.arraycopy(vb0.a.c(TDPDefine.TDP_CHECKSUM_DEFAULT), 0, bArr, 12, 4);
        int iF = bVar.f() + 16;
        byte[] bArr2 = new byte[iF];
        if (bArr.length < iF) {
            return false;
        }
        System.arraycopy(bArr, i11, bArr2, 0, iF);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr2);
        return iD == ((int) crc32.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() throws IOException {
        qb0.a.d("TDP", "mDatagramChannel.close");
        Selector selector = this.f1945b;
        if (selector != null && selector.isOpen()) {
            this.f1945b.close();
        }
        if (this.f1944a.isOpen()) {
            this.f1944a.close();
        }
        if (this.f1948e.t1() || this.f1948e.u1()) {
            return;
        }
        this.f1948e.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        qb0.a.d("TDP", "handleTDPComplete");
        E();
        if (!this.f1948e.t1() && !this.f1948e.u1()) {
            this.f1948e.onComplete();
        }
        io.reactivex.disposables.a aVar = this.f1949f;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Throwable th2) {
        qb0.a.d("TDP", "handleTDPException" + th2.toString());
        E();
        if (!this.f1948e.t1() && !this.f1948e.u1()) {
            this.f1948e.onError(th2);
        }
        io.reactivex.disposables.a aVar = this.f1949f;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends BaseTDPDevice> void q(ee0.b<T> bVar) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192);
        this.f1944a.register(this.f1945b, 1);
        while (this.f1945b.select() > 0) {
            Iterator<SelectionKey> it = this.f1945b.selectedKeys().iterator();
            while (it.hasNext()) {
                if (it.next().isReadable()) {
                    qb0.a.d("TDP", "mDatagramChannel.receive");
                    this.f1944a.receive(byteBufferAllocate);
                    z(byteBufferAllocate, bVar);
                }
                it.remove();
            }
        }
    }

    private void r() throws IOException {
        qb0.a.d("TDP", "mDatagramChannel.send");
        this.f1944a.send(ByteBuffer.wrap(this.f1947d.e()), this.f1946c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(Long l11) throws Exception {
        qb0.a.q("TDP", "scheduleTDPCompleteTask");
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(de0.c cVar, boolean z11, io.reactivex.disposables.b bVar) throws Exception {
        y(cVar, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Long l11) throws Exception {
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(de0.c cVar) throws Exception {
        A(cVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t w(de0.c cVar) throws Exception {
        C(cVar, true);
        return this.f1948e.v1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends BaseTDPDevice> List<T> x(List<T> list, T t11) {
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (next.getMac() != null && next.getMac().equals(t11.getMac())) {
                list.remove(next);
                break;
            }
        }
        list.add(t11);
        return list;
    }

    private <T extends BaseTDPDevice> void y(de0.c<T> cVar, boolean z11) throws IOException {
        int i11;
        Network network;
        qb0.a.d("TDP", "DatagramChannel.open");
        DatagramChannel datagramChannelOpen = DatagramChannel.open();
        this.f1944a = datagramChannelOpen;
        datagramChannelOpen.socket().setReuseAddress(true);
        this.f1944a.socket().setSoTimeout(8000);
        this.f1944a.configureBlocking(false);
        if (this.f1951h && (network = this.f1952i) != null) {
            try {
                network.bindSocket(this.f1944a.socket());
            } catch (IOException | SecurityException e11) {
                qb0.a.g("TDP", e11, "bindSocket", new Object[0]);
            }
        }
        this.f1946c = new InetSocketAddress(cVar.g(), cVar.h());
        if (z11) {
            this.f1944a.socket().setBroadcast(true);
            i11 = 16;
        } else {
            i11 = 32;
        }
        byte bI = cVar.i();
        ee0.b<T> cVar2 = bI == 1 ? new ee0.c<>(cVar.f()) : new ee0.a<>(cVar.f());
        this.f1947d = new de0.b(bI, cVar.d(), (byte) (i11 | 1), cVar.e());
        this.f1945b = Selector.open();
        B(cVar2);
    }

    private <T extends BaseTDPDevice> void z(ByteBuffer byteBuffer, ee0.b<T> bVar) {
        byte[] bArrArray = byteBuffer.array();
        byteBuffer.flip();
        int iF = 0;
        while (iF < bArrArray.length) {
            if (byteBuffer.remaining() < 16) {
                byteBuffer.compact();
                return;
            }
            de0.b bVar2 = new de0.b(byteBuffer);
            if (!F(bVar2, bArrArray, iF)) {
                byteBuffer.clear();
                return;
            }
            int i11 = iF + 16;
            byte bG = bVar2.g();
            if (bVar2.h() == this.f1947d.h() && bVar2.i() == this.f1947d.i() && (bG == 0 || bG == 1)) {
                byte[] bArr = new byte[bVar2.f()];
                byteBuffer.get(bArr);
                BaseTDPDevice baseTDPDeviceA = bVar.a(bArr);
                if (baseTDPDeviceA != null) {
                    qb0.a.n("parseTdpPkt", baseTDPDeviceA.toString());
                    if (!this.f1948e.t1() && !this.f1948e.u1()) {
                        this.f1948e.onNext(baseTDPDeviceA);
                    }
                }
            }
            iF = i11 + bVar2.f();
        }
        byteBuffer.compact();
    }

    public <T extends BaseTDPDevice> q<List<T>> D(@NonNull de0.c<T> cVar) {
        return q.h0(cVar).P(new l() { // from class: ce0.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1931a.w((de0.c) obj);
            }
        }).f(cVar.f()).F0(new ArrayList(), new df0.c() { // from class: ce0.b
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f1932a.x((List) obj, (BaseTDPDevice) obj2);
            }
        }).A(new df0.a() { // from class: ce0.c
            @Override // df0.a
            public final void run() {
                this.f1933a.o();
            }
        });
    }

    public Network n() {
        return this.f1952i;
    }

    public k(Context context, boolean z11, Network network) {
        this.f1954k = CompletableSubject.Q();
        this.f1948e = PublishSubject.x1();
        this.f1949f = new io.reactivex.disposables.a();
        this.f1951h = z11;
        this.f1952i = network;
        if (z11 && network != null) {
            this.f1954k.onComplete();
            return;
        }
        if (!z11 || context == null || context.checkPermission("android.permission.CHANGE_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
            this.f1954k.onComplete();
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.f1950g = connectivityManager;
        if (connectivityManager == null) {
            this.f1954k.onComplete();
            return;
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(13).addTransportType(1).build();
        a aVar = new a(this);
        this.f1953j = aVar;
        try {
            this.f1950g.requestNetwork(networkRequestBuild, aVar);
        } catch (SecurityException unused) {
            this.f1954k.onComplete();
        }
    }
}
