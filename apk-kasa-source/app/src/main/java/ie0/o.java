package ie0;

import com.tplink.tmp.enumerate.EnumTMPBusinessLayerStatus;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import ie0.e2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TMPAbstractBusinessLayer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o implements e2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f78216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f78217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e2 f78218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected EnumTMPBusinessLayerStatus f78219d = EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_IDLE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected io.reactivex.subjects.c<Boolean> f78220e = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected io.reactivex.subjects.c<Boolean> f78221f = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ne0.b f78222g = new ne0.b(-1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<b> f78223h = new ArrayList();

    /* JADX INFO: compiled from: TMPAbstractBusinessLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f78224a;

        static {
            int[] iArr = new int[EnumTMPBusinessLayerStatus.values().length];
            f78224a = iArr;
            try {
                iArr[EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78224a[EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78224a[EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: TMPAbstractBusinessLayer.java */
    public interface b {
        void g(o oVar);

        void h(o oVar);

        void i(ne0.b bVar, o oVar);
    }

    public o(byte b11, byte b12, e2 e2Var) {
        this.f78216a = b11;
        this.f78217b = b12;
        this.f78218c = e2Var;
        e2Var.b0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t h(ke0.d dVar, Boolean bool) throws Exception {
        return this.f78218c.m0(new ke0.g(null, dVar.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ne0.a i(ne0.a aVar) throws Exception {
        if (aVar.a() != 0) {
            return new ne0.a(aVar.a());
        }
        ke0.g gVar = (ke0.g) aVar.e();
        ne0.a aVar2 = new ne0.a(aVar.a(), aVar.b());
        if (gVar.a() == null || gVar.a().length < 2) {
            aVar2.c(-1214);
            aVar2.d(je0.c.f79985g.get(-1214));
            return aVar2;
        }
        ke0.c cVar = new ke0.c(gVar.a());
        if (this.f78216a != cVar.a()) {
            aVar2.c(-1212);
            aVar2.d(je0.c.f79985g.get(-1212));
            m(aVar2);
            return aVar2;
        }
        if (this.f78217b != cVar.b()) {
            aVar2.c(-1213);
            aVar2.d(je0.c.f79985g.get(-1213));
            m(aVar2);
            return aVar2;
        }
        ke0.d dVar = new ke0.d(gVar.a());
        if (gVar.a().length > 2) {
            int length = gVar.a().length - 2;
            byte[] bArr = new byte[length];
            System.arraycopy(gVar.a(), 2, bArr, 0, length);
            dVar.e(bArr);
        }
        aVar2.f(dVar);
        return aVar2;
    }

    private void o() {
        synchronized (this.f78223h) {
            Iterator<b> it = this.f78223h.iterator();
            while (it.hasNext()) {
                p(it.next());
            }
        }
    }

    private void p(b bVar) {
        int i11 = a.f78224a[this.f78219d.ordinal()];
        if (i11 == 1) {
            bVar.g(this);
        } else if (i11 == 2) {
            bVar.h(this);
        } else {
            if (i11 != 3) {
                return;
            }
            bVar.i(this.f78222g, this);
        }
    }

    void c() {
        this.f78218c = null;
        this.f78220e = null;
        this.f78221f = null;
        synchronized (this.f78223h) {
            this.f78223h.clear();
        }
    }

    @Override // ie0.e2.c
    public void d(ne0.b bVar, e2 e2Var) {
        io.reactivex.subjects.c<Boolean> cVar = this.f78220e;
        if (cVar != null && !cVar.u1() && !this.f78220e.t1()) {
            this.f78220e.onError(new TPGeneralNetworkException(bVar.a(), bVar.b()));
        }
        this.f78222g = bVar;
        this.f78219d = EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED;
    }

    @Override // ie0.e2.c
    public void f(e2 e2Var) {
        this.f78220e.onNext(Boolean.TRUE);
    }

    abstract ze0.q<ne0.b> g();

    public void j(b bVar) {
        synchronized (this.f78223h) {
            if (!this.f78223h.contains(bVar)) {
                this.f78223h.add(bVar);
            }
        }
        p(bVar);
    }

    protected void k() {
        int value = this.f78219d.getValue();
        EnumTMPBusinessLayerStatus enumTMPBusinessLayerStatus = EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_CONNECTED;
        if (value >= enumTMPBusinessLayerStatus.getValue()) {
            return;
        }
        this.f78219d = enumTMPBusinessLayerStatus;
        o();
        this.f78221f.onNext(Boolean.TRUE);
    }

    protected void l() {
        int value = this.f78219d.getValue();
        EnumTMPBusinessLayerStatus enumTMPBusinessLayerStatus = EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_CONNECTING;
        if (value >= enumTMPBusinessLayerStatus.getValue()) {
            return;
        }
        this.f78219d = enumTMPBusinessLayerStatus;
        o();
    }

    protected void m(ne0.b bVar) {
        int value = this.f78219d.getValue();
        EnumTMPBusinessLayerStatus enumTMPBusinessLayerStatus = EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED;
        if (value >= enumTMPBusinessLayerStatus.getValue()) {
            return;
        }
        this.f78219d = enumTMPBusinessLayerStatus;
        this.f78222g = bVar;
        o();
        io.reactivex.subjects.c<Boolean> cVar = this.f78221f;
        if (cVar == null || cVar.u1() || this.f78221f.t1()) {
            return;
        }
        this.f78221f.onError(new TPGeneralNetworkException(bVar.a(), bVar.b()));
    }

    abstract ze0.q<je0.e> n(je0.d dVar);

    public ze0.q<ne0.a<ke0.d>> q(final ke0.d dVar) {
        if (this.f78219d == EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED) {
            return ze0.q.h0(new ne0.a(this.f78222g.a(), this.f78222g.b()));
        }
        if (this.f78218c == null) {
            return ze0.q.h0(new ne0.a(-1011));
        }
        if (dVar.a() == null) {
            dVar.d(new ke0.c(this.f78216a, this.f78217b));
        }
        return this.f78220e.W0(1L).P(new df0.l() { // from class: ie0.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78208a.h(dVar, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: ie0.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78213a.i((ne0.a) obj);
            }
        });
    }

    @Override // ie0.e2.c
    public void e(e2 e2Var) {
    }
}
