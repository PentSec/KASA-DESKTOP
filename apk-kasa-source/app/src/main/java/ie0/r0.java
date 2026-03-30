package ie0;

import com.tplink.tmp.enumerate.EnumTMPBusinessLayerStatus;
import com.tplink.tmp.exception.TPGeneralNetworkException;

/* JADX INFO: compiled from: TMPAppV3BusinessLayer.java */
/* JADX INFO: loaded from: classes4.dex */
public class r0 extends o {
    public r0(e2 e2Var) {
        super((byte) 1, (byte) 3, e2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t A(Boolean bool) throws Exception {
        return this.f78221f.W0(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t B(je0.d dVar, Boolean bool) throws Exception {
        ke0.d dVar2 = new ke0.d(new ke0.c((byte) 1, (byte) 3), null);
        dVar2.e(dVar.b());
        return q(dVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ je0.e C(ne0.a aVar) throws Exception {
        return new je0.e(aVar.a(), aVar.b(), aVar.a() == 0 ? ((ke0.d) aVar.e()).b() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(io.reactivex.disposables.b bVar) throws Exception {
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            k();
        } else {
            m(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException)) {
            m(new ne0.b(-1, th2.toString()));
        } else {
            TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
            m(new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg()));
        }
    }

    @Override // ie0.o
    ze0.q<ne0.b> g() {
        if (this.f78219d != EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED) {
            return ze0.q.h0(new ne0.b()).H(new df0.g() { // from class: ie0.l0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78206a.x((io.reactivex.disposables.b) obj);
                }
            }).G(new df0.g() { // from class: ie0.m0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78210a.y((ne0.b) obj);
                }
            }).E(new df0.g() { // from class: ie0.n0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f78214a.z((Throwable) obj);
                }
            });
        }
        throw new RuntimeException("BusinessLayer can't be recycled!");
    }

    @Override // ie0.o
    ze0.q<je0.e> n(final je0.d dVar) {
        return this.f78219d == EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED ? ze0.q.h0(new je0.e(this.f78222g.a(), this.f78222g.b())) : this.f78220e.W0(1L).P(new df0.l() { // from class: ie0.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78225a.A((Boolean) obj);
            }
        }).P(new df0.l() { // from class: ie0.p0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78229a.B(dVar, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: ie0.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return r0.C((ne0.a) obj);
            }
        }).R0(jf0.a.c());
    }
}
