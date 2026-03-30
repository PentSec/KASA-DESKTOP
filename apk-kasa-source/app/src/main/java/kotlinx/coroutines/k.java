package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lkotlinx/coroutines/j0;", "Lkotlin/coroutines/c;", "", "block", "a", "(Lkotlin/coroutines/CoroutineContext;Lyf0/p;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {1, 6, 0}, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class k {
    public static final <T> T a(CoroutineContext coroutineContext, yf0.p<? super j0, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar) throws InterruptedException {
        z0 z0VarA;
        CoroutineContext coroutineContextE;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.coroutines.d dVar = (kotlin.coroutines.d) coroutineContext.get(kotlin.coroutines.d.INSTANCE);
        if (dVar == null) {
            z0VarA = l2.f81468a.b();
            coroutineContextE = CoroutineContextKt.e(h1.f81401a, coroutineContext.plus(z0VarA));
        } else {
            z0 z0Var = null;
            z0 z0Var2 = dVar instanceof z0 ? (z0) dVar : null;
            if (z0Var2 != null && z0Var2.H()) {
                z0Var = z0Var2;
            }
            z0VarA = z0Var == null ? l2.f81468a.a() : z0Var;
            coroutineContextE = CoroutineContextKt.e(h1.f81401a, coroutineContext);
        }
        h hVar = new h(coroutineContextE, threadCurrentThread, z0VarA);
        hVar.K0(CoroutineStart.DEFAULT, hVar, pVar);
        return (T) hVar.L0();
    }

    public static /* synthetic */ Object b(CoroutineContext coroutineContext, yf0.p pVar, int i11, Object obj) throws InterruptedException {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return j.e(coroutineContext, pVar);
    }
}
