package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;

/* JADX INFO: compiled from: FlowableDoOnEach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.g<? super T> f79020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final df0.g<? super Throwable> f79021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final df0.a f79022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final df0.a f79023f;

    /* JADX INFO: compiled from: FlowableDoOnEach.java */
    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.g<? super T> f79024f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final df0.g<? super Throwable> f79025g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final df0.a f79026i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final df0.a f79027k;

        a(gf0.a<? super T> aVar, df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar2, df0.a aVar3) {
            super(aVar);
            this.f79024f = gVar;
            this.f79025g = gVar2;
            this.f79026i = aVar2;
            this.f79027k = aVar3;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // gf0.a
        public boolean a(T t11) {
            if (this.f79472d) {
                return false;
            }
            try {
                this.f79024f.accept(t11);
                return this.f79469a.a((Object) t11);
            } catch (Throwable th2) {
                d(th2);
                return false;
            }
        }

        @Override // io.reactivex.internal.subscribers.a, uk0.b
        public void onComplete() {
            if (this.f79472d) {
                return;
            }
            try {
                this.f79026i.run();
                this.f79472d = true;
                this.f79469a.onComplete();
                try {
                    this.f79027k.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    if0.a.r(th2);
                }
            } catch (Throwable th3) {
                d(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.a, uk0.b
        public void onError(Throwable th2) {
            if (this.f79472d) {
                if0.a.r(th2);
                return;
            }
            boolean z11 = true;
            this.f79472d = true;
            try {
                this.f79025g.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f79469a.onError(new CompositeException(th2, th3));
                z11 = false;
            }
            if (z11) {
                this.f79469a.onError(th2);
            }
            try {
                this.f79027k.run();
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                if0.a.r(th4);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // uk0.b
        public void onNext(T t11) {
            if (this.f79472d) {
                return;
            }
            if (this.f79473e != 0) {
                this.f79469a.onNext(null);
                return;
            }
            try {
                this.f79024f.accept(t11);
                this.f79469a.onNext((Object) t11);
            } catch (Throwable th2) {
                d(th2);
            }
        }

        @Override // gf0.i
        public T poll() throws Exception {
            try {
                T tPoll = this.f79471c.poll();
                if (tPoll != null) {
                    try {
                        this.f79024f.accept(tPoll);
                    } catch (Throwable th2) {
                        try {
                            io.reactivex.exceptions.a.b(th2);
                            try {
                                this.f79025g.accept(th2);
                                throw ExceptionHelper.c(th2);
                            } catch (Throwable th3) {
                                throw new CompositeException(th2, th3);
                            }
                        } finally {
                            this.f79027k.run();
                        }
                    }
                } else if (this.f79473e == 1) {
                    this.f79026i.run();
                }
                return tPoll;
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                try {
                    this.f79025g.accept(th4);
                    throw ExceptionHelper.c(th4);
                } catch (Throwable th5) {
                    throw new CompositeException(th4, th5);
                }
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return e(i11);
        }
    }

    /* JADX INFO: compiled from: FlowableDoOnEach.java */
    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final df0.g<? super T> f79028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final df0.g<? super Throwable> f79029g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final df0.a f79030i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final df0.a f79031k;

        b(uk0.b<? super T> bVar, df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2) {
            super(bVar);
            this.f79028f = gVar;
            this.f79029g = gVar2;
            this.f79030i = aVar;
            this.f79031k = aVar2;
        }

        @Override // io.reactivex.internal.subscribers.b, uk0.b
        public void onComplete() {
            if (this.f79477d) {
                return;
            }
            try {
                this.f79030i.run();
                this.f79477d = true;
                this.f79474a.onComplete();
                try {
                    this.f79031k.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    if0.a.r(th2);
                }
            } catch (Throwable th3) {
                d(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.b, uk0.b
        public void onError(Throwable th2) {
            if (this.f79477d) {
                if0.a.r(th2);
                return;
            }
            boolean z11 = true;
            this.f79477d = true;
            try {
                this.f79029g.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f79474a.onError(new CompositeException(th2, th3));
                z11 = false;
            }
            if (z11) {
                this.f79474a.onError(th2);
            }
            try {
                this.f79031k.run();
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                if0.a.r(th4);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // uk0.b
        public void onNext(T t11) {
            if (this.f79477d) {
                return;
            }
            if (this.f79478e != 0) {
                this.f79474a.onNext(null);
                return;
            }
            try {
                this.f79028f.accept(t11);
                this.f79474a.onNext((Object) t11);
            } catch (Throwable th2) {
                d(th2);
            }
        }

        @Override // gf0.i
        public T poll() throws Exception {
            try {
                T tPoll = this.f79476c.poll();
                if (tPoll != null) {
                    try {
                        this.f79028f.accept(tPoll);
                    } catch (Throwable th2) {
                        try {
                            io.reactivex.exceptions.a.b(th2);
                            try {
                                this.f79029g.accept(th2);
                                throw ExceptionHelper.c(th2);
                            } catch (Throwable th3) {
                                throw new CompositeException(th2, th3);
                            }
                        } finally {
                            this.f79031k.run();
                        }
                    }
                } else if (this.f79478e == 1) {
                    this.f79030i.run();
                }
                return tPoll;
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                try {
                    this.f79029g.accept(th4);
                    throw ExceptionHelper.c(th4);
                } catch (Throwable th5) {
                    throw new CompositeException(th4, th5);
                }
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return e(i11);
        }
    }

    public c(ze0.h<T> hVar, df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2) {
        super(hVar);
        this.f79020c = gVar;
        this.f79021d = gVar2;
        this.f79022e = aVar;
        this.f79023f = aVar2;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        if (bVar instanceof gf0.a) {
            this.f79009b.H(new a((gf0.a) bVar, this.f79020c, this.f79021d, this.f79022e, this.f79023f));
        } else {
            this.f79009b.H(new b(bVar, this.f79020c, this.f79021d, this.f79022e, this.f79023f));
        }
    }
}
