package ze0;

import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.maybe.MaybeOnErrorNext;
import io.reactivex.internal.operators.maybe.MaybeToFlowable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Maybe.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m<T> implements o<T> {
    public static <T> m<T> f(Throwable th2) {
        ff0.a.e(th2, "exception is null");
        return if0.a.m(new io.reactivex.internal.operators.maybe.b(th2));
    }

    public static <T> m<T> h(Callable<? extends T> callable) {
        ff0.a.e(callable, "callable is null");
        return if0.a.m(new io.reactivex.internal.operators.maybe.e(callable));
    }

    public static <T> m<T> o(o<T> oVar) {
        if (oVar instanceof m) {
            return if0.a.m((m) oVar);
        }
        ff0.a.e(oVar, "onSubscribe is null");
        return if0.a.m(new io.reactivex.internal.operators.maybe.h(oVar));
    }

    @Override // ze0.o
    public final void a(n<? super T> nVar) {
        ff0.a.e(nVar, "observer is null");
        n<? super T> nVarY = if0.a.y(this, nVar);
        ff0.a.e(nVarY, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            k(nVarY);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final <R> m<R> d(p<? super T, ? extends R> pVar) {
        return o(((p) ff0.a.e(pVar, "transformer is null")).a(this));
    }

    public final m<T> e(df0.g<? super Throwable> gVar) {
        df0.g gVarF = Functions.f();
        df0.g gVarF2 = Functions.f();
        df0.g gVar2 = (df0.g) ff0.a.e(gVar, "onError is null");
        df0.a aVar = Functions.f78861c;
        return if0.a.m(new io.reactivex.internal.operators.maybe.f(this, gVarF, gVarF2, gVar2, aVar, aVar, aVar));
    }

    public final m<T> g(df0.n<? super T> nVar) {
        ff0.a.e(nVar, "predicate is null");
        return if0.a.m(new io.reactivex.internal.operators.maybe.c(this, nVar));
    }

    public final m<T> i(df0.l<? super Throwable, ? extends o<? extends T>> lVar) {
        ff0.a.e(lVar, "resumeFunction is null");
        return if0.a.m(new MaybeOnErrorNext(this, lVar, true));
    }

    public final m<T> j(df0.l<? super h<Throwable>, ? extends uk0.a<?>> lVar) {
        return l().E(lVar).F();
    }

    protected abstract void k(n<? super T> nVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final h<T> l() {
        return this instanceof gf0.b ? ((gf0.b) this).c() : if0.a.l(new MaybeToFlowable(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final q<T> m() {
        return this instanceof gf0.c ? ((gf0.c) this).b() : if0.a.n(new MaybeToObservable(this));
    }

    public final x<T> n() {
        return if0.a.o(new io.reactivex.internal.operators.maybe.g(this, null));
    }
}
