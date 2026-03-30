package q4;

import p4.a;
import p4.b;

/* JADX INFO: compiled from: MvpInternalDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
class h<V extends p4.b, P extends p4.a<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e<V, P> f87007a;

    h(e<V, P> eVar) {
        if (eVar == null) {
            throw new NullPointerException("MvpDelegateCallback is null!");
        }
        this.f87007a = eVar;
    }

    private P d() {
        P p11 = (P) this.f87007a.getPresenter();
        if (p11 != null) {
            return p11;
        }
        throw new NullPointerException("Presenter returned from getPresenter() is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    void a() {
        d().D1(this.f87007a.getMvpView());
    }

    void b() {
        p4.a presenter = this.f87007a.getPresenter();
        if (presenter == null) {
            presenter = this.f87007a.i1();
        }
        if (presenter == null) {
            throw new NullPointerException("Presenter is null! Do you return null in createPresenter()?");
        }
        this.f87007a.setPresenter(presenter);
    }

    void c() {
        d().s4(this.f87007a.ug());
    }
}
