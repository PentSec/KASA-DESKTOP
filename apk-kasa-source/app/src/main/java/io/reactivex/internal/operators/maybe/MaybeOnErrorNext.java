package io.reactivex.internal.operators.maybe;

import df0.l;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.n;
import ze0.o;

/* JADX INFO: loaded from: classes7.dex */
public final class MaybeOnErrorNext<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l<? super Throwable, ? extends o<? extends T>> f79065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f79066c;

    static final class OnErrorNextMaybeObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements n<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 2026620218879969836L;
        final boolean allowFatal;
        final n<? super T> downstream;
        final l<? super Throwable, ? extends o<? extends T>> resumeFunction;

        static final class a<T> implements n<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final n<? super T> f79067a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final AtomicReference<io.reactivex.disposables.b> f79068b;

            a(n<? super T> nVar, AtomicReference<io.reactivex.disposables.b> atomicReference) {
                this.f79067a = nVar;
                this.f79068b = atomicReference;
            }

            @Override // ze0.n
            public void onComplete() {
                this.f79067a.onComplete();
            }

            @Override // ze0.n
            public void onError(Throwable th2) {
                this.f79067a.onError(th2);
            }

            @Override // ze0.n
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                DisposableHelper.setOnce(this.f79068b, bVar);
            }

            @Override // ze0.n
            public void onSuccess(T t11) {
                this.f79067a.onSuccess(t11);
            }
        }

        OnErrorNextMaybeObserver(n<? super T> nVar, l<? super Throwable, ? extends o<? extends T>> lVar, boolean z11) {
            this.downstream = nVar;
            this.resumeFunction = lVar;
            this.allowFatal = z11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.n
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // ze0.n
        public void onError(Throwable th2) {
            if (!this.allowFatal && !(th2 instanceof Exception)) {
                this.downstream.onError(th2);
                return;
            }
            try {
                o oVar = (o) ff0.a.e(this.resumeFunction.apply(th2), "The resumeFunction returned a null MaybeSource");
                DisposableHelper.replace(this, null);
                oVar.a(new a(this.downstream, this));
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // ze0.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // ze0.n
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }
    }

    public MaybeOnErrorNext(o<T> oVar, l<? super Throwable, ? extends o<? extends T>> lVar, boolean z11) {
        super(oVar);
        this.f79065b = lVar;
        this.f79066c = z11;
    }

    @Override // ze0.m
    protected void k(n<? super T> nVar) {
        this.f79071a.a(new OnErrorNextMaybeObserver(nVar, this.f79065b, this.f79066c));
    }
}
