package zk0;

import io.reactivex.exceptions.CompositeException;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: CallExecuteObservable.java */
/* JADX INFO: loaded from: classes8.dex */
final class c<T> extends q<v<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final retrofit2.b<T> f93913a;

    /* JADX INFO: compiled from: CallExecuteObservable.java */
    private static final class a implements io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.b<?> f93914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f93915b;

        a(retrofit2.b<?> bVar) {
            this.f93914a = bVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f93915b = true;
            this.f93914a.cancel();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f93915b;
        }
    }

    c(retrofit2.b<T> bVar) {
        this.f93913a = bVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super v<T>> vVar) {
        boolean z11;
        retrofit2.b<T> bVarClone = this.f93913a.clone();
        a aVar = new a(bVarClone);
        vVar.onSubscribe(aVar);
        if (aVar.isDisposed()) {
            return;
        }
        try {
            v<T> vVarExecute = bVarClone.execute();
            if (!aVar.isDisposed()) {
                vVar.onNext(vVarExecute);
            }
            if (aVar.isDisposed()) {
                return;
            }
            try {
                vVar.onComplete();
            } catch (Throwable th2) {
                th = th2;
                z11 = true;
                io.reactivex.exceptions.a.b(th);
                if (z11) {
                    if0.a.r(th);
                    return;
                }
                if (aVar.isDisposed()) {
                    return;
                }
                try {
                    vVar.onError(th);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    if0.a.r(new CompositeException(th, th3));
                }
            }
        } catch (Throwable th4) {
            th = th4;
            z11 = false;
        }
    }
}
