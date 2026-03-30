package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableDistinctUntilChanged.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T, K> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.l<? super T, K> f79010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final df0.d<? super K, ? super K> f79011d;

    /* JADX INFO: compiled from: FlowableDistinctUntilChanged.java */
    static final class a<T, K> extends io.reactivex.internal.subscribers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.l<? super T, K> f79012f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final df0.d<? super K, ? super K> f79013g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        K f79014i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f79015k;

        a(gf0.a<? super T> aVar, df0.l<? super T, K> lVar, df0.d<? super K, ? super K> dVar) {
            super(aVar);
            this.f79012f = lVar;
            this.f79013g = dVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // gf0.a
        public boolean a(T t11) {
            if (this.f79472d) {
                return false;
            }
            if (this.f79473e != 0) {
                return this.f79469a.a((Object) t11);
            }
            try {
                K kApply = this.f79012f.apply(t11);
                if (this.f79015k) {
                    boolean zTest = this.f79013g.test(this.f79014i, kApply);
                    this.f79014i = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.f79015k = true;
                    this.f79014i = kApply;
                }
                this.f79469a.onNext((Object) t11);
                return true;
            } catch (Throwable th2) {
                d(th2);
                return true;
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (a(t11)) {
                return;
            }
            this.f79470b.request(1L);
        }

        @Override // gf0.i
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f79471c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f79012f.apply(tPoll);
                if (!this.f79015k) {
                    this.f79015k = true;
                    this.f79014i = kApply;
                    return tPoll;
                }
                if (!this.f79013g.test(this.f79014i, kApply)) {
                    this.f79014i = kApply;
                    return tPoll;
                }
                this.f79014i = kApply;
                if (this.f79473e != 1) {
                    this.f79470b.request(1L);
                }
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return e(i11);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlowableDistinctUntilChanged.java */
    static final class C0544b<T, K> extends io.reactivex.internal.subscribers.b<T, T> implements gf0.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.l<? super T, K> f79016f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final df0.d<? super K, ? super K> f79017g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        K f79018i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f79019k;

        C0544b(uk0.b<? super T> bVar, df0.l<? super T, K> lVar, df0.d<? super K, ? super K> dVar) {
            super(bVar);
            this.f79016f = lVar;
            this.f79017g = dVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // gf0.a
        public boolean a(T t11) {
            if (this.f79477d) {
                return false;
            }
            if (this.f79478e != 0) {
                this.f79474a.onNext((Object) t11);
                return true;
            }
            try {
                K kApply = this.f79016f.apply(t11);
                if (this.f79019k) {
                    boolean zTest = this.f79017g.test(this.f79018i, kApply);
                    this.f79018i = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.f79019k = true;
                    this.f79018i = kApply;
                }
                this.f79474a.onNext((Object) t11);
                return true;
            } catch (Throwable th2) {
                d(th2);
                return true;
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (a(t11)) {
                return;
            }
            this.f79475b.request(1L);
        }

        @Override // gf0.i
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f79476c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f79016f.apply(tPoll);
                if (!this.f79019k) {
                    this.f79019k = true;
                    this.f79018i = kApply;
                    return tPoll;
                }
                if (!this.f79017g.test(this.f79018i, kApply)) {
                    this.f79018i = kApply;
                    return tPoll;
                }
                this.f79018i = kApply;
                if (this.f79478e != 1) {
                    this.f79475b.request(1L);
                }
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return e(i11);
        }
    }

    public b(ze0.h<T> hVar, df0.l<? super T, K> lVar, df0.d<? super K, ? super K> dVar) {
        super(hVar);
        this.f79010c = lVar;
        this.f79011d = dVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        if (bVar instanceof gf0.a) {
            this.f79009b.H(new a((gf0.a) bVar, this.f79010c, this.f79011d));
        } else {
            this.f79009b.H(new C0544b(bVar, this.f79010c, this.f79011d));
        }
    }
}
