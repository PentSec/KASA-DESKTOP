package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableDistinct.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T, K> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super T, K> f79258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<? extends Collection<? super K>> f79259c;

    /* JADX INFO: compiled from: ObservableDistinct.java */
    static final class a<T, K> extends io.reactivex.internal.observers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Collection<? super K> f79260f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final df0.l<? super T, K> f79261g;

        a(ze0.v<? super T> vVar, df0.l<? super T, K> lVar, Collection<? super K> collection) {
            super(vVar);
            this.f79261g = lVar;
            this.f79260f = collection;
        }

        @Override // io.reactivex.internal.observers.a, gf0.i
        public void clear() {
            this.f79260f.clear();
            super.clear();
        }

        @Override // io.reactivex.internal.observers.a, ze0.v
        public void onComplete() {
            if (this.f78885d) {
                return;
            }
            this.f78885d = true;
            this.f79260f.clear();
            this.f78882a.onComplete();
        }

        @Override // io.reactivex.internal.observers.a, ze0.v
        public void onError(Throwable th2) {
            if (this.f78885d) {
                if0.a.r(th2);
                return;
            }
            this.f78885d = true;
            this.f79260f.clear();
            this.f78882a.onError(th2);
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
                if (this.f79260f.add(ff0.a.e(this.f79261g.apply(t11), "The keySelector returned a null key"))) {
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
            } while (!this.f79260f.add((Object) ff0.a.e(this.f79261g.apply(tPoll), "The keySelector returned a null key")));
            return tPoll;
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return d(i11);
        }
    }

    public g(ze0.t<T> tVar, df0.l<? super T, K> lVar, Callable<? extends Collection<? super K>> callable) {
        super(tVar);
        this.f79258b = lVar;
        this.f79259c = callable;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        try {
            this.f79181a.subscribe(new a(vVar, this.f79258b, (Collection) ff0.a.e(this.f79259c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, vVar);
        }
    }
}
