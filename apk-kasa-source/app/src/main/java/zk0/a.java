package zk0;

import io.reactivex.exceptions.CompositeException;
import retrofit2.adapter.rxjava2.HttpException;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: BodyObservable.java */
/* JADX INFO: loaded from: classes8.dex */
final class a<T> extends q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q<v<T>> f93905a;

    /* JADX INFO: renamed from: zk0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BodyObservable.java */
    private static class C0828a<R> implements ze0.v<v<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ze0.v<? super R> f93906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f93907b;

        C0828a(ze0.v<? super R> vVar) {
            this.f93906a = vVar;
        }

        @Override // ze0.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(v<R> vVar) {
            if (vVar.f()) {
                this.f93906a.onNext(vVar.a());
                return;
            }
            this.f93907b = true;
            HttpException httpException = new HttpException(vVar);
            try {
                this.f93906a.onError(httpException);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(new CompositeException(httpException, th2));
            }
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f93907b) {
                return;
            }
            this.f93906a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (!this.f93907b) {
                this.f93906a.onError(th2);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th2);
            if0.a.r(assertionError);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f93906a.onSubscribe(bVar);
        }
    }

    a(q<v<T>> qVar) {
        this.f93905a = qVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f93905a.subscribe(new C0828a(vVar));
    }
}
