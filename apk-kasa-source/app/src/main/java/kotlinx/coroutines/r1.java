package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"kotlinx/coroutines/s1", "kotlinx/coroutines/t1"}, d2 = {}, k = 4, mv = {1, 6, 0})
public final class r1 {
    public static final y a(o1 o1Var) {
        return t1.a(o1Var);
    }

    public static final void c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        t1.c(coroutineContext, cancellationException);
    }

    public static final void e(CoroutineContext coroutineContext, CancellationException cancellationException) {
        t1.e(coroutineContext, cancellationException);
    }

    public static final void f(o1 o1Var, CancellationException cancellationException) {
        t1.f(o1Var, cancellationException);
    }

    public static final void h(p<?> pVar, Future<?> future) {
        s1.a(pVar, future);
    }

    public static final void i(CoroutineContext coroutineContext) {
        t1.h(coroutineContext);
    }

    public static final void j(o1 o1Var) {
        t1.i(o1Var);
    }
}
