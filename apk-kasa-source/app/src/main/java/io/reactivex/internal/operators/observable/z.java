package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z<T, U> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super T, ? extends U> f79358b;

    /* JADX INFO: compiled from: ObservableMap.java */
    static final class a<T, U> extends io.reactivex.internal.observers.a<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.l<? super T, ? extends U> f79359f;

        a(ze0.v<? super U> vVar, df0.l<? super T, ? extends U> lVar) {
            super(vVar);
            this.f79359f = lVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f78885d) {
                return;
            }
            if (this.f78886e != 0) {
                this.f78882a.onNext(null);
                return;
            }
            try {
                this.f78882a.onNext((Object) ff0.a.e(this.f79359f.apply(t11), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // gf0.i
        public U poll() throws Exception {
            T tPoll = this.f78884c.poll();
            if (tPoll != null) {
                return (U) ff0.a.e(this.f79359f.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return d(i11);
        }
    }

    public z(ze0.t<T> tVar, df0.l<? super T, ? extends U> lVar) {
        super(tVar);
        this.f79358b = lVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super U> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79358b));
    }
}
