package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends ze0.h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final uk0.a<? extends T> f79048b;

    public i(uk0.a<? extends T> aVar) {
        this.f79048b = aVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79048b.subscribe(bVar);
    }
}
