package ze0;

import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.flowable.FlowableConcatArray;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableOnErrorNext;
import io.reactivex.internal.operators.flowable.FlowableRetryPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn;
import io.reactivex.internal.subscribers.StrictSubscriber;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Flowable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h<T> implements uk0.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f93808a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static int b() {
        return f93808a;
    }

    public static <T> h<T> d(uk0.a<? extends T>... aVarArr) {
        return aVarArr.length == 0 ? l() : aVarArr.length == 1 ? t(aVarArr[0]) : if0.a.l(new FlowableConcatArray(aVarArr, false));
    }

    public static <T> h<T> e(j<T> jVar, BackpressureStrategy backpressureStrategy) {
        ff0.a.e(jVar, "source is null");
        ff0.a.e(backpressureStrategy, "mode is null");
        return if0.a.l(new FlowableCreate(jVar, backpressureStrategy));
    }

    private h<T> i(df0.g<? super T> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2) {
        ff0.a.e(gVar, "onNext is null");
        ff0.a.e(gVar2, "onError is null");
        ff0.a.e(aVar, "onComplete is null");
        ff0.a.e(aVar2, "onAfterTerminate is null");
        return if0.a.l(new io.reactivex.internal.operators.flowable.c(this, gVar, gVar2, aVar, aVar2));
    }

    public static <T> h<T> l() {
        return if0.a.l(io.reactivex.internal.operators.flowable.e.f79040b);
    }

    public static <T> h<T> m(Throwable th2) {
        ff0.a.e(th2, "throwable is null");
        return n(Functions.h(th2));
    }

    public static <T> h<T> n(Callable<? extends Throwable> callable) {
        ff0.a.e(callable, "supplier is null");
        return if0.a.l(new io.reactivex.internal.operators.flowable.f(callable));
    }

    public static <T> h<T> t(uk0.a<? extends T> aVar) {
        if (aVar instanceof h) {
            return if0.a.l((h) aVar);
        }
        ff0.a.e(aVar, "source is null");
        return if0.a.l(new io.reactivex.internal.operators.flowable.i(aVar));
    }

    public static <T> h<T> u(T t11) {
        ff0.a.e(t11, "item is null");
        return if0.a.l(new io.reactivex.internal.operators.flowable.k(t11));
    }

    public final h<T> A() {
        return if0.a.l(new FlowableOnBackpressureLatest(this));
    }

    public final h<T> B(df0.l<? super Throwable, ? extends uk0.a<? extends T>> lVar) {
        ff0.a.e(lVar, "resumeFunction is null");
        return if0.a.l(new FlowableOnErrorNext(this, lVar, false));
    }

    public final h<T> C(long j11) {
        return D(j11, Functions.b());
    }

    public final h<T> D(long j11, df0.n<? super Throwable> nVar) {
        if (j11 >= 0) {
            ff0.a.e(nVar, "predicate is null");
            return if0.a.l(new FlowableRetryPredicate(this, j11, nVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j11);
    }

    public final h<T> E(df0.l<? super h<Throwable>, ? extends uk0.a<?>> lVar) {
        ff0.a.e(lVar, "handler is null");
        return if0.a.l(new FlowableRetryWhen(this, lVar));
    }

    public final m<T> F() {
        return if0.a.m(new io.reactivex.internal.operators.flowable.m(this));
    }

    public final h<T> G(T t11) {
        ff0.a.e(t11, "value is null");
        return d(u(t11), this);
    }

    public final void H(k<? super T> kVar) {
        ff0.a.e(kVar, "s is null");
        try {
            uk0.b<? super T> bVarW = if0.a.w(this, kVar);
            ff0.a.e(bVarW, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            I(bVarW);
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

    protected abstract void I(uk0.b<? super T> bVar);

    public final h<T> J(w wVar) {
        ff0.a.e(wVar, "scheduler is null");
        return K(wVar, !(this instanceof FlowableCreate));
    }

    public final h<T> K(w wVar, boolean z11) {
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.l(new FlowableSubscribeOn(this, wVar, z11));
    }

    public final q<T> L() {
        return if0.a.n(new io.reactivex.internal.operators.observable.t(this));
    }

    public final h<T> M(w wVar) {
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.l(new FlowableUnsubscribeOn(this, wVar));
    }

    public final <R> h<R> c(l<? super T, ? extends R> lVar) {
        return t(((l) ff0.a.e(lVar, "composer is null")).a(this));
    }

    public final h<T> f() {
        return g(Functions.g());
    }

    public final <K> h<T> g(df0.l<? super T, K> lVar) {
        ff0.a.e(lVar, "keySelector is null");
        return if0.a.l(new io.reactivex.internal.operators.flowable.b(this, lVar, ff0.a.d()));
    }

    public final h<T> h(df0.a aVar) {
        return k(Functions.f(), Functions.f78865g, aVar);
    }

    public final h<T> j(df0.g<? super Throwable> gVar) {
        df0.g<? super T> gVarF = Functions.f();
        df0.a aVar = Functions.f78861c;
        return i(gVarF, gVar, aVar, aVar);
    }

    public final h<T> k(df0.g<? super uk0.c> gVar, df0.m mVar, df0.a aVar) {
        ff0.a.e(gVar, "onSubscribe is null");
        ff0.a.e(mVar, "onRequest is null");
        ff0.a.e(aVar, "onCancel is null");
        return if0.a.l(new io.reactivex.internal.operators.flowable.d(this, gVar, mVar, aVar));
    }

    public final h<T> o(df0.n<? super T> nVar) {
        ff0.a.e(nVar, "predicate is null");
        return if0.a.l(new io.reactivex.internal.operators.flowable.g(this, nVar));
    }

    public final <R> h<R> p(df0.l<? super T, ? extends uk0.a<? extends R>> lVar) {
        return q(lVar, false, b(), b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> h<R> q(df0.l<? super T, ? extends uk0.a<? extends R>> lVar, boolean z11, int i11, int i12) {
        ff0.a.e(lVar, "mapper is null");
        ff0.a.f(i11, "maxConcurrency");
        ff0.a.f(i12, "bufferSize");
        if (!(this instanceof gf0.g)) {
            return if0.a.l(new FlowableFlatMap(this, lVar, z11, i11, i12));
        }
        Object objCall = ((gf0.g) this).call();
        return objCall == null ? l() : io.reactivex.internal.operators.flowable.l.a(objCall, lVar);
    }

    public final <R> h<R> r(df0.l<? super T, ? extends o<? extends R>> lVar) {
        return s(lVar, false, Integer.MAX_VALUE);
    }

    public final <R> h<R> s(df0.l<? super T, ? extends o<? extends R>> lVar, boolean z11, int i11) {
        ff0.a.e(lVar, "mapper is null");
        ff0.a.f(i11, "maxConcurrency");
        return if0.a.l(new FlowableFlatMapMaybe(this, lVar, z11, i11));
    }

    @Override // uk0.a
    public final void subscribe(uk0.b<? super T> bVar) {
        if (bVar instanceof k) {
            H((k) bVar);
        } else {
            ff0.a.e(bVar, "s is null");
            H(new StrictSubscriber(bVar));
        }
    }

    public final h<T> v(w wVar) {
        return w(wVar, false, b());
    }

    public final h<T> w(w wVar, boolean z11, int i11) {
        ff0.a.e(wVar, "scheduler is null");
        ff0.a.f(i11, "bufferSize");
        return if0.a.l(new FlowableObserveOn(this, wVar, z11, i11));
    }

    public final h<T> x() {
        return y(b(), false, true);
    }

    public final h<T> y(int i11, boolean z11, boolean z12) {
        ff0.a.f(i11, "capacity");
        return if0.a.l(new FlowableOnBackpressureBuffer(this, i11, z12, z11, Functions.f78861c));
    }

    public final h<T> z() {
        return if0.a.l(new FlowableOnBackpressureDrop(this));
    }
}
