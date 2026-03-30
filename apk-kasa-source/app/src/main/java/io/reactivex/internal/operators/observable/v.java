package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableGroupBy.java */
/* JADX INFO: loaded from: classes7.dex */
final class v<K, T> extends hf0.a<K, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ObservableGroupBy$State<T, K> f79351b;

    protected v(K k11, ObservableGroupBy$State<T, K> observableGroupBy$State) {
        super(k11);
        this.f79351b = observableGroupBy$State;
    }

    public static <T, K> v<K, T> t1(K k11, int i11, ObservableGroupBy$GroupByObserver<?, K, T> observableGroupBy$GroupByObserver, boolean z11) {
        return new v<>(k11, new ObservableGroupBy$State(i11, observableGroupBy$GroupByObserver, k11, z11));
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f79351b.subscribe(vVar);
    }

    public void onComplete() {
        this.f79351b.onComplete();
    }

    public void onError(Throwable th2) {
        this.f79351b.onError(th2);
    }

    public void onNext(T t11) {
        this.f79351b.onNext(t11);
    }
}
