package io.reactivex.subjects;

import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ze0.v;

/* JADX INFO: loaded from: classes4.dex */
public final class ReplaySubject<T> extends c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final ReplayDisposable[] f79529d = new ReplayDisposable[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ReplayDisposable[] f79530e = new ReplayDisposable[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object[] f79531f = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a<T> f79532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<ReplayDisposable<T>[]> f79533b = new AtomicReference<>(f79529d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f79534c;

    static final class ReplayDisposable<T> extends AtomicInteger implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final v<? super T> downstream;
        Object index;
        final ReplaySubject<T> state;

        ReplayDisposable(v<? super T> vVar, ReplaySubject<T> replaySubject) {
            this.downstream = vVar;
            this.state = replaySubject;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.state.y1(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    interface a<T> {
        void add(T t11);

        void addFinal(Object obj);

        boolean compareAndSet(Object obj, Object obj2);

        Object get();

        void replay(ReplayDisposable<T> replayDisposable);
    }

    ReplaySubject(a<T> aVar) {
        this.f79532a = aVar;
    }

    public static <T> ReplaySubject<T> x1() {
        return new ReplaySubject<>(new UnboundedReplayBuffer(16));
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(vVar, this);
        vVar.onSubscribe(replayDisposable);
        if (replayDisposable.cancelled) {
            return;
        }
        if (w1(replayDisposable) && replayDisposable.cancelled) {
            y1(replayDisposable);
        } else {
            this.f79532a.replay(replayDisposable);
        }
    }

    @Override // ze0.v
    public void onComplete() {
        if (this.f79534c) {
            return;
        }
        this.f79534c = true;
        Object objComplete = NotificationLite.complete();
        a<T> aVar = this.f79532a;
        aVar.addFinal(objComplete);
        for (ReplayDisposable<T> replayDisposable : z1(objComplete)) {
            aVar.replay(replayDisposable);
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        ff0.a.e(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79534c) {
            if0.a.r(th2);
            return;
        }
        this.f79534c = true;
        Object objError = NotificationLite.error(th2);
        a<T> aVar = this.f79532a;
        aVar.addFinal(objError);
        for (ReplayDisposable<T> replayDisposable : z1(objError)) {
            aVar.replay(replayDisposable);
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        ff0.a.e(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79534c) {
            return;
        }
        a<T> aVar = this.f79532a;
        aVar.add(t11);
        for (ReplayDisposable<T> replayDisposable : this.f79533b.get()) {
            aVar.replay(replayDisposable);
        }
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f79534c) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.subjects.c
    public boolean t1() {
        return NotificationLite.isComplete(this.f79532a.get());
    }

    @Override // io.reactivex.subjects.c
    public boolean u1() {
        return NotificationLite.isError(this.f79532a.get());
    }

    boolean w1(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f79533b.get();
            if (replayDisposableArr == f79530e) {
                return false;
            }
            int length = replayDisposableArr.length;
            replayDisposableArr2 = new ReplayDisposable[length + 1];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
        } while (!androidx.lifecycle.c.a(this.f79533b, replayDisposableArr, replayDisposableArr2));
        return true;
    }

    void y1(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f79533b.get();
            if (replayDisposableArr == f79530e || replayDisposableArr == f79529d) {
                return;
            }
            int length = replayDisposableArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (replayDisposableArr[i11] == replayDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                replayDisposableArr2 = f79529d;
            } else {
                ReplayDisposable[] replayDisposableArr3 = new ReplayDisposable[length - 1];
                System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i11);
                System.arraycopy(replayDisposableArr, i11 + 1, replayDisposableArr3, i11, (length - i11) - 1);
                replayDisposableArr2 = replayDisposableArr3;
            }
        } while (!androidx.lifecycle.c.a(this.f79533b, replayDisposableArr, replayDisposableArr2));
    }

    ReplayDisposable<T>[] z1(Object obj) {
        return this.f79532a.compareAndSet(null, obj) ? this.f79533b.getAndSet(f79530e) : f79530e;
    }

    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements a<T> {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;

        UnboundedReplayBuffer(int i11) {
            this.buffer = new ArrayList(ff0.a.f(i11, "capacityHint"));
        }

        @Override // io.reactivex.subjects.ReplaySubject.a
        public void add(T t11) {
            this.buffer.add(t11);
            this.size++;
        }

        @Override // io.reactivex.subjects.ReplaySubject.a
        public void addFinal(Object obj) {
            this.buffer.add(obj);
            trimHead();
            this.size++;
            this.done = true;
        }

        public T getValue() {
            int i11 = this.size;
            if (i11 == 0) {
                return null;
            }
            List<Object> list = this.buffer;
            T t11 = (T) list.get(i11 - 1);
            if (!NotificationLite.isComplete(t11) && !NotificationLite.isError(t11)) {
                return t11;
            }
            if (i11 == 1) {
                return null;
            }
            return (T) list.get(i11 - 2);
        }

        public T[] getValues(T[] tArr) {
            int i11 = this.size;
            if (i11 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<Object> list = this.buffer;
            Object obj = list.get(i11 - 1);
            if ((NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) && i11 - 1 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < i11) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i11));
            }
            for (int i12 = 0; i12 < i11; i12++) {
                tArr[i12] = list.get(i12);
            }
            if (tArr.length > i11) {
                tArr[i11] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.a
        public void replay(ReplayDisposable<T> replayDisposable) {
            int iIntValue;
            int i11;
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.buffer;
            v<? super T> vVar = replayDisposable.downstream;
            Integer num = (Integer) replayDisposable.index;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                replayDisposable.index = 0;
            }
            int iAddAndGet = 1;
            while (!replayDisposable.cancelled) {
                int i12 = this.size;
                while (i12 != iIntValue) {
                    if (replayDisposable.cancelled) {
                        replayDisposable.index = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.done && (i11 = iIntValue + 1) == i12 && i11 == (i12 = this.size)) {
                        if (NotificationLite.isComplete(obj)) {
                            vVar.onComplete();
                        } else {
                            vVar.onError(NotificationLite.getError(obj));
                        }
                        replayDisposable.index = null;
                        replayDisposable.cancelled = true;
                        return;
                    }
                    vVar.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.size) {
                    replayDisposable.index = Integer.valueOf(iIntValue);
                    iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            replayDisposable.index = null;
        }

        public int size() {
            int i11 = this.size;
            if (i11 == 0) {
                return 0;
            }
            int i12 = i11 - 1;
            Object obj = this.buffer.get(i12);
            return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i12 : i11;
        }

        public void trimHead() {
        }
    }
}
