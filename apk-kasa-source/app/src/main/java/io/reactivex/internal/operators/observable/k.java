package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableElementAt.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f79300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f79301d;

    /* JADX INFO: compiled from: ObservableElementAt.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f79303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final T f79304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f79305d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.b f79306e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f79307f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f79308g;

        a(ze0.v<? super T> vVar, long j11, T t11, boolean z11) {
            this.f79302a = vVar;
            this.f79303b = j11;
            this.f79304c = t11;
            this.f79305d = z11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79306e.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79306e.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79308g) {
                return;
            }
            this.f79308g = true;
            T t11 = this.f79304c;
            if (t11 == null && this.f79305d) {
                this.f79302a.onError(new NoSuchElementException());
                return;
            }
            if (t11 != null) {
                this.f79302a.onNext(t11);
            }
            this.f79302a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79308g) {
                if0.a.r(th2);
            } else {
                this.f79308g = true;
                this.f79302a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79308g) {
                return;
            }
            long j11 = this.f79307f;
            if (j11 != this.f79303b) {
                this.f79307f = j11 + 1;
                return;
            }
            this.f79308g = true;
            this.f79306e.dispose();
            this.f79302a.onNext(t11);
            this.f79302a.onComplete();
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79306e, bVar)) {
                this.f79306e = bVar;
                this.f79302a.onSubscribe(this);
            }
        }
    }

    public k(ze0.t<T> tVar, long j11, T t11, boolean z11) {
        super(tVar);
        this.f79299b = j11;
        this.f79300c = t11;
        this.f79301d = z11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79299b, this.f79300c, this.f79301d));
    }
}
