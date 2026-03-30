package com.google.common.util.concurrent;

import com.google.common.util.concurrent.k;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends j {

    /* JADX INFO: compiled from: Futures.java */
    private static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f7993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g<? super V> f7994b;

        a(Future<V> future, g<? super V> callback) {
            this.f7993a = future;
            this.f7994b = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.f7993a;
            if ((future instanceof x3.a) && (thA = x3.b.a((x3.a) future)) != null) {
                this.f7994b.a(thA);
                return;
            }
            try {
                this.f7994b.onSuccess(h.b(this.f7993a));
            } catch (Error e11) {
                e = e11;
                this.f7994b.a(e);
            } catch (RuntimeException e12) {
                e = e12;
                this.f7994b.a(e);
            } catch (ExecutionException e13) {
                this.f7994b.a(e13.getCause());
            }
        }

        public String toString() {
            return com.google.common.base.g.b(this).j(this.f7994b).toString();
        }
    }

    public static <V> void a(final l<V> future, final g<? super V> callback, Executor executor) {
        com.google.common.base.l.r(callback);
        future.addListener(new a(future, callback), executor);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        com.google.common.base.l.A(future.isDone(), "Future was expected to be done: %s", future);
        return (V) t.a(future);
    }

    public static <V> l<V> c(Throwable throwable) {
        com.google.common.base.l.r(throwable);
        return new k.a(throwable);
    }

    public static <V> l<V> d(V v11) {
        return v11 == null ? (l<V>) k.f7995b : new k(v11);
    }

    public static <I, O> l<O> e(l<I> input, com.google.common.base.e<? super I, ? extends O> function, Executor executor) {
        return c.H(input, function, executor);
    }
}
