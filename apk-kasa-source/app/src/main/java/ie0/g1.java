package ie0;

import androidx.core.app.NotificationManagerCompat;
import com.tplink.tmp.enumerate.EnumTMPClientStatus;
import com.tplink.tmp.enumerate.EnumTMPTransportType;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import ie0.e2;
import ie0.o;
import ie0.r;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TMPClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class g1 implements r.b, e2.c, o.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h1 f78165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f78166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r f78167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private le0.c f78168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e2 f78169f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumTMPClientStatus f78164a = EnumTMPClientStatus.TMPCLIENT_STATUS_IDLE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f78170g = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ne0.b f78171h = new ne0.b(-1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f78172i = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.reactivex.disposables.a f78173j = new io.reactivex.disposables.a();

    /* JADX INFO: compiled from: TMPClient.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f78174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f78175b;

        static {
            int[] iArr = new int[EnumTMPClientStatus.values().length];
            f78175b = iArr;
            try {
                iArr[EnumTMPClientStatus.TMPCLIENT_STATUS_CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78175b[EnumTMPClientStatus.TMPCLIENT_STATUS_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78175b[EnumTMPClientStatus.TMPCLIENT_STATUS_DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[EnumTMPTransportType.values().length];
            f78174a = iArr2;
            try {
                iArr2[EnumTMPTransportType.TRANSPORT_TYPE_ATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f78174a[EnumTMPTransportType.TRANSPORT_TYPE_BLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public g1(le0.c cVar) {
        this.f78168e = cVar;
        int i11 = a.f78174a[cVar.e().ordinal()];
        if (i11 == 1) {
            le0.a aVar = (le0.a) cVar;
            me0.a aVar2 = new me0.a(aVar.m(), aVar.n(), aVar.l());
            aVar2.b(cVar.b());
            this.f78167d = new c(aVar2);
        } else if (i11 != 2) {
            me0.c cVar2 = new me0.c((le0.d) cVar);
            cVar2.b(cVar.b());
            this.f78167d = new l(cVar.e(), cVar2);
        } else {
            le0.b bVar = (le0.b) cVar;
            me0.b bVar2 = new me0.b(bVar.l(), bVar.o(), bVar.n(), bVar.p(), bVar.m());
            bVar2.b(cVar.b());
            this.f78167d = new h(cVar.e(), bVar2);
        }
        this.f78169f = new e2(cVar.c(), cVar.d(), this.f78167d);
        byte bA = cVar.a();
        if (bA == 1) {
            this.f78166c = new z(this.f78169f);
        } else if (bA == 2) {
            this.f78166c = new i0(this.f78169f);
        } else {
            if (bA != 3) {
                throw new UnsupportedOperationException(String.format("Business Version %d is not supported yet.", Byte.valueOf(cVar.a())));
            }
            this.f78166c = new r0(this.f78169f);
        }
        this.f78167d.n(this);
        this.f78169f.b0(this);
        this.f78166c.j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        if (this.f78172i.decrementAndGet() <= 0) {
            r rVar = this.f78167d;
            if (rVar instanceof c) {
                ((c) rVar).z();
            }
            r rVar2 = this.f78167d;
            if (rVar2 == null || rVar2.k() < 0) {
                return;
            }
            this.f78173j.c(ze0.q.f1(this.f78167d.k(), TimeUnit.MILLISECONDS).M0(new df0.g() { // from class: ie0.e1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78143a.J((Long) obj);
                }
            }));
        }
    }

    private void D() {
        this.f78172i.incrementAndGet();
        if (this.f78173j.g() > 0) {
            this.f78173j.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t E(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            return this.f78169f.F();
        }
        T(bVar);
        return ze0.q.h0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t F(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            return this.f78166c.g();
        }
        T(bVar);
        return ze0.q.h0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            R();
        } else {
            T(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException)) {
            T(new ne0.b(-1, th2.toString()));
        } else {
            TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
            T(new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(io.reactivex.disposables.b bVar) throws Exception {
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Long l11) throws Exception {
        C().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(io.reactivex.disposables.b bVar) throws Exception {
        D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t L(byte b11, Boolean bool) throws Exception {
        return this.f78169f.k0(new ke0.g(), b11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean M(ne0.a aVar) throws Exception {
        return Boolean.valueOf(aVar.a() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t N(byte b11, Boolean bool) throws Exception {
        return this.f78169f.l0(new ke0.g(new ke0.e(this.f78169f.G(), this.f78169f.H(), b11, (byte) 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean O(ne0.b bVar) throws Exception {
        return Boolean.valueOf(bVar.a() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t P(je0.d dVar, Boolean bool) throws Exception {
        return this.f78166c.n(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        D();
    }

    private ze0.q<Boolean> U(byte b11) {
        e2 e2Var;
        return (this.f78164a == EnumTMPClientStatus.TMPCLIENT_STATUS_DISCONNECTED || this.f78170g == null || (e2Var = this.f78169f) == null) ? ze0.q.h0(Boolean.FALSE) : e2Var.H() == 0 ? V(b11) : W(b11);
    }

    private ze0.q<Boolean> V(final byte b11) {
        return this.f78170g.W0(1L).P(new df0.l() { // from class: ie0.t0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78247a.L(b11, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: ie0.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g1.M((ne0.a) obj);
            }
        }).t0(Boolean.FALSE);
    }

    private ze0.q<Boolean> W(final byte b11) {
        return this.f78170g.W0(1L).P(new df0.l() { // from class: ie0.v0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78251a.N(b11, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: ie0.w0
            @Override // df0.l
            public final Object apply(Object obj) {
                return g1.O((ne0.b) obj);
            }
        }).t0(Boolean.FALSE);
    }

    private void Y() {
        if (this.f78165b != null) {
            int i11 = a.f78175b[this.f78164a.ordinal()];
            if (i11 == 1) {
                this.f78165b.b(this);
            } else if (i11 == 2) {
                this.f78165b.c(this);
            } else {
                if (i11 != 3) {
                    return;
                }
                this.f78165b.a(this.f78171h, this);
            }
        }
    }

    public EnumTMPClientStatus B() {
        return this.f78164a;
    }

    public ze0.q<Boolean> C() {
        return U((byte) 4).A(new x0(this)).H(new df0.g() { // from class: ie0.f1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78162a.K((io.reactivex.disposables.b) obj);
            }
        });
    }

    protected void R() {
        int value = this.f78164a.getValue();
        EnumTMPClientStatus enumTMPClientStatus = EnumTMPClientStatus.TMPCLIENT_STATUS_CONNECTED;
        if (value >= enumTMPClientStatus.getValue()) {
            return;
        }
        this.f78164a = enumTMPClientStatus;
        Y();
        this.f78170g.onNext(Boolean.TRUE);
    }

    protected void S() {
        int value = this.f78164a.getValue();
        EnumTMPClientStatus enumTMPClientStatus = EnumTMPClientStatus.TMPCLIENT_STATUS_CONNECTING;
        if (value >= enumTMPClientStatus.getValue()) {
            return;
        }
        this.f78164a = enumTMPClientStatus;
        Y();
    }

    protected void T(ne0.b bVar) {
        int value = this.f78164a.getValue();
        EnumTMPClientStatus enumTMPClientStatus = EnumTMPClientStatus.TMPCLIENT_STATUS_DISCONNECTED;
        if (value >= enumTMPClientStatus.getValue()) {
            return;
        }
        this.f78164a = enumTMPClientStatus;
        this.f78171h = bVar;
        Y();
        io.reactivex.subjects.c<Boolean> cVar = this.f78170g;
        if (cVar != null && !cVar.u1() && !this.f78170g.t1()) {
            this.f78170g.onError(new TPGeneralNetworkException(bVar.a(), bVar.b()));
        }
        x();
    }

    public ze0.q<je0.e> X(final je0.d dVar) {
        return this.f78164a == EnumTMPClientStatus.TMPCLIENT_STATUS_DISCONNECTED ? ze0.q.h0(new je0.e(this.f78171h.a(), this.f78171h.b())) : this.f78166c == null ? ze0.q.h0(new je0.e(-1009)) : this.f78170g.W0(1L).P(new df0.l() { // from class: ie0.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78242a.P(dVar, (Boolean) obj);
            }
        }).A(new x0(this)).H(new df0.g() { // from class: ie0.y0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78261a.Q((io.reactivex.disposables.b) obj);
            }
        });
    }

    public void Z(h1 h1Var) {
        this.f78165b = h1Var;
    }

    @Override // ie0.r.b
    public void b(ne0.b bVar, r rVar) {
        T(bVar);
    }

    @Override // ie0.e2.c
    public void d(ne0.b bVar, e2 e2Var) {
        T(bVar);
    }

    @Override // ie0.o.b
    public void i(ne0.b bVar, o oVar) {
        T(bVar);
    }

    public void x() {
        this.f78165b = null;
        this.f78170g = null;
        r rVar = this.f78167d;
        if (rVar != null) {
            rVar.i();
            this.f78167d = null;
        }
        e2 e2Var = this.f78169f;
        if (e2Var != null) {
            e2Var.E();
            this.f78169f = null;
        }
        o oVar = this.f78166c;
        if (oVar != null) {
            oVar.c();
            this.f78166c = null;
        }
    }

    public void y() {
        io.reactivex.subjects.c<Boolean> cVar = this.f78170g;
        if (cVar != null && !cVar.u1() && !this.f78170g.t1()) {
            this.f78170g.onError(new TPGeneralNetworkException(-1013));
        }
        T(new ne0.b(-1013));
        x();
    }

    public ze0.q<ne0.b> z() {
        if (EnumTMPClientStatus.TMPCLIENT_STATUS_DISCONNECTED == this.f78164a) {
            throw new RuntimeException("TMPClient can't be recycled!");
        }
        le0.c cVar = this.f78168e;
        if (cVar == null) {
            ne0.b bVar = new ne0.b(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
            T(bVar);
            return ze0.q.h0(bVar);
        }
        if (cVar.e() == null) {
            ne0.b bVar2 = new ne0.b(-1007);
            T(bVar2);
            return ze0.q.h0(bVar2);
        }
        ne0.b bVarF = this.f78168e.f();
        if (bVarF.a() == 0) {
            return this.f78167d.j().P(new df0.l() { // from class: ie0.z0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f78263a.E((ne0.b) obj);
                }
            }).P(new df0.l() { // from class: ie0.a1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f78127a.F((ne0.b) obj);
                }
            }).G(new df0.g() { // from class: ie0.b1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78130a.G((ne0.b) obj);
                }
            }).E(new df0.g() { // from class: ie0.c1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78134a.H((Throwable) obj);
                }
            }).H(new df0.g() { // from class: ie0.d1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78138a.I((io.reactivex.disposables.b) obj);
                }
            });
        }
        T(bVarF);
        return ze0.q.h0(bVarF);
    }

    @Override // ie0.r.b
    public void a(r rVar) {
    }

    @Override // ie0.r.b
    public void c(r rVar) {
    }

    @Override // ie0.e2.c
    public void e(e2 e2Var) {
    }

    @Override // ie0.e2.c
    public void f(e2 e2Var) {
    }

    @Override // ie0.o.b
    public void g(o oVar) {
    }

    @Override // ie0.o.b
    public void h(o oVar) {
    }
}
