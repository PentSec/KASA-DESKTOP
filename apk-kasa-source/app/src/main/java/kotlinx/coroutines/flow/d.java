package kotlinx.coroutines.flow;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"kotlinx/coroutines/flow/o", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/r", "kotlinx/coroutines/flow/x", "kotlinx/coroutines/flow/k0", "kotlinx/coroutines/flow/FlowKt__ZipKt"}, d2 = {}, k = 4, mv = {1, 6, 0})
public final class d {
    public static final <T> f1<T> a(b1<T> b1Var) {
        return k0.a(b1Var);
    }

    public static final <T> b<T> b(yf0.p<? super kotlinx.coroutines.channels.o<? super T>, ? super kotlin.coroutines.c<? super pf0.j>, ? extends Object> pVar) {
        return o.a(pVar);
    }

    public static final <T> Object c(c<? super T> cVar, kotlinx.coroutines.channels.q<? extends T> qVar, kotlin.coroutines.c<? super pf0.j> cVar2) {
        return FlowKt__ChannelsKt.b(cVar, qVar, cVar2);
    }

    public static final <T> Object d(c<? super T> cVar, b<? extends T> bVar, kotlin.coroutines.c<? super pf0.j> cVar2) {
        return r.a(cVar, bVar, cVar2);
    }

    public static final void e(c<?> cVar) throws Throwable {
        x.a(cVar);
    }

    public static final <T> b<T> f(yf0.p<? super c<? super T>, ? super kotlin.coroutines.c<? super pf0.j>, ? extends Object> pVar) {
        return o.b(pVar);
    }
}
