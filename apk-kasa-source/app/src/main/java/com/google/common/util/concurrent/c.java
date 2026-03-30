package com.google.common.util.concurrent;

import com.google.common.util.concurrent.d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AbstractTransformFuture.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c<I, O, F, T> extends d.a<O> implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    l<? extends I> f7990i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    F f7991k;

    /* JADX INFO: compiled from: AbstractTransformFuture.java */
    private static final class a<I, O> extends c<I, O, com.google.common.base.e<? super I, ? extends O>, O> {
        a(l<? extends I> inputFuture, com.google.common.base.e<? super I, ? extends O> function) {
            super(inputFuture, function);
        }

        @Override // com.google.common.util.concurrent.c
        void J(O result) {
            D(result);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.c
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public O I(com.google.common.base.e<? super I, ? extends O> function, I input) {
            return function.apply(input);
        }
    }

    c(l<? extends I> lVar, F f11) {
        this.f7990i = (l) com.google.common.base.l.r(lVar);
        this.f7991k = (F) com.google.common.base.l.r(f11);
    }

    static <I, O> l<O> H(l<I> input, com.google.common.base.e<? super I, ? extends O> function, Executor executor) {
        com.google.common.base.l.r(function);
        a aVar = new a(input, function);
        input.addListener(aVar, o.c(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected String A() {
        String str;
        l<? extends I> lVar = this.f7990i;
        F f11 = this.f7991k;
        String strA = super.A();
        if (lVar != null) {
            str = "inputFuture=[" + lVar + "], ";
        } else {
            str = "";
        }
        if (f11 != null) {
            return str + "function=[" + f11 + "]";
        }
        if (strA == null) {
            return null;
        }
        return str + strA;
    }

    abstract T I(F function, I result) throws Exception;

    abstract void J(T result);

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void o() {
        z(this.f7990i);
        this.f7990i = null;
        this.f7991k = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        l<? extends I> lVar = this.f7990i;
        F f11 = this.f7991k;
        if ((isCancelled() | (lVar == null)) || (f11 == null)) {
            return;
        }
        this.f7990i = null;
        if (lVar.isCancelled()) {
            F(lVar);
            return;
        }
        try {
            try {
                Object objI = I(f11, h.b(lVar));
                this.f7991k = null;
                J(objI);
            } catch (Throwable th2) {
                try {
                    r.a(th2);
                    E(th2);
                } finally {
                    this.f7991k = null;
                }
            }
        } catch (Error e11) {
            E(e11);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e12) {
            E(e12);
        } catch (ExecutionException e13) {
            E(e13.getCause());
        }
    }
}
