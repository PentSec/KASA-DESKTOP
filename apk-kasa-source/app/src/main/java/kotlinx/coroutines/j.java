package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"kotlinx/coroutines/k", "kotlinx/coroutines/l"}, d2 = {}, k = 4, mv = {1, 6, 0})
public final class j {
    public static final <T> o0<T> a(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, yf0.p<? super j0, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar) {
        return l.a(j0Var, coroutineContext, coroutineStart, pVar);
    }

    public static final o1 c(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, yf0.p<? super j0, ? super kotlin.coroutines.c<? super pf0.j>, ? extends Object> pVar) {
        return l.c(j0Var, coroutineContext, coroutineStart, pVar);
    }

    public static final <T> T e(CoroutineContext coroutineContext, yf0.p<? super j0, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar) throws InterruptedException {
        return (T) k.a(coroutineContext, pVar);
    }

    public static final <T> Object g(CoroutineContext coroutineContext, yf0.p<? super j0, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar, kotlin.coroutines.c<? super T> cVar) {
        return l.e(coroutineContext, pVar, cVar);
    }
}
