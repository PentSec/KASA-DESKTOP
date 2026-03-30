package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: Yield.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0003"}, d2 = {"Lpf0/j;", "a", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class q2 {
    public static final Object a(kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objD;
        CoroutineContext context = cVar.getContext();
        r1.i(context);
        kotlin.coroutines.c cVarC = IntrinsicsKt__IntrinsicsJvmKt.c(cVar);
        kotlinx.coroutines.internal.f fVar = cVarC instanceof kotlinx.coroutines.internal.f ? (kotlinx.coroutines.internal.f) cVarC : null;
        if (fVar == null) {
            objD = pf0.j.f86523a;
        } else {
            if (fVar.dispatcher.isDispatchNeeded(context)) {
                fVar.k(context, pf0.j.f86523a);
            } else {
                p2 p2Var = new p2();
                CoroutineContext coroutineContextPlus = context.plus(p2Var);
                pf0.j jVar = pf0.j.f86523a;
                fVar.k(coroutineContextPlus, jVar);
                objD = (!p2Var.dispatcherWasUnconfined || kotlinx.coroutines.internal.g.d(fVar)) ? kotlin.coroutines.intrinsics.b.d() : jVar;
            }
            objD = kotlin.coroutines.intrinsics.b.d();
        }
        if (objD == kotlin.coroutines.intrinsics.b.d()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objD == kotlin.coroutines.intrinsics.b.d() ? objD : pf0.j.f86523a;
    }
}
