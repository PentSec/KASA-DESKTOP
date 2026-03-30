package q4;

import android.os.Bundle;
import p4.a;
import p4.b;

/* JADX INFO: compiled from: ActivityMvpDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class c<V extends p4.b, P extends p4.a<V>> implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected h<V, P> f87001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b<V, P> f87002b;

    public c(b<V, P> bVar) {
        if (bVar == null) {
            throw new NullPointerException("MvpDelegateCallback is null!");
        }
        this.f87002b = bVar;
    }

    @Override // q4.a
    public Object a() {
        P presenter = this.f87002b.ug() ? this.f87002b.getPresenter() : null;
        Object objMd = this.f87002b.md();
        if (presenter == null && objMd == null) {
            return null;
        }
        return new d(presenter, objMd);
    }

    protected h<V, P> d() {
        if (this.f87001a == null) {
            this.f87001a = new h<>(this.f87002b);
        }
        return this.f87001a;
    }

    @Override // q4.a
    public void onCreate(Bundle bundle) {
        P p11;
        d dVar = (d) this.f87002b.getLastCustomNonConfigurationInstance();
        if (dVar == null || (p11 = dVar.f87003a) == null) {
            d().b();
        } else {
            this.f87002b.setPresenter(p11);
        }
        d().a();
    }

    @Override // q4.a
    public void onDestroy() {
        d().c();
    }

    @Override // q4.a
    public void c() {
    }

    @Override // q4.a
    public void onContentChanged() {
    }

    @Override // q4.a
    public void onPause() {
    }

    @Override // q4.a
    public void onResume() {
    }

    @Override // q4.a
    public void onStart() {
    }

    @Override // q4.a
    public void onStop() {
    }

    @Override // q4.a
    public void b(Bundle bundle) {
    }

    @Override // q4.a
    public void onSaveInstanceState(Bundle bundle) {
    }
}
