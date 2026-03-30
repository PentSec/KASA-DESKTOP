package q4;

import p4.a;
import p4.b;

/* JADX INFO: compiled from: ViewGroupMvpDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class j<V extends p4.b, P extends p4.a<V>> implements i<V, P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e<V, P> f87008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h<V, P> f87009b;

    public j(e<V, P> eVar) {
        if (eVar == null) {
            throw new NullPointerException("MvpDelegateCallback is null!");
        }
        this.f87008a = eVar;
    }

    protected h<V, P> a() {
        if (this.f87009b == null) {
            this.f87009b = new h<>(this.f87008a);
        }
        return this.f87009b;
    }

    @Override // q4.i
    public void onAttachedToWindow() {
        a().b();
        a().a();
    }

    @Override // q4.i
    public void onDetachedFromWindow() {
        a().c();
    }
}
