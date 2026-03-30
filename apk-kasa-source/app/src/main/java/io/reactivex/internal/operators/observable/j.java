package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDoOnLifecycle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final df0.g<? super io.reactivex.disposables.b> f79292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final df0.a f79293c;

    public j(ze0.q<T> qVar, df0.g<? super io.reactivex.disposables.b> gVar, df0.a aVar) {
        super(qVar);
        this.f79292b = gVar;
        this.f79293c = aVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new io.reactivex.internal.observers.f(vVar, this.f79292b, this.f79293c));
    }
}
