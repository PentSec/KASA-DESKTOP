package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableGroupBy.java */
/* JADX INFO: loaded from: classes7.dex */
final class j<K, T> extends cf0.a<K, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final FlowableGroupBy$State<T, K> f79049c;

    protected j(K k11, FlowableGroupBy$State<T, K> flowableGroupBy$State) {
        super(k11);
        this.f79049c = flowableGroupBy$State;
    }

    public static <T, K> j<K, T> N(K k11, int i11, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, boolean z11) {
        return new j<>(k11, new FlowableGroupBy$State(i11, flowableGroupBy$GroupBySubscriber, k11, z11));
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79049c.subscribe(bVar);
    }

    public void onComplete() {
        this.f79049c.onComplete();
    }

    public void onError(Throwable th2) {
        this.f79049c.onError(th2);
    }

    public void onNext(T t11) {
        this.f79049c.onNext(t11);
    }
}
