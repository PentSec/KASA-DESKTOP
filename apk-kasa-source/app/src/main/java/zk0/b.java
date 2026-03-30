package zk0;

import io.reactivex.exceptions.CompositeException;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: CallEnqueueObservable.java */
/* JADX INFO: loaded from: classes8.dex */
final class b<T> extends q<v<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final retrofit2.b<T> f93908a;

    /* JADX INFO: compiled from: CallEnqueueObservable.java */
    private static final class a<T> implements io.reactivex.disposables.b, retrofit2.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.b<?> f93909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ze0.v<? super v<T>> f93910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f93911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f93912d = false;

        a(retrofit2.b<?> bVar, ze0.v<? super v<T>> vVar) {
            this.f93909a = bVar;
            this.f93910b = vVar;
        }

        @Override // retrofit2.d
        public void a(retrofit2.b<T> bVar, Throwable th2) {
            if (bVar.isCanceled()) {
                return;
            }
            try {
                this.f93910b.onError(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                if0.a.r(new CompositeException(th2, th3));
            }
        }

        @Override // retrofit2.d
        public void b(retrofit2.b<T> bVar, v<T> vVar) {
            if (this.f93911c) {
                return;
            }
            try {
                this.f93910b.onNext(vVar);
                if (this.f93911c) {
                    return;
                }
                this.f93912d = true;
                this.f93910b.onComplete();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if (this.f93912d) {
                    if0.a.r(th2);
                    return;
                }
                if (this.f93911c) {
                    return;
                }
                try {
                    this.f93910b.onError(th2);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    if0.a.r(new CompositeException(th2, th3));
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f93911c = true;
            this.f93909a.cancel();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f93911c;
        }
    }

    b(retrofit2.b<T> bVar) {
        this.f93908a = bVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super v<T>> vVar) {
        retrofit2.b<T> bVarClone = this.f93908a.clone();
        a aVar = new a(bVarClone, vVar);
        vVar.onSubscribe(aVar);
        if (aVar.isDisposed()) {
            return;
        }
        bVarClone.i(aVar);
    }
}
