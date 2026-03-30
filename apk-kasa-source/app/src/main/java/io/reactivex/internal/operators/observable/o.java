package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.n<? super T> f79327b;

    /* JADX INFO: compiled from: ObservableFilter.java */
    static final class a<T> extends io.reactivex.internal.observers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.n<? super T> f79328f;

        a(ze0.v<? super T> vVar, df0.n<? super T> nVar) {
            super(vVar);
            this.f79328f = nVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f78886e != 0) {
                this.f78882a.onNext(null);
                return;
            }
            try {
                if (this.f79328f.test(t11)) {
                    this.f78882a.onNext((Object) t11);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // gf0.i
        public T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.f78884c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f79328f.test(tPoll));
            return tPoll;
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return d(i11);
        }
    }

    public o(ze0.t<T> tVar, df0.n<? super T> nVar) {
        super(tVar);
        this.f79327b = nVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79327b));
    }
}
