package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableCombineLatest<T, R> extends ze0.q<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<? extends T>[] f79101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends ze0.t<? extends T>> f79102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.l<? super Object[], ? extends R> f79103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f79104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f79105e;

    static final class CombinerObserver<T, R> extends AtomicReference<io.reactivex.disposables.b> implements ze0.v<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        final int index;
        final LatestCoordinator<T, R> parent;

        CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i11) {
            this.parent = latestCoordinator;
            this.index = i11;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // ze0.v
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.parent.innerError(this.index, th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.parent.innerNext(this.index, t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    static final class LatestCoordinator<T, R> extends AtomicInteger implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        volatile boolean cancelled;
        final df0.l<? super Object[], ? extends R> combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final ze0.v<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        Object[] latest;
        final CombinerObserver<T, R>[] observers;
        final io.reactivex.internal.queue.a<Object[]> queue;

        LatestCoordinator(ze0.v<? super R> vVar, df0.l<? super Object[], ? extends R> lVar, int i11, int i12, boolean z11) {
            this.downstream = vVar;
            this.combiner = lVar;
            this.delayError = z11;
            this.latest = new Object[i11];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                combinerObserverArr[i13] = new CombinerObserver<>(this, i13);
            }
            this.observers = combinerObserverArr;
            this.queue = new io.reactivex.internal.queue.a<>(i12);
        }

        void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
            }
        }

        void clear(io.reactivex.internal.queue.a<?> aVar) {
            synchronized (this) {
                this.latest = null;
            }
            aVar.clear();
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear(this.queue);
            }
        }

        void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.a<Object[]> aVar = this.queue;
            ze0.v<? super R> vVar = this.downstream;
            boolean z11 = this.delayError;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!z11 && this.errors.get() != null) {
                    cancelSources();
                    clear(aVar);
                    vVar.onError(this.errors.terminate());
                    return;
                }
                boolean z12 = this.done;
                Object[] objArrPoll = aVar.poll();
                boolean z13 = objArrPoll == null;
                if (z12 && z13) {
                    clear(aVar);
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate == null) {
                        vVar.onComplete();
                        return;
                    } else {
                        vVar.onError(thTerminate);
                        return;
                    }
                }
                if (z13) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        vVar.onNext((Object) ff0.a.e(this.combiner.apply(objArrPoll), "The combiner returned a null value"));
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.errors.addThrowable(th2);
                        cancelSources();
                        clear(aVar);
                        vVar.onError(this.errors.terminate());
                        return;
                    }
                }
            }
            clear(aVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0019 A[Catch: all -> 0x0025, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x0007, B:12:0x0011, B:15:0x001b, B:14:0x0019), top: B:23:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void innerComplete(int r4) {
            /*
                r3 = this;
                monitor-enter(r3)
                java.lang.Object[] r0 = r3.latest     // Catch: java.lang.Throwable -> L25
                if (r0 != 0) goto L7
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
                return
            L7:
                r4 = r0[r4]     // Catch: java.lang.Throwable -> L25
                r1 = 1
                if (r4 != 0) goto Le
                r4 = r1
                goto Lf
            Le:
                r4 = 0
            Lf:
                if (r4 != 0) goto L19
                int r2 = r3.complete     // Catch: java.lang.Throwable -> L25
                int r2 = r2 + r1
                r3.complete = r2     // Catch: java.lang.Throwable -> L25
                int r0 = r0.length     // Catch: java.lang.Throwable -> L25
                if (r2 != r0) goto L1b
            L19:
                r3.done = r1     // Catch: java.lang.Throwable -> L25
            L1b:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
                if (r4 == 0) goto L21
                r3.cancelSources()
            L21:
                r3.drain()
                return
            L25:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerComplete(int):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0025 A[Catch: all -> 0x002a, TryCatch #0 {, blocks: (B:7:0x000e, B:9:0x0012, B:11:0x0014, B:16:0x001d, B:19:0x0027, B:18:0x0025), top: B:29:0x000e }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void innerError(int r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                io.reactivex.internal.util.AtomicThrowable r0 = r2.errors
                boolean r0 = r0.addThrowable(r4)
                if (r0 == 0) goto L36
                boolean r4 = r2.delayError
                r0 = 1
                if (r4 == 0) goto L2d
                monitor-enter(r2)
                java.lang.Object[] r4 = r2.latest     // Catch: java.lang.Throwable -> L2a
                if (r4 != 0) goto L14
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                return
            L14:
                r3 = r4[r3]     // Catch: java.lang.Throwable -> L2a
                if (r3 != 0) goto L1a
                r3 = r0
                goto L1b
            L1a:
                r3 = 0
            L1b:
                if (r3 != 0) goto L25
                int r1 = r2.complete     // Catch: java.lang.Throwable -> L2a
                int r1 = r1 + r0
                r2.complete = r1     // Catch: java.lang.Throwable -> L2a
                int r4 = r4.length     // Catch: java.lang.Throwable -> L2a
                if (r1 != r4) goto L27
            L25:
                r2.done = r0     // Catch: java.lang.Throwable -> L2a
            L27:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                r0 = r3
                goto L2d
            L2a:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                throw r3
            L2d:
                if (r0 == 0) goto L32
                r2.cancelSources()
            L32:
                r2.drain()
                goto L39
            L36:
                if0.a.r(r4)
            L39:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerError(int, java.lang.Throwable):void");
        }

        void innerNext(int i11, T t11) {
            boolean z11;
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i11];
                int i12 = this.active;
                if (obj == null) {
                    i12++;
                    this.active = i12;
                }
                objArr[i11] = t11;
                if (i12 == objArr.length) {
                    this.queue.offer((Object[]) objArr.clone());
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    drain();
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(ze0.t<? extends T>[] tVarArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i11 = 0; i11 < length && !this.done && !this.cancelled; i11++) {
                tVarArr[i11].subscribe(combinerObserverArr[i11]);
            }
        }
    }

    public ObservableCombineLatest(ze0.t<? extends T>[] tVarArr, Iterable<? extends ze0.t<? extends T>> iterable, df0.l<? super Object[], ? extends R> lVar, int i11, boolean z11) {
        this.f79101a = tVarArr;
        this.f79102b = iterable;
        this.f79103c = lVar;
        this.f79104d = i11;
        this.f79105e = z11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super R> vVar) {
        int length;
        ze0.t<? extends T>[] tVarArr = this.f79101a;
        if (tVarArr == null) {
            tVarArr = new ze0.t[8];
            length = 0;
            for (ze0.t<? extends T> tVar : this.f79102b) {
                if (length == tVarArr.length) {
                    ze0.t<? extends T>[] tVarArr2 = new ze0.t[(length >> 2) + length];
                    System.arraycopy(tVarArr, 0, tVarArr2, 0, length);
                    tVarArr = tVarArr2;
                }
                tVarArr[length] = tVar;
                length++;
            }
        } else {
            length = tVarArr.length;
        }
        int i11 = length;
        if (i11 == 0) {
            EmptyDisposable.complete(vVar);
        } else {
            new LatestCoordinator(vVar, this.f79103c, i11, this.f79104d, this.f79105e).subscribe(tVarArr);
        }
    }
}
