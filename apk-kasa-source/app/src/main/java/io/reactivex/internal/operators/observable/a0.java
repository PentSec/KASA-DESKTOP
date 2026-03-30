package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: ObservableOnErrorNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super Throwable, ? extends ze0.t<? extends T>> f79182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f79183c;

    /* JADX INFO: compiled from: ObservableOnErrorNext.java */
    static final class a<T> implements ze0.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.l<? super Throwable, ? extends ze0.t<? extends T>> f79185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f79186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final SequentialDisposable f79187d = new SequentialDisposable();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f79188e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f79189f;

        a(ze0.v<? super T> vVar, df0.l<? super Throwable, ? extends ze0.t<? extends T>> lVar, boolean z11) {
            this.f79184a = vVar;
            this.f79185b = lVar;
            this.f79186c = z11;
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79189f) {
                return;
            }
            this.f79189f = true;
            this.f79188e = true;
            this.f79184a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79188e) {
                if (this.f79189f) {
                    if0.a.r(th2);
                    return;
                } else {
                    this.f79184a.onError(th2);
                    return;
                }
            }
            this.f79188e = true;
            if (this.f79186c && !(th2 instanceof Exception)) {
                this.f79184a.onError(th2);
                return;
            }
            try {
                ze0.t<? extends T> tVarApply = this.f79185b.apply(th2);
                if (tVarApply != null) {
                    tVarApply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th2);
                this.f79184a.onError(nullPointerException);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f79184a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79189f) {
                return;
            }
            this.f79184a.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79187d.replace(bVar);
        }
    }

    public a0(ze0.t<T> tVar, df0.l<? super Throwable, ? extends ze0.t<? extends T>> lVar, boolean z11) {
        super(tVar);
        this.f79182b = lVar;
        this.f79183c = z11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        a aVar = new a(vVar, this.f79182b, this.f79183c);
        vVar.onSubscribe(aVar.f79187d);
        this.f79181a.subscribe(aVar);
    }
}
