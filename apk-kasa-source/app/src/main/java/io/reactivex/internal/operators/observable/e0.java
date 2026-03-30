package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableSingleSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e0<T> extends ze0.x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<? extends T> f79240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f79241b;

    /* JADX INFO: compiled from: ObservableSingleSingle.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.z<? super T> f79242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f79243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f79245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f79246e;

        a(ze0.z<? super T> zVar, T t11) {
            this.f79242a = zVar;
            this.f79243b = t11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79244c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79244c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79246e) {
                return;
            }
            this.f79246e = true;
            T t11 = this.f79245d;
            this.f79245d = null;
            if (t11 == null) {
                t11 = this.f79243b;
            }
            if (t11 != null) {
                this.f79242a.onSuccess(t11);
            } else {
                this.f79242a.onError(new NoSuchElementException());
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79246e) {
                if0.a.r(th2);
            } else {
                this.f79246e = true;
                this.f79242a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79246e) {
                return;
            }
            if (this.f79245d == null) {
                this.f79245d = t11;
                return;
            }
            this.f79246e = true;
            this.f79244c.dispose();
            this.f79242a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79244c, bVar)) {
                this.f79244c = bVar;
                this.f79242a.onSubscribe(this);
            }
        }
    }

    public e0(ze0.t<? extends T> tVar, T t11) {
        this.f79240a = tVar;
        this.f79241b = t11;
    }

    @Override // ze0.x
    public void n(ze0.z<? super T> zVar) {
        this.f79240a.subscribe(new a(zVar, this.f79241b));
    }
}
