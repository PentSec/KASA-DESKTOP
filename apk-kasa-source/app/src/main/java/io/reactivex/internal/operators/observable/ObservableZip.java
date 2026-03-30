package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableZip<T, R> extends ze0.q<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<? extends T>[] f79171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends ze0.t<? extends T>> f79172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.l<? super Object[], ? extends R> f79173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f79174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f79175e;

    static final class ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 2983708048395377667L;
        volatile boolean cancelled;
        final boolean delayError;
        final ze0.v<? super R> downstream;
        final a<T, R>[] observers;
        final T[] row;
        final df0.l<? super Object[], ? extends R> zipper;

        ZipCoordinator(ze0.v<? super R> vVar, df0.l<? super Object[], ? extends R> lVar, int i11, boolean z11) {
            this.downstream = vVar;
            this.zipper = lVar;
            this.observers = new a[i11];
            this.row = (T[]) new Object[i11];
            this.delayError = z11;
        }

        void cancel() {
            clear();
            cancelSources();
        }

        void cancelSources() {
            for (a<T, R> aVar : this.observers) {
                aVar.a();
            }
        }

        boolean checkTerminated(boolean z11, boolean z12, ze0.v<? super R> vVar, boolean z13, a<?, ?> aVar) {
            if (this.cancelled) {
                cancel();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (z13) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = aVar.f79179d;
                this.cancelled = true;
                cancel();
                if (th2 != null) {
                    vVar.onError(th2);
                } else {
                    vVar.onComplete();
                }
                return true;
            }
            Throwable th3 = aVar.f79179d;
            if (th3 != null) {
                this.cancelled = true;
                cancel();
                vVar.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            this.cancelled = true;
            cancel();
            vVar.onComplete();
            return true;
        }

        void clear() {
            for (a<T, R> aVar : this.observers) {
                aVar.f79177b.clear();
            }
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear();
            }
        }

        public void drain() {
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            a<T, R>[] aVarArr = this.observers;
            ze0.v<? super R> vVar = this.downstream;
            T[] tArr = this.row;
            boolean z11 = this.delayError;
            int iAddAndGet = 1;
            while (true) {
                int i11 = 0;
                int i12 = 0;
                for (a<T, R> aVar : aVarArr) {
                    if (tArr[i12] == null) {
                        boolean z12 = aVar.f79178c;
                        T tPoll = aVar.f79177b.poll();
                        boolean z13 = tPoll == null;
                        if (checkTerminated(z12, z13, vVar, z11, aVar)) {
                            return;
                        }
                        if (z13) {
                            i11++;
                        } else {
                            tArr[i12] = tPoll;
                        }
                    } else if (aVar.f79178c && !z11 && (th2 = aVar.f79179d) != null) {
                        this.cancelled = true;
                        cancel();
                        vVar.onError(th2);
                        return;
                    }
                    i12++;
                }
                if (i11 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        vVar.onNext((Object) ff0.a.e(this.zipper.apply(tArr.clone()), "The zipper returned a null value"));
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        cancel();
                        vVar.onError(th3);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(ze0.t<? extends T>[] tVarArr, int i11) {
            a<T, R>[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                aVarArr[i12] = new a<>(this, i11);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i13 = 0; i13 < length && !this.cancelled; i13++) {
                tVarArr[i13].subscribe(aVarArr[i13]);
            }
        }
    }

    static final class a<T, R> implements ze0.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ZipCoordinator<T, R> f79176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.a<T> f79177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f79178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f79179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.b> f79180e = new AtomicReference<>();

        a(ZipCoordinator<T, R> zipCoordinator, int i11) {
            this.f79176a = zipCoordinator;
            this.f79177b = new io.reactivex.internal.queue.a<>(i11);
        }

        public void a() {
            DisposableHelper.dispose(this.f79180e);
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79178c = true;
            this.f79176a.drain();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79179d = th2;
            this.f79178c = true;
            this.f79176a.drain();
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79177b.offer(t11);
            this.f79176a.drain();
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.f79180e, bVar);
        }
    }

    public ObservableZip(ze0.t<? extends T>[] tVarArr, Iterable<? extends ze0.t<? extends T>> iterable, df0.l<? super Object[], ? extends R> lVar, int i11, boolean z11) {
        this.f79171a = tVarArr;
        this.f79172b = iterable;
        this.f79173c = lVar;
        this.f79174d = i11;
        this.f79175e = z11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super R> vVar) {
        int length;
        ze0.t<? extends T>[] tVarArr = this.f79171a;
        if (tVarArr == null) {
            tVarArr = new ze0.t[8];
            length = 0;
            for (ze0.t<? extends T> tVar : this.f79172b) {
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
        if (length == 0) {
            EmptyDisposable.complete(vVar);
        } else {
            new ZipCoordinator(vVar, this.f79173c, length, this.f79175e).subscribe(tVarArr, this.f79174d);
        }
    }
}
