package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T, U extends Collection<? super T>, B> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.t<B> f79212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<U> f79213c;

    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.observers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U, B> f79214b;

        a(b<T, U, B> bVar) {
            this.f79214b = bVar;
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79214b.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79214b.onError(th2);
        }

        @Override // ze0.v
        public void onNext(B b11) {
            this.f79214b.h();
        }
    }

    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    static final class b<T, U extends Collection<? super T>, B> extends io.reactivex.internal.observers.h<T, U, U> implements io.reactivex.disposables.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Callable<U> f79215g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final ze0.t<B> f79216i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        io.reactivex.disposables.b f79217k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        io.reactivex.disposables.b f79218o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        U f79219p;

        b(ze0.v<? super U> vVar, Callable<U> callable, ze0.t<B> tVar) {
            super(vVar, new MpscLinkedQueue());
            this.f79215g = callable;
            this.f79216i = tVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.f78901d) {
                return;
            }
            this.f78901d = true;
            this.f79218o.dispose();
            this.f79217k.dispose();
            if (e()) {
                this.f78900c.clear();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.observers.h, io.reactivex.internal.util.f
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void a(ze0.v<? super U> vVar, U u11) {
            this.f78899b.onNext((Object) u11);
        }

        void h() {
            try {
                U u11 = (U) ff0.a.e(this.f79215g.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u12 = this.f79219p;
                    if (u12 == null) {
                        return;
                    }
                    this.f79219p = u11;
                    f(u12, false, this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                dispose();
                this.f78899b.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f78901d;
        }

        @Override // ze0.v
        public void onComplete() {
            synchronized (this) {
                U u11 = this.f79219p;
                if (u11 == null) {
                    return;
                }
                this.f79219p = null;
                this.f78900c.offer(u11);
                this.f78902e = true;
                if (e()) {
                    io.reactivex.internal.util.i.c(this.f78900c, this.f78899b, false, this, this);
                }
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            dispose();
            this.f78899b.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            synchronized (this) {
                U u11 = this.f79219p;
                if (u11 == null) {
                    return;
                }
                u11.add(t11);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79217k, bVar)) {
                this.f79217k = bVar;
                try {
                    this.f79219p = (U) ff0.a.e(this.f79215g.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.f79218o = aVar;
                    this.f78899b.onSubscribe(this);
                    if (this.f78901d) {
                        return;
                    }
                    this.f79216i.subscribe(aVar);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f78901d = true;
                    bVar.dispose();
                    EmptyDisposable.error(th2, this.f78899b);
                }
            }
        }
    }

    public d(ze0.t<T> tVar, ze0.t<B> tVar2, Callable<U> callable) {
        super(tVar);
        this.f79212b = tVar2;
        this.f79213c = callable;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super U> vVar) {
        this.f79181a.subscribe(new b(new io.reactivex.observers.d(vVar), this.f79213c, this.f79212b));
    }
}
