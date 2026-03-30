package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableConcatMap<T, U> extends a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super T, ? extends ze0.t<? extends U>> f79106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f79107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ErrorMode f79108d;

    static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements ze0.v<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = -6951100001833242599L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final ze0.v<? super R> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final df0.l<? super T, ? extends ze0.t<? extends R>> mapper;
        final DelayErrorInnerObserver<R> observer;
        gf0.i<T> queue;
        int sourceMode;
        final boolean tillTheEnd;
        io.reactivex.disposables.b upstream;

        static final class DelayErrorInnerObserver<R> extends AtomicReference<io.reactivex.disposables.b> implements ze0.v<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            final ze0.v<? super R> downstream;
            final ConcatMapDelayErrorObserver<?, R> parent;

            DelayErrorInnerObserver(ze0.v<? super R> vVar, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.downstream = vVar;
                this.parent = concatMapDelayErrorObserver;
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // ze0.v
            public void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // ze0.v
            public void onError(Throwable th2) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (!concatMapDelayErrorObserver.error.addThrowable(th2)) {
                    if0.a.r(th2);
                    return;
                }
                if (!concatMapDelayErrorObserver.tillTheEnd) {
                    concatMapDelayErrorObserver.upstream.dispose();
                }
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // ze0.v
            public void onNext(R r11) {
                this.downstream.onNext(r11);
            }

            @Override // ze0.v
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        ConcatMapDelayErrorObserver(ze0.v<? super R> vVar, df0.l<? super T, ? extends ze0.t<? extends R>> lVar, int i11, boolean z11) {
            this.downstream = vVar;
            this.mapper = lVar;
            this.bufferSize = i11;
            this.tillTheEnd = z11;
            this.observer = new DelayErrorInnerObserver<>(vVar, this);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.dispose();
        }

        void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            ze0.v<? super R> vVar = this.downstream;
            gf0.i<T> iVar = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            while (true) {
                if (!this.active) {
                    if (this.cancelled) {
                        iVar.clear();
                        return;
                    }
                    if (!this.tillTheEnd && atomicThrowable.get() != null) {
                        iVar.clear();
                        this.cancelled = true;
                        vVar.onError(atomicThrowable.terminate());
                        return;
                    }
                    boolean z11 = this.done;
                    try {
                        T tPoll = iVar.poll();
                        boolean z12 = tPoll == null;
                        if (z11 && z12) {
                            this.cancelled = true;
                            Throwable thTerminate = atomicThrowable.terminate();
                            if (thTerminate != null) {
                                vVar.onError(thTerminate);
                                return;
                            } else {
                                vVar.onComplete();
                                return;
                            }
                        }
                        if (!z12) {
                            try {
                                ze0.t tVar = (ze0.t) ff0.a.e(this.mapper.apply(tPoll), "The mapper returned a null ObservableSource");
                                if (tVar instanceof Callable) {
                                    try {
                                        a.a aVar = (Object) ((Callable) tVar).call();
                                        if (aVar != null && !this.cancelled) {
                                            vVar.onNext(aVar);
                                        }
                                    } catch (Throwable th2) {
                                        io.reactivex.exceptions.a.b(th2);
                                        atomicThrowable.addThrowable(th2);
                                    }
                                } else {
                                    this.active = true;
                                    tVar.subscribe(this.observer);
                                }
                            } catch (Throwable th3) {
                                io.reactivex.exceptions.a.b(th3);
                                this.cancelled = true;
                                this.upstream.dispose();
                                iVar.clear();
                                atomicThrowable.addThrowable(th3);
                                vVar.onError(atomicThrowable.terminate());
                                return;
                            }
                        }
                    } catch (Throwable th4) {
                        io.reactivex.exceptions.a.b(th4);
                        this.cancelled = true;
                        this.upstream.dispose();
                        atomicThrowable.addThrowable(th4);
                        vVar.onError(atomicThrowable.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // ze0.v
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                if0.a.r(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.sourceMode == 0) {
                this.queue.offer(t11);
            }
            drain();
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof gf0.d) {
                    gf0.d dVar = (gf0.d) bVar;
                    int iRequestFusion = dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = dVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = dVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new io.reactivex.internal.queue.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    static final class SourceObserver<T, U> extends AtomicInteger implements ze0.v<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 8828587559905699186L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        final ze0.v<? super U> downstream;
        int fusionMode;
        final InnerObserver<U> inner;
        final df0.l<? super T, ? extends ze0.t<? extends U>> mapper;
        gf0.i<T> queue;
        io.reactivex.disposables.b upstream;

        static final class InnerObserver<U> extends AtomicReference<io.reactivex.disposables.b> implements ze0.v<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            final ze0.v<? super U> downstream;
            final SourceObserver<?, ?> parent;

            InnerObserver(ze0.v<? super U> vVar, SourceObserver<?, ?> sourceObserver) {
                this.downstream = vVar;
                this.parent = sourceObserver;
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // ze0.v
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // ze0.v
            public void onError(Throwable th2) {
                this.parent.dispose();
                this.downstream.onError(th2);
            }

            @Override // ze0.v
            public void onNext(U u11) {
                this.downstream.onNext(u11);
            }

            @Override // ze0.v
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        SourceObserver(ze0.v<? super U> vVar, df0.l<? super T, ? extends ze0.t<? extends U>> lVar, int i11) {
            this.downstream = vVar;
            this.mapper = lVar;
            this.bufferSize = i11;
            this.inner = new InnerObserver<>(vVar, this);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.disposed) {
                if (!this.active) {
                    boolean z11 = this.done;
                    try {
                        T tPoll = this.queue.poll();
                        boolean z12 = tPoll == null;
                        if (z11 && z12) {
                            this.disposed = true;
                            this.downstream.onComplete();
                            return;
                        } else if (!z12) {
                            try {
                                ze0.t tVar = (ze0.t) ff0.a.e(this.mapper.apply(tPoll), "The mapper returned a null ObservableSource");
                                this.active = true;
                                tVar.subscribe(this.inner);
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                dispose();
                                this.queue.clear();
                                this.downstream.onError(th2);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        dispose();
                        this.queue.clear();
                        this.downstream.onError(th3);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.queue.clear();
        }

        void innerComplete() {
            this.active = false;
            drain();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.done) {
                if0.a.r(th2);
                return;
            }
            this.done = true;
            dispose();
            this.downstream.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0) {
                this.queue.offer(t11);
            }
            drain();
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof gf0.d) {
                    gf0.d dVar = (gf0.d) bVar;
                    int iRequestFusion = dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = dVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = dVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new io.reactivex.internal.queue.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableConcatMap(ze0.t<T> tVar, df0.l<? super T, ? extends ze0.t<? extends U>> lVar, int i11, ErrorMode errorMode) {
        super(tVar);
        this.f79106b = lVar;
        this.f79108d = errorMode;
        this.f79107c = Math.max(8, i11);
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super U> vVar) {
        if (ObservableScalarXMap.b(this.f79181a, vVar, this.f79106b)) {
            return;
        }
        if (this.f79108d == ErrorMode.IMMEDIATE) {
            this.f79181a.subscribe(new SourceObserver(new io.reactivex.observers.d(vVar), this.f79106b, this.f79107c));
        } else {
            this.f79181a.subscribe(new ConcatMapDelayErrorObserver(vVar, this.f79106b, this.f79107c, this.f79108d == ErrorMode.END));
        }
    }
}
