package ie0;

import androidx.annotation.NonNull;
import com.tplink.tmp.enumerate.EnumTMPLayerStatus;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import ie0.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: TMPLayer.java */
/* JADX INFO: loaded from: classes4.dex */
public class e2 implements r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f78144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f78145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f78146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78147d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnumTMPLayerStatus f78148e = EnumTMPLayerStatus.TMP_LAYER_STATUS_IDLE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.subjects.c<ke0.g> f78149f = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ExecutorService f78150g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ExecutorService f78151h = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f78152i = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f78153j = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<c> f78154k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ne0.b f78155l = new ne0.b(-1);

    /* JADX INFO: compiled from: TMPLayer.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f78156a = true;

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(ke0.g gVar) {
            e2.this.j0(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ ze0.t f(Boolean bool) throws Exception {
            return e2.this.f78145b == 0 ? e2.this.g0() : e2.this.h0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(final ke0.g gVar) throws Exception {
            if (e2.this.f78151h != null) {
                e2.this.f78151h.execute(new Runnable() { // from class: ie0.d2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78139a.e(gVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(Throwable th2) throws Exception {
            e2.this.i0(th2);
            this.f78156a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (this.f78156a && e2.this.f78152i != null) {
                e2.this.f78152i.W0(1L).P(new df0.l() { // from class: ie0.a2
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return this.f78128a.f((Boolean) obj);
                    }
                }).N0(new df0.g() { // from class: ie0.b2
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f78131a.g((ke0.g) obj);
                    }
                }, new df0.g() { // from class: ie0.c2
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f78135a.h((Throwable) obj);
                    }
                });
            }
            e2.this.q0();
            e2.this.f78149f = null;
        }
    }

    /* JADX INFO: compiled from: TMPLayer.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f78158a;

        static {
            int[] iArr = new int[EnumTMPLayerStatus.values().length];
            f78158a = iArr;
            try {
                iArr[EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78158a[EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78158a[EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: TMPLayer.java */
    public interface c {
        void d(ne0.b bVar, e2 e2Var);

        void e(e2 e2Var);

        void f(e2 e2Var);
    }

    e2(byte b11, byte b12, @NonNull r rVar) {
        this.f78144a = b11;
        this.f78145b = b12;
        this.f78146c = rVar;
        rVar.n(this);
    }

    private int I() {
        int i11;
        synchronized (this) {
            i11 = this.f78147d;
            this.f78147d = i11 + 1;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t J(Boolean bool) throws Exception {
        return this.f78153j.W0(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t K(ke0.g gVar, Boolean bool) throws Exception {
        if (this.f78146c == null) {
            throw new TPGeneralNetworkException(-1201);
        }
        byte[] bArrD = gVar.d();
        CRC32 crc32 = new CRC32();
        crc32.update(bArrD);
        System.arraycopy(je0.a.a((int) crc32.getValue()), 0, bArrD, 12, 4);
        return this.f78146c.u(bArrD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t L(ne0.b bVar) throws Exception {
        return this.f78149f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean M(int i11, ke0.g gVar) throws Exception {
        return (gVar.b() instanceof ke0.f) && i11 == ((ke0.f) gVar.b()).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.a N(ke0.g gVar) throws Exception {
        ne0.b bVar = new ne0.b(((ke0.f) gVar.b()).d());
        return bVar.a() != 0 ? new ne0.a(bVar.a(), bVar.b()) : new ne0.a(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.a O(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException)) {
            return new ne0.a(-1);
        }
        TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
        return new ne0.a(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t P(Boolean bool) throws Exception {
        return this.f78153j.W0(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Q(ke0.g gVar, Boolean bool) throws Exception {
        r rVar = this.f78146c;
        if (rVar != null) {
            return rVar.u(gVar.d());
        }
        throw new TPGeneralNetworkException(-1201);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t R(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            return this.f78149f;
        }
        throw new TPGeneralNetworkException(bVar.a(), bVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean S(ke0.g gVar, ke0.g gVar2) throws Exception {
        return gVar.b().a() == gVar2.b().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.b T(ke0.g gVar) throws Exception {
        return new ne0.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.a U(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException)) {
            return new ne0.a(-1);
        }
        TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
        return new ne0.a(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t V(ke0.g gVar, Boolean bool) throws Exception {
        r rVar = this.f78146c;
        if (rVar != null) {
            return rVar.u(gVar.d());
        }
        throw new TPGeneralNetworkException(-1201);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.a X(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException)) {
            return new ne0.a(-1234);
        }
        TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
        return new ne0.a(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Y(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            return this.f78149f;
        }
        throw new TPGeneralNetworkException(bVar.a(), bVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean Z(ke0.g gVar) throws Exception {
        byte bA = gVar.b().a();
        return bA == 2 || bA == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t a0(ke0.g gVar) throws Exception {
        return gVar.b().a() == 2 ? n0() : gVar.b().a() == 3 ? ze0.q.h0(new ne0.b(-1233)) : ze0.q.h0(new ne0.b(-1234));
    }

    private void e0() {
        synchronized (this.f78154k) {
            Iterator<c> it = this.f78154k.iterator();
            while (it.hasNext()) {
                f0(it.next());
            }
        }
    }

    private void f0(c cVar) {
        int i11 = b.f78158a[this.f78148e.ordinal()];
        if (i11 == 1) {
            cVar.e(this);
        } else if (i11 == 2) {
            cVar.f(this);
        } else {
            if (i11 != 3) {
                return;
            }
            cVar.d(this.f78155l, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<ke0.g> g0() throws TPGeneralNetworkException {
        ke0.g gVar;
        r rVar = this.f78146c;
        if (rVar == null) {
            throw new TPGeneralNetworkException(-1201);
        }
        byte[] bArrD = rVar.q(2).d();
        if (this.f78144a != bArrD[0]) {
            d0(new ne0.b(-1202));
            throw new TPGeneralNetworkException(-1201);
        }
        if (this.f78145b != bArrD[1]) {
            d0(new ne0.b(-1203));
            throw new TPGeneralNetworkException(-1201);
        }
        byte[] bArrD2 = this.f78146c.q(2).d();
        byte b11 = bArrD2[0];
        if (6 == b11) {
            TPGeneralNetworkException tPGeneralNetworkExceptionB = je0.b.b(new ke0.f(this.f78144a, this.f78145b, bArrD2[0], bArrD2[1], this.f78146c.q(12).d()).d());
            d0(new ne0.b(tPGeneralNetworkExceptionB.getErrCode(), tPGeneralNetworkExceptionB.getErrMsg()));
            throw tPGeneralNetworkExceptionB;
        }
        if (5 == b11 || 4 == b11) {
            ke0.f fVar = new ke0.f(this.f78144a, this.f78145b, bArrD2[0], bArrD2[1], this.f78146c.q(12).d());
            ke0.g gVar2 = new ke0.g(fVar, fVar.e() > 0 ? this.f78146c.q(fVar.e()).d() : null);
            int iC = fVar.c();
            fVar.g(TDPDefine.TDP_CHECKSUM_DEFAULT);
            byte[] bArrD3 = gVar2.d();
            CRC32 crc32 = new CRC32();
            crc32.update(bArrD3);
            if (iC != ((int) crc32.getValue())) {
                TPGeneralNetworkException tPGeneralNetworkException = new TPGeneralNetworkException(-1211);
                d0(new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg()));
                throw tPGeneralNetworkException;
            }
            fVar.g(iC);
            gVar = gVar2;
        } else {
            gVar = new ke0.g(new ke0.e(this.f78144a, this.f78145b, b11, bArrD2[1]));
        }
        return ze0.q.h0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<ke0.g> h0() throws TPGeneralNetworkException {
        ke0.g gVar;
        r rVar = this.f78146c;
        if (rVar == null) {
            throw new TPGeneralNetworkException(-1201);
        }
        byte[] bArrD = rVar.q(2).d();
        if (this.f78144a != bArrD[0]) {
            d0(new ne0.b(-1202));
            throw new TPGeneralNetworkException(-1201);
        }
        if (this.f78145b != bArrD[1]) {
            d0(new ne0.b(-1203));
            throw new TPGeneralNetworkException(-1201);
        }
        byte[] bArrD2 = this.f78146c.q(2).d();
        byte b11 = bArrD2[0];
        if (6 == b11) {
            TPGeneralNetworkException tPGeneralNetworkExceptionC = je0.b.c(bArrD2[1]);
            d0(new ne0.b(tPGeneralNetworkExceptionC.getErrCode(), tPGeneralNetworkExceptionC.getErrMsg()));
            throw tPGeneralNetworkExceptionC;
        }
        ke0.e eVar = new ke0.e(this.f78144a, this.f78145b, b11, bArrD2[1]);
        if (5 != bArrD2[0]) {
            gVar = new ke0.g(eVar);
        } else {
            ke0.f fVar = new ke0.f(this.f78144a, this.f78145b, bArrD2[0], bArrD2[1], this.f78146c.q(12).d());
            ke0.g gVar2 = new ke0.g(fVar, fVar.e() > 0 ? this.f78146c.q(fVar.e()).d() : null);
            int iC = fVar.c();
            fVar.g(TDPDefine.TDP_CHECKSUM_DEFAULT);
            byte[] bArrD3 = gVar2.d();
            CRC32 crc32 = new CRC32();
            crc32.update(bArrD3);
            if (iC != ((int) crc32.getValue())) {
                TPGeneralNetworkException tPGeneralNetworkException = new TPGeneralNetworkException(-1211);
                d0(new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg()));
                throw tPGeneralNetworkException;
            }
            fVar.g(iC);
            gVar = gVar2;
        }
        return ze0.q.h0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(Throwable th2) {
        io.reactivex.subjects.c<ke0.g> cVar = this.f78149f;
        if (cVar == null || cVar.t1() || this.f78149f.u1()) {
            return;
        }
        this.f78149f.onError(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(ke0.g gVar) {
        io.reactivex.subjects.c<ke0.g> cVar = this.f78149f;
        if (cVar == null || cVar.t1() || this.f78149f.u1()) {
            return;
        }
        this.f78149f.onNext(gVar);
    }

    private ze0.q<ne0.b> n0() {
        return o0(new ke0.g(new ke0.e(this.f78144a, this.f78145b, (byte) 2, (byte) 0)));
    }

    private ze0.q<ne0.b> o0(final ke0.g gVar) {
        return this.f78152i.W0(1L).P(new df0.l() { // from class: ie0.v1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78253a.V(gVar, (Boolean) obj);
            }
        });
    }

    private ze0.q<ne0.b> p0() {
        return o0(new ke0.g(new ke0.e(this.f78144a, this.f78145b, (byte) 1, (byte) 0))).P(new df0.l() { // from class: ie0.i1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78198a.Y((ne0.b) obj);
            }
        }).N(new df0.n() { // from class: ie0.r1
            @Override // df0.n
            public final boolean test(Object obj) {
                return e2.Z((ke0.g) obj);
            }
        }).W0(1L).P(new df0.l() { // from class: ie0.s1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78244a.a0((ke0.g) obj);
            }
        }).G(new df0.g() { // from class: ie0.t1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78249a.W((ne0.b) obj);
            }
        }).s0(new df0.l() { // from class: ie0.u1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e2.X((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        ExecutorService executorService = this.f78151h;
        if (executorService != null) {
            executorService.shutdown();
            this.f78151h = null;
        }
    }

    private void r0() {
        ExecutorService executorService = this.f78150g;
        if (executorService != null) {
            executorService.shutdown();
            this.f78150g = null;
        }
    }

    private void s0() {
        this.f78150g.execute(new a());
    }

    void E() {
        r0();
        q0();
        synchronized (this.f78154k) {
            this.f78154k.clear();
        }
        this.f78146c = null;
        this.f78153j = null;
        this.f78152i = null;
    }

    ze0.q<ne0.b> F() {
        if (this.f78145b == 0) {
            return p0();
        }
        c0();
        return ze0.q.h0(new ne0.b());
    }

    public byte G() {
        return this.f78144a;
    }

    public byte H() {
        return this.f78145b;
    }

    @Override // ie0.r.b
    public void b(ne0.b bVar, r rVar) {
        TPGeneralNetworkException tPGeneralNetworkException = new TPGeneralNetworkException(bVar.a(), bVar.b());
        io.reactivex.subjects.c<Boolean> cVar = this.f78152i;
        if (cVar != null && !cVar.t1() && !this.f78152i.u1()) {
            this.f78152i.onError(tPGeneralNetworkException);
        }
        i0(tPGeneralNetworkException);
        this.f78155l = bVar;
        this.f78148e = EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED;
    }

    public void b0(c cVar) {
        synchronized (this.f78154k) {
            if (!this.f78154k.contains(cVar)) {
                this.f78154k.add(cVar);
            }
        }
        f0(cVar);
    }

    @Override // ie0.r.b
    public void c(r rVar) {
        this.f78152i.onNext(Boolean.TRUE);
        s0();
    }

    protected void c0() {
        int value = this.f78148e.getValue();
        EnumTMPLayerStatus enumTMPLayerStatus = EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTED;
        if (value > enumTMPLayerStatus.getValue()) {
            return;
        }
        this.f78148e = enumTMPLayerStatus;
        e0();
        this.f78153j.onNext(Boolean.TRUE);
    }

    protected void d0(ne0.b bVar) {
        int value = this.f78148e.getValue();
        EnumTMPLayerStatus enumTMPLayerStatus = EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED;
        if (value > enumTMPLayerStatus.getValue()) {
            return;
        }
        this.f78148e = enumTMPLayerStatus;
        this.f78155l = bVar;
        e0();
        io.reactivex.subjects.c<Boolean> cVar = this.f78153j;
        if (cVar == null || cVar.u1() || this.f78153j.t1()) {
            return;
        }
        this.f78153j.onError(new TPGeneralNetworkException(bVar.a(), bVar.b()));
    }

    ze0.q<ne0.a<ke0.g>> k0(final ke0.g gVar, byte b11) {
        if (this.f78148e == EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED) {
            return ze0.q.h0(new ne0.a(this.f78155l.a(), this.f78155l.b()));
        }
        final int I = I();
        gVar.e(new ke0.f(this.f78144a, this.f78145b, b11, (byte) 0, gVar.c(), (byte) 0, (byte) 0, I, TDPDefine.TDP_CHECKSUM_DEFAULT));
        return this.f78152i.W0(1L).P(new df0.l() { // from class: ie0.w1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78256a.J((Boolean) obj);
            }
        }).P(new df0.l() { // from class: ie0.x1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78259a.K(gVar, (Boolean) obj);
            }
        }).P(new df0.l() { // from class: ie0.y1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78262a.L((ne0.b) obj);
            }
        }).N(new df0.n() { // from class: ie0.z1
            @Override // df0.n
            public final boolean test(Object obj) {
                return e2.M(I, (ke0.g) obj);
            }
        }).W0(1L).i0(new df0.l() { // from class: ie0.j1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e2.N((ke0.g) obj);
            }
        }).s0(new df0.l() { // from class: ie0.k1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e2.O((Throwable) obj);
            }
        });
    }

    ze0.q<ne0.b> l0(final ke0.g gVar) {
        return this.f78152i.W0(1L).P(new df0.l() { // from class: ie0.l1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78207a.P((Boolean) obj);
            }
        }).P(new df0.l() { // from class: ie0.m1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78211a.Q(gVar, (Boolean) obj);
            }
        }).P(new df0.l() { // from class: ie0.n1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78215a.R((ne0.b) obj);
            }
        }).N(new df0.n() { // from class: ie0.o1
            @Override // df0.n
            public final boolean test(Object obj) {
                return e2.S(gVar, (ke0.g) obj);
            }
        }).W0(1L).i0(new df0.l() { // from class: ie0.p1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e2.T((ke0.g) obj);
            }
        }).s0(new df0.l() { // from class: ie0.q1
            @Override // df0.l
            public final Object apply(Object obj) {
                return e2.U((Throwable) obj);
            }
        });
    }

    ze0.q<ne0.a<ke0.g>> m0(ke0.g gVar) {
        return k0(gVar, (byte) 5);
    }

    @Override // ie0.r.b
    public void a(r rVar) {
    }
}
