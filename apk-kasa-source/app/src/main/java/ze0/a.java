package ze0;

import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.completable.CompletableAndThenCompletable;
import io.reactivex.internal.operators.completable.CompletableCreate;
import io.reactivex.internal.operators.completable.CompletableDelay;
import io.reactivex.internal.operators.completable.CompletableDoFinally;
import io.reactivex.internal.operators.completable.CompletableMergeIterable;
import io.reactivex.internal.operators.completable.CompletableObserveOn;
import io.reactivex.internal.operators.completable.CompletableResumeNext;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.internal.operators.completable.CompletableTimer;
import io.reactivex.internal.operators.mixed.CompletableAndThenObservable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Completable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements e {
    private a I(long j11, TimeUnit timeUnit, w wVar, e eVar) {
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.k(new io.reactivex.internal.operators.completable.i(this, j11, timeUnit, wVar, eVar));
    }

    public static a J(long j11, TimeUnit timeUnit) {
        return K(j11, timeUnit, jf0.a.a());
    }

    public static a K(long j11, TimeUnit timeUnit, w wVar) {
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.k(new CompletableTimer(j11, timeUnit, wVar));
    }

    private static NullPointerException M(Throwable th2) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th2);
        return nullPointerException;
    }

    public static a O(e eVar) {
        ff0.a.e(eVar, "source is null");
        return eVar instanceof a ? if0.a.k((a) eVar) : if0.a.k(new io.reactivex.internal.operators.completable.e(eVar));
    }

    public static a e() {
        return if0.a.k(io.reactivex.internal.operators.completable.a.f78931a);
    }

    public static a g(d dVar) {
        ff0.a.e(dVar, "source is null");
        return if0.a.k(new CompletableCreate(dVar));
    }

    private a n(df0.g<? super io.reactivex.disposables.b> gVar, df0.g<? super Throwable> gVar2, df0.a aVar, df0.a aVar2, df0.a aVar3, df0.a aVar4) {
        ff0.a.e(gVar, "onSubscribe is null");
        ff0.a.e(gVar2, "onError is null");
        ff0.a.e(aVar, "onComplete is null");
        ff0.a.e(aVar2, "onTerminate is null");
        ff0.a.e(aVar3, "onAfterTerminate is null");
        ff0.a.e(aVar4, "onDispose is null");
        return if0.a.k(new io.reactivex.internal.operators.completable.h(this, gVar, gVar2, aVar, aVar2, aVar3, aVar4));
    }

    public static a p(Throwable th2) {
        ff0.a.e(th2, "error is null");
        return if0.a.k(new io.reactivex.internal.operators.completable.b(th2));
    }

    public static a q(df0.a aVar) {
        ff0.a.e(aVar, "run is null");
        return if0.a.k(new io.reactivex.internal.operators.completable.c(aVar));
    }

    public static <T> a r(uk0.a<T> aVar) {
        ff0.a.e(aVar, "publisher is null");
        return if0.a.k(new io.reactivex.internal.operators.completable.d(aVar));
    }

    public static a s(Iterable<? extends e> iterable) {
        ff0.a.e(iterable, "sources is null");
        return if0.a.k(new CompletableMergeIterable(iterable));
    }

    public static a t(e... eVarArr) {
        ff0.a.e(eVarArr, "sources is null");
        return if0.a.k(new io.reactivex.internal.operators.completable.f(eVarArr));
    }

    public final a A(df0.l<? super h<Throwable>, ? extends uk0.a<?>> lVar) {
        return r(L().E(lVar));
    }

    public final <T> q<T> B(q<T> qVar) {
        ff0.a.e(qVar, "other is null");
        return qVar.n(N());
    }

    public final io.reactivex.disposables.b C() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        a(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    public final io.reactivex.disposables.b D(df0.a aVar) {
        ff0.a.e(aVar, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(aVar);
        a(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    public final io.reactivex.disposables.b E(df0.a aVar, df0.g<? super Throwable> gVar) {
        ff0.a.e(gVar, "onError is null");
        ff0.a.e(aVar, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(gVar, aVar);
        a(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    protected abstract void F(c cVar);

    public final a G(w wVar) {
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.k(new CompletableSubscribeOn(this, wVar));
    }

    public final a H(long j11, TimeUnit timeUnit) {
        return I(j11, timeUnit, jf0.a.a(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> h<T> L() {
        return this instanceof gf0.b ? ((gf0.b) this).c() : if0.a.l(new io.reactivex.internal.operators.completable.j(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> q<T> N() {
        return this instanceof gf0.c ? ((gf0.c) this).b() : if0.a.n(new io.reactivex.internal.operators.completable.k(this));
    }

    @Override // ze0.e
    public final void a(c cVar) {
        ff0.a.e(cVar, "observer is null");
        try {
            c cVarX = if0.a.x(this, cVar);
            ff0.a.e(cVarX, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            F(cVarX);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if0.a.r(th2);
            throw M(th2);
        }
    }

    public final a c(e eVar) {
        ff0.a.e(eVar, "next is null");
        return if0.a.k(new CompletableAndThenCompletable(this, eVar));
    }

    public final <T> q<T> d(t<T> tVar) {
        ff0.a.e(tVar, "next is null");
        return if0.a.n(new CompletableAndThenObservable(this, tVar));
    }

    public final a f(f fVar) {
        return O(((f) ff0.a.e(fVar, "transformer is null")).a(this));
    }

    public final a h(long j11, TimeUnit timeUnit) {
        return i(j11, timeUnit, jf0.a.a(), false);
    }

    public final a i(long j11, TimeUnit timeUnit, w wVar, boolean z11) {
        ff0.a.e(timeUnit, "unit is null");
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.k(new CompletableDelay(this, j11, timeUnit, wVar, z11));
    }

    public final a j(df0.a aVar) {
        df0.g<? super io.reactivex.disposables.b> gVarF = Functions.f();
        df0.g<? super Throwable> gVarF2 = Functions.f();
        df0.a aVar2 = Functions.f78861c;
        return n(gVarF, gVarF2, aVar2, aVar2, aVar, aVar2);
    }

    public final a k(df0.a aVar) {
        ff0.a.e(aVar, "onFinally is null");
        return if0.a.k(new CompletableDoFinally(this, aVar));
    }

    public final a l(df0.a aVar) {
        df0.g<? super io.reactivex.disposables.b> gVarF = Functions.f();
        df0.g<? super Throwable> gVarF2 = Functions.f();
        df0.a aVar2 = Functions.f78861c;
        return n(gVarF, gVarF2, aVar, aVar2, aVar2, aVar2);
    }

    public final a m(df0.g<? super Throwable> gVar) {
        df0.g<? super io.reactivex.disposables.b> gVarF = Functions.f();
        df0.a aVar = Functions.f78861c;
        return n(gVarF, gVar, aVar, aVar, aVar, aVar);
    }

    public final a o(df0.g<? super io.reactivex.disposables.b> gVar) {
        df0.g<? super Throwable> gVarF = Functions.f();
        df0.a aVar = Functions.f78861c;
        return n(gVar, gVarF, aVar, aVar, aVar, aVar);
    }

    public final a u(w wVar) {
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.k(new CompletableObserveOn(this, wVar));
    }

    public final a v() {
        return w(Functions.b());
    }

    public final a w(df0.n<? super Throwable> nVar) {
        ff0.a.e(nVar, "predicate is null");
        return if0.a.k(new io.reactivex.internal.operators.completable.g(this, nVar));
    }

    public final a x(df0.l<? super Throwable, ? extends e> lVar) {
        ff0.a.e(lVar, "errorMapper is null");
        return if0.a.k(new CompletableResumeNext(this, lVar));
    }

    public final a y(long j11) {
        return r(L().C(j11));
    }

    public final a z(long j11, df0.n<? super Throwable> nVar) {
        return r(L().D(j11, nVar));
    }
}
