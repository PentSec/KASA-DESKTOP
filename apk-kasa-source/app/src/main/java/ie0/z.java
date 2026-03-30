package ie0;

import com.tplink.tmp.enumerate.EnumTMPBusinessLayerStatus;
import com.tplink.tmp.exception.TPGeneralNetworkException;

/* JADX INFO: compiled from: TMPAppV1BusinessLayer.java */
/* JADX INFO: loaded from: classes4.dex */
public class z extends o {
    public z(e2 e2Var) {
        super((byte) 1, (byte) 1, e2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException)) {
            m(new ne0.b(-1, th2.toString()));
        } else {
            TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
            m(new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t B(Boolean bool) throws Exception {
        return this.f78221f.W0(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t C(je0.d dVar, Boolean bool) throws Exception {
        return q(new ke0.d(new ke0.a((byte) 1, (byte) 1, dVar.a(), (byte) 0), dVar.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ je0.e D(ne0.a aVar) throws Exception {
        return new je0.e(aVar.a(), aVar.b(), aVar.a() == 0 ? ((ke0.d) aVar.e()).b() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.a E(ne0.a aVar) throws Exception {
        if (aVar.a() != 0) {
            return new ne0.a(aVar.a());
        }
        ke0.d dVar = (ke0.d) aVar.e();
        ne0.a aVar2 = new ne0.a(aVar.a(), aVar.b());
        if (dVar.b() == null || dVar.b().length < 6) {
            aVar2.c(-1217);
            aVar2.d(je0.c.f79985g.get(-1217));
            return aVar2;
        }
        ke0.a aVar3 = new ke0.a(dVar.a(), dVar.b());
        ne0.b bVarA = je0.b.a(aVar3.d());
        if (bVarA.a() != 0) {
            return new ne0.a(bVarA.a());
        }
        ke0.d dVar2 = new ke0.d(aVar3, null);
        if (dVar.b().length > 6) {
            int length = dVar.b().length - 6;
            byte[] bArr = new byte[length];
            System.arraycopy(dVar.b(), 6, bArr, 0, length);
            dVar2.e(bArr);
        }
        aVar2.f(dVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(io.reactivex.disposables.b bVar) throws Exception {
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            k();
        } else {
            m(bVar);
        }
    }

    @Override // ie0.o
    public ze0.q<ne0.b> g() {
        if (this.f78219d != EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED) {
            return ze0.q.h0(new ne0.b()).H(new df0.g() { // from class: ie0.v
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78250a.y((io.reactivex.disposables.b) obj);
                }
            }).G(new df0.g() { // from class: ie0.w
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78255a.z((ne0.b) obj);
                }
            }).E(new df0.g() { // from class: ie0.x
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78257a.A((Throwable) obj);
                }
            });
        }
        throw new RuntimeException("BusinessLayer can't be recycled!");
    }

    @Override // ie0.o
    public ze0.q<je0.e> n(final je0.d dVar) {
        return this.f78219d == EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED ? ze0.q.h0(new je0.e(this.f78222g.a(), this.f78222g.b())) : this.f78220e.W0(1L).P(new df0.l() { // from class: ie0.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78241a.B((Boolean) obj);
            }
        }).P(new df0.l() { // from class: ie0.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78245a.C(dVar, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: ie0.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return z.D((ne0.a) obj);
            }
        }).R0(jf0.a.c());
    }

    @Override // ie0.o
    public ze0.q<ne0.a<ke0.d>> q(ke0.d dVar) {
        return super.q(dVar).i0(new df0.l() { // from class: ie0.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return z.E((ne0.a) obj);
            }
        });
    }
}
