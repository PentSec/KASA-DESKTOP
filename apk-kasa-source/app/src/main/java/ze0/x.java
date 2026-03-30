package ze0;

import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.mixed.SingleFlatMapObservable;
import io.reactivex.internal.operators.single.SingleCreate;
import io.reactivex.internal.operators.single.SingleResumeNext;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Single.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class x<T> implements b0<T> {
    public static <T> x<T> f(a0<T> a0Var) {
        ff0.a.e(a0Var, "source is null");
        return if0.a.o(new SingleCreate(a0Var));
    }

    public static <T> x<T> h(Throwable th2) {
        ff0.a.e(th2, "exception is null");
        return i(Functions.h(th2));
    }

    public static <T> x<T> i(Callable<? extends Throwable> callable) {
        ff0.a.e(callable, "errorSupplier is null");
        return if0.a.o(new io.reactivex.internal.operators.single.b(callable));
    }

    private static <T> x<T> r(h<T> hVar) {
        return if0.a.o(new io.reactivex.internal.operators.flowable.n(hVar, null));
    }

    public static <T> x<T> s(b0<T> b0Var) {
        ff0.a.e(b0Var, "source is null");
        return b0Var instanceof x ? if0.a.o((x) b0Var) : if0.a.o(new io.reactivex.internal.operators.single.c(b0Var));
    }

    @Override // ze0.b0
    public final void a(z<? super T> zVar) {
        ff0.a.e(zVar, "observer is null");
        z<? super T> zVarA = if0.a.A(this, zVar);
        ff0.a.e(zVarA, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            n(zVarA);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final T d() {
        io.reactivex.internal.observers.e eVar = new io.reactivex.internal.observers.e();
        a(eVar);
        return (T) eVar.a();
    }

    public final <R> x<R> e(c0<? super T, ? extends R> c0Var) {
        return s(((c0) ff0.a.e(c0Var, "transformer is null")).a(this));
    }

    public final x<T> g(df0.g<? super Throwable> gVar) {
        ff0.a.e(gVar, "onError is null");
        return if0.a.o(new io.reactivex.internal.operators.single.a(this, gVar));
    }

    public final m<T> j(df0.n<? super T> nVar) {
        ff0.a.e(nVar, "predicate is null");
        return if0.a.m(new io.reactivex.internal.operators.maybe.d(this, nVar));
    }

    public final <R> q<R> k(df0.l<? super T, ? extends t<? extends R>> lVar) {
        ff0.a.e(lVar, "mapper is null");
        return if0.a.n(new SingleFlatMapObservable(this, lVar));
    }

    public final x<T> l(df0.l<? super Throwable, ? extends b0<? extends T>> lVar) {
        ff0.a.e(lVar, "resumeFunctionInCaseOfError is null");
        return if0.a.o(new SingleResumeNext(this, lVar));
    }

    public final x<T> m(df0.l<? super h<Throwable>, ? extends uk0.a<?>> lVar) {
        return r(p().E(lVar));
    }

    protected abstract void n(z<? super T> zVar);

    public final x<T> o(w wVar) {
        ff0.a.e(wVar, "scheduler is null");
        return if0.a.o(new SingleSubscribeOn(this, wVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final h<T> p() {
        return this instanceof gf0.b ? ((gf0.b) this).c() : if0.a.l(new SingleToFlowable(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final q<T> q() {
        return this instanceof gf0.c ? ((gf0.c) this).b() : if0.a.n(new SingleToObservable(this));
    }
}
