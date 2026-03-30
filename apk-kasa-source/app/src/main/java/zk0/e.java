package zk0;

import io.reactivex.exceptions.CompositeException;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: ResultObservable.java */
/* JADX INFO: loaded from: classes8.dex */
final class e<T> extends q<d<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q<v<T>> f93918a;

    /* JADX INFO: compiled from: ResultObservable.java */
    private static class a<R> implements ze0.v<v<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ze0.v<? super d<R>> f93919a;

        a(ze0.v<? super d<R>> vVar) {
            this.f93919a = vVar;
        }

        @Override // ze0.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(v<R> vVar) {
            this.f93919a.onNext(d.b(vVar));
        }

        @Override // ze0.v
        public void onComplete() {
            this.f93919a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            try {
                this.f93919a.onNext(d.a(th2));
                this.f93919a.onComplete();
            } catch (Throwable th3) {
                try {
                    this.f93919a.onError(th3);
                } catch (Throwable th4) {
                    io.reactivex.exceptions.a.b(th4);
                    if0.a.r(new CompositeException(th3, th4));
                }
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f93919a.onSubscribe(bVar);
        }
    }

    e(q<v<T>> qVar) {
        this.f93918a = qVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super d<T>> vVar) {
        this.f93918a.subscribe(new a(vVar));
    }
}
