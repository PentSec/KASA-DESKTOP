package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T, K> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super T, K> f79267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.d<? super K, ? super K> f79268c;

    /* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
    static final class a<T, K> extends io.reactivex.internal.observers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.l<? super T, K> f79269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final df0.d<? super K, ? super K> f79270g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        K f79271i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f79272k;

        a(ze0.v<? super T> vVar, df0.l<? super T, K> lVar, df0.d<? super K, ? super K> dVar) {
            super(vVar);
            this.f79269f = lVar;
            this.f79270g = dVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f78885d) {
                return;
            }
            if (this.f78886e != 0) {
                this.f78882a.onNext((Object) t11);
                return;
            }
            try {
                K kApply = this.f79269f.apply(t11);
                if (this.f79272k) {
                    boolean zTest = this.f79270g.test(this.f79271i, kApply);
                    this.f79271i = kApply;
                    if (zTest) {
                        return;
                    }
                } else {
                    this.f79272k = true;
                    this.f79271i = kApply;
                }
                this.f78882a.onNext((Object) t11);
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // gf0.i
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f78884c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f79269f.apply(tPoll);
                if (!this.f79272k) {
                    this.f79272k = true;
                    this.f79271i = kApply;
                    return tPoll;
                }
                if (!this.f79270g.test(this.f79271i, kApply)) {
                    this.f79271i = kApply;
                    return tPoll;
                }
                this.f79271i = kApply;
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return d(i11);
        }
    }

    public h(ze0.t<T> tVar, df0.l<? super T, K> lVar, df0.d<? super K, ? super K> dVar) {
        super(tVar);
        this.f79267b = lVar;
        this.f79268c = dVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79267b, this.f79268c));
    }
}
