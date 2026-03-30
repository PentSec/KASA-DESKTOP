package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: ObservableTake.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79273b;

    /* JADX INFO: compiled from: ObservableTake.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f79275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f79277d;

        a(ze0.v<? super T> vVar, long j11) {
            this.f79274a = vVar;
            this.f79277d = j11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79276c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79276c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79275b) {
                return;
            }
            this.f79275b = true;
            this.f79276c.dispose();
            this.f79274a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79275b) {
                if0.a.r(th2);
                return;
            }
            this.f79275b = true;
            this.f79276c.dispose();
            this.f79274a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79275b) {
                return;
            }
            long j11 = this.f79277d;
            long j12 = j11 - 1;
            this.f79277d = j12;
            if (j11 > 0) {
                boolean z11 = j12 == 0;
                this.f79274a.onNext(t11);
                if (z11) {
                    onComplete();
                }
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79276c, bVar)) {
                this.f79276c = bVar;
                if (this.f79277d != 0) {
                    this.f79274a.onSubscribe(this);
                    return;
                }
                this.f79275b = true;
                bVar.dispose();
                EmptyDisposable.complete(this.f79274a);
            }
        }
    }

    public h0(ze0.t<T> tVar, long j11) {
        super(tVar);
        this.f79273b = j11;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79273b));
    }
}
