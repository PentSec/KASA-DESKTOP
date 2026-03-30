package ze0;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableDoFinally;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.observable.ObservableFlatMapMaybe;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservableRepeat;
import io.reactivex.internal.operators.observable.ObservableRepeatUntil;
import io.reactivex.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.internal.operators.observable.ObservableTakeLast;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableThrottleLatest;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.operators.observable.d0;
import io.reactivex.internal.operators.observable.e0;
import io.reactivex.internal.operators.observable.f0;
import io.reactivex.internal.operators.observable.g0;
import io.reactivex.internal.operators.observable.h0;
import io.reactivex.internal.operators.observable.i0;
import io.reactivex.internal.operators.observable.j0;
import io.reactivex.internal.operators.observable.l0;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class q<T> implements t<T> {

    /* JADX INFO: compiled from: Observable.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93809a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            f93809a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93809a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93809a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93809a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private q<T> D(df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2) {
        ff0.a.e(gVar, "onNext is null");
        ff0.a.e(gVar2, "onError is null");
        ff0.a.e(aVar, "onComplete is null");
        ff0.a.e(aVar2, "onAfterTerminate is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.i(this, gVar, gVar2, aVar, aVar2));
    }

    public static <T> q<T> K() {
        return if0.a.n(io.reactivex.internal.operators.observable.m.f79325a);
    }

    public static <T> q<T> L(Throwable th2) {
        ff0.a.e(th2, "exception is null");
        return M(Functions.h(th2));
    }

    public static <T> q<T> M(Callable<? extends Throwable> callable) {
        ff0.a.e(callable, "errorSupplier is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.n(callable));
    }

    public static <T> q<T> Y(T... tArr) {
        ff0.a.e(tArr, "items is null");
        return tArr.length == 0 ? K() : tArr.length == 1 ? h0(tArr[0]) : if0.a.n(new io.reactivex.internal.operators.observable.q(tArr));
    }

    public static <T> q<T> Z(Callable<? extends T> callable) {
        ff0.a.e(callable, "supplier is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.r(callable));
    }

    public static <T> q<T> a0(Iterable<? extends T> iterable) {
        ff0.a.e(iterable, "source is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.s(iterable));
    }

    public static q<Long> c0(long j11, long j12, TimeUnit timeUnit) {
        return d0(j11, j12, timeUnit, jf0.a.a());
    }

    public static q<Long> d0(long j11, long j12, TimeUnit timeUnit, w wVar) {
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new ObservableInterval(Math.max(0L, j11), Math.max(0L, j12), timeUnit, wVar));
    }

    public static int e() {
        return h.b();
    }

    public static q<Long> e0(long j11, TimeUnit timeUnit) {
        return d0(j11, j11, timeUnit, jf0.a.a());
    }

    private q<T> e1(long j11, TimeUnit timeUnit, t<? extends T> tVar, w wVar) {
        ff0.a.e(timeUnit, "timeUnit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new ObservableTimeoutTimed(this, j11, timeUnit, wVar, tVar));
    }

    public static q<Long> f0(long j11, long j12, long j13, long j14, TimeUnit timeUnit) {
        return g0(j11, j12, j13, j14, timeUnit, jf0.a.a());
    }

    public static q<Long> f1(long j11, TimeUnit timeUnit) {
        return g1(j11, timeUnit, jf0.a.a());
    }

    public static <T, R> q<R> g(df0.l<? super Object[], ? extends R> lVar, int i11, t<? extends T>... tVarArr) {
        return j(tVarArr, lVar, i11);
    }

    public static q<Long> g0(long j11, long j12, long j13, long j14, TimeUnit timeUnit, w wVar) {
        if (j12 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j12);
        }
        if (j12 == 0) {
            return K().r(j13, timeUnit, wVar);
        }
        long j15 = j11 + (j12 - 1);
        if (j11 > 0 && j15 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new ObservableIntervalRange(j11, j15, Math.max(0L, j13), Math.max(0L, j14), timeUnit, wVar));
    }

    public static q<Long> g1(long j11, TimeUnit timeUnit, w wVar) {
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new ObservableTimer(Math.max(j11, 0L), timeUnit, wVar));
    }

    public static <T1, T2, R> q<R> h(t<? extends T1> tVar, t<? extends T2> tVar2, df0.c<? super T1, ? super T2, ? extends R> cVar) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        return g(Functions.k(cVar), e(), tVar, tVar2);
    }

    public static <T> q<T> h0(T t11) {
        ff0.a.e(t11, "item is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.y(t11));
    }

    public static <T1, T2, T3, R> q<R> i(t<? extends T1> tVar, t<? extends T2> tVar2, t<? extends T3> tVar3, df0.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        ff0.a.e(tVar3, "source3 is null");
        return g(Functions.l(hVar), e(), tVar, tVar2, tVar3);
    }

    public static <T, R> q<R> j(t<? extends T>[] tVarArr, df0.l<? super Object[], ? extends R> lVar, int i11) {
        ff0.a.e(tVarArr, "sources is null");
        if (tVarArr.length == 0) {
            return K();
        }
        ff0.a.e(lVar, "combiner is null");
        ff0.a.f(i11, "bufferSize");
        return if0.a.n(new ObservableCombineLatest(tVarArr, null, lVar, i11 << 1, false));
    }

    public static <T> q<T> j0(t<? extends T> tVar, t<? extends T> tVar2, t<? extends T> tVar3, t<? extends T> tVar4) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        ff0.a.e(tVar3, "source3 is null");
        ff0.a.e(tVar4, "source4 is null");
        return Y(tVar, tVar2, tVar3, tVar4).R(Functions.g(), false, 4);
    }

    public static <T> q<T> k0(t<? extends T>... tVarArr) {
        return Y(tVarArr).R(Functions.g(), true, tVarArr.length);
    }

    public static <T> q<T> l(t<? extends T> tVar, t<? extends T> tVar2) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        return m(tVar, tVar2);
    }

    public static <T> q<T> l0(Iterable<? extends t<? extends T>> iterable) {
        return a0(iterable).Q(Functions.g(), true);
    }

    public static <T> q<T> l1(t<T> tVar) {
        ff0.a.e(tVar, "source is null");
        return tVar instanceof q ? if0.a.n((q) tVar) : if0.a.n(new io.reactivex.internal.operators.observable.u(tVar));
    }

    public static <T> q<T> m(t<? extends T>... tVarArr) {
        return tVarArr.length == 0 ? K() : tVarArr.length == 1 ? l1(tVarArr[0]) : if0.a.n(new ObservableConcatMap(Y(tVarArr), Functions.g(), e(), ErrorMode.BOUNDARY));
    }

    public static <T> q<T> m0(Iterable<? extends t<? extends T>> iterable, int i11) {
        return a0(iterable).R(Functions.g(), true, i11);
    }

    public static <T1, T2, R> q<R> m1(t<? extends T1> tVar, t<? extends T2> tVar2, df0.c<? super T1, ? super T2, ? extends R> cVar) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        return r1(Functions.k(cVar), false, e(), tVar, tVar2);
    }

    public static <T> q<T> n0(t<? extends T> tVar, t<? extends T> tVar2) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        return Y(tVar, tVar2).R(Functions.g(), true, 2);
    }

    public static <T1, T2, T3, R> q<R> n1(t<? extends T1> tVar, t<? extends T2> tVar2, t<? extends T3> tVar3, df0.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        ff0.a.e(tVar3, "source3 is null");
        return r1(Functions.l(hVar), false, e(), tVar, tVar2, tVar3);
    }

    public static <T> q<T> o(s<T> sVar) {
        ff0.a.e(sVar, "source is null");
        return if0.a.n(new ObservableCreate(sVar));
    }

    public static <T1, T2, T3, T4, R> q<R> o1(t<? extends T1> tVar, t<? extends T2> tVar2, t<? extends T3> tVar3, t<? extends T4> tVar4, df0.i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        ff0.a.e(tVar3, "source3 is null");
        ff0.a.e(tVar4, "source4 is null");
        return r1(Functions.m(iVar), false, e(), tVar, tVar2, tVar3, tVar4);
    }

    public static <T1, T2, T3, T4, T5, R> q<R> p1(t<? extends T1> tVar, t<? extends T2> tVar2, t<? extends T3> tVar3, t<? extends T4> tVar4, t<? extends T5> tVar5, df0.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        ff0.a.e(tVar3, "source3 is null");
        ff0.a.e(tVar4, "source4 is null");
        ff0.a.e(tVar5, "source5 is null");
        return r1(Functions.n(jVar), false, e(), tVar, tVar2, tVar3, tVar4, tVar5);
    }

    public static <T1, T2, T3, T4, T5, T6, R> q<R> q1(t<? extends T1> tVar, t<? extends T2> tVar2, t<? extends T3> tVar3, t<? extends T4> tVar4, t<? extends T5> tVar5, t<? extends T6> tVar6, df0.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        ff0.a.e(tVar, "source1 is null");
        ff0.a.e(tVar2, "source2 is null");
        ff0.a.e(tVar3, "source3 is null");
        ff0.a.e(tVar4, "source4 is null");
        ff0.a.e(tVar5, "source5 is null");
        ff0.a.e(tVar6, "source6 is null");
        return r1(Functions.o(kVar), false, e(), tVar, tVar2, tVar3, tVar4, tVar5, tVar6);
    }

    public static <T, R> q<R> r1(df0.l<? super Object[], ? extends R> lVar, boolean z11, int i11, t<? extends T>... tVarArr) {
        if (tVarArr.length == 0) {
            return K();
        }
        ff0.a.e(lVar, "zipper is null");
        ff0.a.f(i11, "bufferSize");
        return if0.a.n(new ObservableZip(tVarArr, null, lVar, i11, z11));
    }

    public final q<T> A(df0.a aVar) {
        ff0.a.e(aVar, "onFinally is null");
        return if0.a.n(new ObservableDoFinally(this, aVar));
    }

    public final q<T> A0(long j11, df0.n<? super Throwable> nVar) {
        if (j11 >= 0) {
            ff0.a.e(nVar, "predicate is null");
            return if0.a.n(new ObservableRetryPredicate(this, j11, nVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j11);
    }

    public final q<T> B(df0.a aVar) {
        return D(Functions.f(), Functions.f(), aVar, Functions.f78861c);
    }

    public final q<T> B0(df0.n<? super Throwable> nVar) {
        return A0(LocationRequestCompat.PASSIVE_INTERVAL, nVar);
    }

    public final q<T> C(df0.a aVar) {
        return F(Functions.f(), aVar);
    }

    public final q<T> C0(df0.e eVar) {
        ff0.a.e(eVar, "stop is null");
        return A0(LocationRequestCompat.PASSIVE_INTERVAL, Functions.j(eVar));
    }

    public final q<T> D0(df0.l<? super q<Throwable>, ? extends t<?>> lVar) {
        ff0.a.e(lVar, "handler is null");
        return if0.a.n(new ObservableRetryWhen(this, lVar));
    }

    public final q<T> E(df0.g<? super Throwable> gVar) {
        df0.g<? super T> gVarF = Functions.f();
        df0.a aVar = Functions.f78861c;
        return D(gVarF, gVar, aVar, aVar);
    }

    public final void E0(v<? super T> vVar) {
        ff0.a.e(vVar, "observer is null");
        if (vVar instanceof io.reactivex.observers.c) {
            subscribe(vVar);
        } else {
            subscribe(new io.reactivex.observers.c(vVar));
        }
    }

    public final q<T> F(df0.g<? super io.reactivex.disposables.b> gVar, df0.a aVar) {
        ff0.a.e(gVar, "onSubscribe is null");
        ff0.a.e(aVar, "onDispose is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.j(this, gVar, aVar));
    }

    public final <R> q<R> F0(R r11, df0.c<R, ? super T, R> cVar) {
        ff0.a.e(r11, "initialValue is null");
        return G0(Functions.h(r11), cVar);
    }

    public final q<T> G(df0.g<? super T> gVar) {
        df0.g<? super Throwable> gVarF = Functions.f();
        df0.a aVar = Functions.f78861c;
        return D(gVar, gVarF, aVar, aVar);
    }

    public final <R> q<R> G0(Callable<R> callable, df0.c<R, ? super T, R> cVar) {
        ff0.a.e(callable, "seedSupplier is null");
        ff0.a.e(cVar, "accumulator is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.c0(this, callable, cVar));
    }

    public final q<T> H(df0.g<? super io.reactivex.disposables.b> gVar) {
        return F(gVar, Functions.f78861c);
    }

    public final m<T> H0() {
        return if0.a.m(new d0(this));
    }

    public final q<T> I(df0.a aVar) {
        ff0.a.e(aVar, "onTerminate is null");
        return D(Functions.f(), Functions.a(aVar), aVar, Functions.f78861c);
    }

    public final x<T> I0() {
        return if0.a.o(new e0(this, null));
    }

    public final m<T> J(long j11) {
        if (j11 >= 0) {
            return if0.a.m(new io.reactivex.internal.operators.observable.l(this, j11));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j11);
    }

    public final q<T> J0(long j11) {
        return j11 <= 0 ? if0.a.n(this) : if0.a.n(new f0(this, j11));
    }

    public final q<T> K0(T t11) {
        ff0.a.e(t11, "item is null");
        return m(h0(t11), this);
    }

    public final io.reactivex.disposables.b L0() {
        return P0(Functions.f(), Functions.f78864f, Functions.f78861c, Functions.f());
    }

    public final io.reactivex.disposables.b M0(df0.g<? super T> gVar) {
        return P0(gVar, Functions.f78864f, Functions.f78861c, Functions.f());
    }

    public final q<T> N(df0.n<? super T> nVar) {
        ff0.a.e(nVar, "predicate is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.o(this, nVar));
    }

    public final io.reactivex.disposables.b N0(df0.g<? super T> gVar, df0.g<? super Throwable> gVar2) {
        return P0(gVar, gVar2, Functions.f78861c, Functions.f());
    }

    public final m<T> O() {
        return J(0L);
    }

    public final io.reactivex.disposables.b O0(df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar) {
        return P0(gVar, gVar2, aVar, Functions.f());
    }

    public final <R> q<R> P(df0.l<? super T, ? extends t<? extends R>> lVar) {
        return Q(lVar, false);
    }

    public final io.reactivex.disposables.b P0(df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.g<? super io.reactivex.disposables.b> gVar3) {
        ff0.a.e(gVar, "onNext is null");
        ff0.a.e(gVar2, "onError is null");
        ff0.a.e(aVar, "onComplete is null");
        ff0.a.e(gVar3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(gVar, gVar2, aVar, gVar3);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    public final <R> q<R> Q(df0.l<? super T, ? extends t<? extends R>> lVar, boolean z11) {
        return R(lVar, z11, Integer.MAX_VALUE);
    }

    protected abstract void Q0(v<? super T> vVar);

    public final <R> q<R> R(df0.l<? super T, ? extends t<? extends R>> lVar, boolean z11, int i11) {
        return S(lVar, z11, i11, e());
    }

    public final q<T> R0(w wVar) {
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new ObservableSubscribeOn(this, wVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> q<R> S(df0.l<? super T, ? extends t<? extends R>> lVar, boolean z11, int i11, int i12) {
        ff0.a.e(lVar, "mapper is null");
        ff0.a.f(i11, "maxConcurrency");
        ff0.a.f(i12, "bufferSize");
        if (!(this instanceof gf0.g)) {
            return if0.a.n(new ObservableFlatMap(this, lVar, z11, i11, i12));
        }
        Object objCall = ((gf0.g) this).call();
        return objCall == null ? K() : ObservableScalarXMap.a(objCall, lVar);
    }

    public final <E extends v<? super T>> E S0(E e11) {
        subscribe(e11);
        return e11;
    }

    public final ze0.a T(df0.l<? super T, ? extends e> lVar) {
        return U(lVar, false);
    }

    public final q<T> T0(t<? extends T> tVar) {
        ff0.a.e(tVar, "other is null");
        return if0.a.n(new g0(this, tVar));
    }

    public final ze0.a U(df0.l<? super T, ? extends e> lVar, boolean z11) {
        ff0.a.e(lVar, "mapper is null");
        return if0.a.k(new ObservableFlatMapCompletableCompletable(this, lVar, z11));
    }

    public final <R> q<R> U0(df0.l<? super T, ? extends t<? extends R>> lVar) {
        return V0(lVar, e());
    }

    public final <U> q<U> V(df0.l<? super T, ? extends Iterable<? extends U>> lVar) {
        ff0.a.e(lVar, "mapper is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.p(this, lVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> q<R> V0(df0.l<? super T, ? extends t<? extends R>> lVar, int i11) {
        ff0.a.e(lVar, "mapper is null");
        ff0.a.f(i11, "bufferSize");
        if (!(this instanceof gf0.g)) {
            return if0.a.n(new ObservableSwitchMap(this, lVar, i11, false));
        }
        Object objCall = ((gf0.g) this).call();
        return objCall == null ? K() : ObservableScalarXMap.a(objCall, lVar);
    }

    public final <R> q<R> W(df0.l<? super T, ? extends o<? extends R>> lVar) {
        return X(lVar, false);
    }

    public final q<T> W0(long j11) {
        if (j11 >= 0) {
            return if0.a.n(new h0(this, j11));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j11);
    }

    public final <R> q<R> X(df0.l<? super T, ? extends o<? extends R>> lVar, boolean z11) {
        ff0.a.e(lVar, "mapper is null");
        return if0.a.n(new ObservableFlatMapMaybe(this, lVar, z11));
    }

    public final q<T> X0(int i11) {
        if (i11 >= 0) {
            return i11 == 0 ? if0.a.n(new io.reactivex.internal.operators.observable.w(this)) : i11 == 1 ? if0.a.n(new i0(this)) : if0.a.n(new ObservableTakeLast(this, i11));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i11);
    }

    public final q<T> Y0(df0.n<? super T> nVar) {
        ff0.a.e(nVar, "stopPredicate is null");
        return if0.a.n(new j0(this, nVar));
    }

    public final <U> q<T> Z0(t<U> tVar) {
        ff0.a.e(tVar, "other is null");
        return if0.a.n(new ObservableTakeUntil(this, tVar));
    }

    public final x<Boolean> a(df0.n<? super T> nVar) {
        ff0.a.e(nVar, "predicate is null");
        return if0.a.o(new io.reactivex.internal.operators.observable.c(this, nVar));
    }

    public final q<T> a1(long j11, TimeUnit timeUnit) {
        return b1(j11, timeUnit, jf0.a.a(), false);
    }

    public final T b() {
        io.reactivex.internal.observers.d dVar = new io.reactivex.internal.observers.d();
        subscribe(dVar);
        T tA = dVar.a();
        if (tA != null) {
            return tA;
        }
        throw new NoSuchElementException();
    }

    public final ze0.a b0() {
        return if0.a.k(new io.reactivex.internal.operators.observable.x(this));
    }

    public final q<T> b1(long j11, TimeUnit timeUnit, w wVar, boolean z11) {
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new ObservableThrottleLatest(this, j11, timeUnit, wVar, z11));
    }

    public final <B> q<List<T>> c(t<B> tVar) {
        return (q<List<T>>) d(tVar, ArrayListSupplier.asCallable());
    }

    public final q<T> c1(long j11, TimeUnit timeUnit) {
        return e1(j11, timeUnit, null, jf0.a.a());
    }

    public final <B, U extends Collection<? super T>> q<U> d(t<B> tVar, Callable<U> callable) {
        ff0.a.e(tVar, "boundary is null");
        ff0.a.e(callable, "bufferSupplier is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.d(this, tVar, callable));
    }

    public final q<T> d1(long j11, TimeUnit timeUnit, t<? extends T> tVar) {
        ff0.a.e(tVar, "other is null");
        return e1(j11, timeUnit, tVar, jf0.a.a());
    }

    public final <U> q<U> f(Class<U> cls) {
        ff0.a.e(cls, "clazz is null");
        return (q<U>) i0(Functions.c(cls));
    }

    public final h<T> h1(BackpressureStrategy backpressureStrategy) {
        io.reactivex.internal.operators.flowable.h hVar = new io.reactivex.internal.operators.flowable.h(this);
        int i11 = a.f93809a[backpressureStrategy.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? hVar.x() : if0.a.l(new FlowableOnBackpressureError(hVar)) : hVar : hVar.A() : hVar.z();
    }

    public final <R> q<R> i0(df0.l<? super T, ? extends R> lVar) {
        ff0.a.e(lVar, "mapper is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.z(this, lVar));
    }

    public final x<List<T>> i1() {
        return j1(16);
    }

    public final x<List<T>> j1(int i11) {
        ff0.a.f(i11, "capacityHint");
        return if0.a.o(new l0(this, i11));
    }

    public final <R> q<R> k(u<? super T, ? extends R> uVar) {
        return l1(((u) ff0.a.e(uVar, "composer is null")).a(this));
    }

    public final q<T> k1(w wVar) {
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new ObservableUnsubscribeOn(this, wVar));
    }

    public final q<T> n(t<? extends T> tVar) {
        ff0.a.e(tVar, "other is null");
        return l(this, tVar);
    }

    public final q<T> o0(w wVar) {
        return p0(wVar, false, e());
    }

    public final q<T> p(T t11) {
        ff0.a.e(t11, "defaultItem is null");
        return T0(h0(t11));
    }

    public final q<T> p0(w wVar, boolean z11, int i11) {
        ff0.a.e(wVar, "scheduler is null");
        ff0.a.f(i11, "bufferSize");
        return if0.a.n(new ObservableObserveOn(this, wVar, z11, i11));
    }

    public final q<T> q(long j11, TimeUnit timeUnit) {
        return s(j11, timeUnit, jf0.a.a(), false);
    }

    public final q<T> q0(df0.l<? super Throwable, ? extends t<? extends T>> lVar) {
        ff0.a.e(lVar, "resumeFunction is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.a0(this, lVar, false));
    }

    public final q<T> r(long j11, TimeUnit timeUnit, w wVar) {
        return s(j11, timeUnit, wVar, false);
    }

    public final q<T> r0(t<? extends T> tVar) {
        ff0.a.e(tVar, "next is null");
        return q0(Functions.i(tVar));
    }

    public final q<T> s(long j11, TimeUnit timeUnit, w wVar, boolean z11) {
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.e(this, j11, timeUnit, wVar, z11));
    }

    public final q<T> s0(df0.l<? super Throwable, ? extends T> lVar) {
        ff0.a.e(lVar, "valueSupplier is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.b0(this, lVar));
    }

    public final <U, R> q<R> s1(t<? extends U> tVar, df0.c<? super T, ? super U, ? extends R> cVar) {
        ff0.a.e(tVar, "other is null");
        return m1(this, tVar, cVar);
    }

    @Override // ze0.t
    public final void subscribe(v<? super T> vVar) {
        ff0.a.e(vVar, "observer is null");
        try {
            v<? super T> vVarZ = if0.a.z(this, vVar);
            ff0.a.e(vVarZ, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            Q0(vVarZ);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if0.a.r(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final q<T> t(long j11, TimeUnit timeUnit) {
        return u(j11, timeUnit, jf0.a.a());
    }

    public final q<T> t0(T t11) {
        ff0.a.e(t11, "item is null");
        return s0(Functions.i(t11));
    }

    public final q<T> u(long j11, TimeUnit timeUnit, w wVar) {
        return v(g1(j11, timeUnit, wVar));
    }

    public final q<T> u0() {
        return v0(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    public final <U> q<T> v(t<U> tVar) {
        ff0.a.e(tVar, "other is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.f(this, tVar));
    }

    public final q<T> v0(long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? K() : if0.a.n(new ObservableRepeat(this, j11));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j11);
    }

    public final <K> q<T> w(df0.l<? super T, K> lVar) {
        return x(lVar, Functions.e());
    }

    public final q<T> w0(df0.e eVar) {
        ff0.a.e(eVar, "stop is null");
        return if0.a.n(new ObservableRepeatUntil(this, eVar));
    }

    public final <K> q<T> x(df0.l<? super T, K> lVar, Callable<? extends Collection<? super K>> callable) {
        ff0.a.e(lVar, "keySelector is null");
        ff0.a.e(callable, "collectionSupplier is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.g(this, lVar, callable));
    }

    public final q<T> x0(df0.l<? super q<Object>, ? extends t<?>> lVar) {
        ff0.a.e(lVar, "handler is null");
        return if0.a.n(new ObservableRepeatWhen(this, lVar));
    }

    public final q<T> y() {
        return z(Functions.g());
    }

    public final q<T> y0() {
        return A0(LocationRequestCompat.PASSIVE_INTERVAL, Functions.b());
    }

    public final <K> q<T> z(df0.l<? super T, K> lVar) {
        ff0.a.e(lVar, "keySelector is null");
        return if0.a.n(new io.reactivex.internal.operators.observable.h(this, lVar, ff0.a.d()));
    }

    public final q<T> z0(long j11) {
        return A0(j11, Functions.b());
    }
}
