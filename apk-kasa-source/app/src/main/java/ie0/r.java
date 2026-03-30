package ie0;

import com.tplink.tmp.enumerate.EnumTMPTransportStatus;
import com.tplink.tmp.enumerate.EnumTMPTransportType;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: TMPAbstractTransport.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumTMPTransportType f78233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private me0.d f78234c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b> f78232a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumTMPTransportStatus f78235d = EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_IDLE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ne0.b f78236e = new ne0.b(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ExecutorService f78237f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ExecutorService f78238g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ByteBuffer f78239h = ByteBuffer.allocate(1048576);

    /* JADX INFO: compiled from: TMPAbstractTransport.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f78240a;

        static {
            int[] iArr = new int[EnumTMPTransportStatus.values().length];
            f78240a = iArr;
            try {
                iArr[EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78240a[EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78240a[EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: TMPAbstractTransport.java */
    public interface b {
        void a(r rVar);

        void b(ne0.b bVar, r rVar);

        void c(r rVar);
    }

    protected r(EnumTMPTransportType enumTMPTransportType, me0.d dVar) {
        this.f78233b = enumTMPTransportType;
        this.f78234c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(int i11, ze0.y yVar) throws Exception {
        while (true) {
            synchronized (this.f78239h) {
                this.f78239h.flip();
                if (this.f78239h.limit() >= i11) {
                    byte[] bArr = new byte[i11];
                    this.f78239h.get(bArr);
                    yVar.onSuccess(bArr);
                    this.f78239h.compact();
                    this.f78239h.notifyAll();
                    return;
                }
                this.f78239h.compact();
                this.f78239h.notifyAll();
                this.f78239h.wait();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(byte[] bArr) throws Exception {
        while (true) {
            synchronized (this.f78239h) {
                if (this.f78239h.remaining() >= bArr.length) {
                    this.f78239h.put(bArr);
                    this.f78239h.notifyAll();
                    return;
                } else {
                    this.f78239h.notifyAll();
                    this.f78239h.wait();
                }
            }
        }
    }

    private void o() {
        synchronized (this.f78232a) {
            Iterator<b> it = this.f78232a.iterator();
            while (it.hasNext()) {
                p(it.next());
            }
        }
    }

    private void p(b bVar) {
        int i11 = a.f78240a[this.f78235d.ordinal()];
        if (i11 == 1) {
            bVar.a(this);
        } else if (i11 == 2) {
            bVar.c(this);
        } else {
            if (i11 != 3) {
                return;
            }
            bVar.b(this.f78236e, this);
        }
    }

    public void i() {
        synchronized (this.f78232a) {
            this.f78232a.clear();
        }
        this.f78233b = null;
        this.f78234c = null;
        this.f78235d = null;
    }

    public abstract ze0.q<ne0.b> j();

    protected int k() {
        me0.d dVar = this.f78234c;
        if (dVar == null) {
            return -1;
        }
        return dVar.a();
    }

    public void n(b bVar) {
        synchronized (this.f78232a) {
            if (!this.f78232a.contains(bVar)) {
                this.f78232a.add(bVar);
            }
        }
        p(bVar);
    }

    public ze0.x<byte[]> q(final int i11) {
        return ze0.x.f(new ze0.a0() { // from class: ie0.p
            @Override // ze0.a0
            public final void subscribe(ze0.y yVar) throws Exception {
                this.f78227a.l(i11, yVar);
            }
        }).o(jf0.a.b(this.f78238g));
    }

    protected void r(byte[] bArr) {
        ze0.q.h0(bArr).o0(jf0.a.b(this.f78237f)).M0(new df0.g() { // from class: ie0.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78231a.m((byte[]) obj);
            }
        });
    }

    protected void s(EnumTMPTransportStatus enumTMPTransportStatus) {
        if (enumTMPTransportStatus.getValue() <= this.f78235d.getValue()) {
            return;
        }
        this.f78235d = enumTMPTransportStatus;
        o();
    }

    protected void t(ne0.b bVar, EnumTMPTransportStatus enumTMPTransportStatus) {
        if (this.f78235d == null || enumTMPTransportStatus.getValue() <= this.f78235d.getValue()) {
            return;
        }
        this.f78235d = enumTMPTransportStatus;
        this.f78236e = bVar;
        o();
    }

    public abstract ze0.q<ne0.b> u(byte[] bArr);
}
