package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.n<? super T> f79042c;

    /* JADX INFO: compiled from: FlowableFilter.java */
    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.n<? super T> f79043f;

        a(gf0.a<? super T> aVar, df0.n<? super T> nVar) {
            super(aVar);
            this.f79043f = nVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // gf0.a
        public boolean a(T t11) {
            if (this.f79472d) {
                return false;
            }
            if (this.f79473e != 0) {
                return this.f79469a.a(null);
            }
            try {
                return this.f79043f.test(t11) && this.f79469a.a((Object) t11);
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
            gf0.f<T> fVar = this.f79471c;
            df0.n<? super T> nVar = this.f79043f;
            while (true) {
                T tPoll = fVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (nVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.f79473e == 2) {
                    fVar.request(1L);
                }
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return e(i11);
        }
    }

    /* JADX INFO: compiled from: FlowableFilter.java */
    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> implements gf0.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.n<? super T> f79044f;

        b(uk0.b<? super T> bVar, df0.n<? super T> nVar) {
            super(bVar);
            this.f79044f = nVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // gf0.a
        public boolean a(T t11) {
            if (this.f79477d) {
                return false;
            }
            if (this.f79478e != 0) {
                this.f79474a.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.f79044f.test(t11);
                if (zTest) {
                    this.f79474a.onNext((Object) t11);
                }
                return zTest;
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
            gf0.f<T> fVar = this.f79476c;
            df0.n<? super T> nVar = this.f79044f;
            while (true) {
                T tPoll = fVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (nVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.f79478e == 2) {
                    fVar.request(1L);
                }
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return e(i11);
        }
    }

    public g(ze0.h<T> hVar, df0.n<? super T> nVar) {
        super(hVar);
        this.f79042c = nVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        if (bVar instanceof gf0.a) {
            this.f79009b.H(new a((gf0.a) bVar, this.f79042c));
        } else {
            this.f79009b.H(new b(bVar, this.f79042c));
        }
    }
}
