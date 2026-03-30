package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableAnySingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends ze0.x<Boolean> implements gf0.c<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<T> f79199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.n<? super T> f79200b;

    /* JADX INFO: compiled from: ObservableAnySingle.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.z<? super Boolean> f79201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.n<? super T> f79202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79204d;

        a(ze0.z<? super Boolean> zVar, df0.n<? super T> nVar) {
            this.f79201a = zVar;
            this.f79202b = nVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79203c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79203c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79204d) {
                return;
            }
            this.f79204d = true;
            this.f79201a.onSuccess(Boolean.FALSE);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79204d) {
                if0.a.r(th2);
            } else {
                this.f79204d = true;
                this.f79201a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79204d) {
                return;
            }
            try {
                if (this.f79202b.test(t11)) {
                    this.f79204d = true;
                    this.f79203c.dispose();
                    this.f79201a.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79203c.dispose();
                onError(th2);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79203c, bVar)) {
                this.f79203c = bVar;
                this.f79201a.onSubscribe(this);
            }
        }
    }

    public c(ze0.t<T> tVar, df0.n<? super T> nVar) {
        this.f79199a = tVar;
        this.f79200b = nVar;
    }

    @Override // gf0.c
    public ze0.q<Boolean> b() {
        return if0.a.n(new b(this.f79199a, this.f79200b));
    }

    @Override // ze0.x
    protected void n(ze0.z<? super Boolean> zVar) {
        this.f79199a.subscribe(new a(zVar, this.f79200b));
    }
}
