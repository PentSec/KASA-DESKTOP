package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableFromUnsafeSource.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u<T> extends ze0.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<T> f79350a;

    public u(ze0.t<T> tVar) {
        this.f79350a = tVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f79350a.subscribe(vVar);
    }
}
