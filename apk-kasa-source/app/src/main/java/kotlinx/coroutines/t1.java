package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0012\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u001a\u001c\u0010\n\u001a\u00020\u0007*\u00020\t2\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u001a\n\u0010\u000b\u001a\u00020\u0007*\u00020\u0000\u001a\n\u0010\f\u001a\u00020\u0007*\u00020\t\u001a\u001c\u0010\r\u001a\u00020\u0007*\u00020\t2\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/o1;", "parent", "Lkotlinx/coroutines/y;", "a", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "Lpf0/j;", "f", "Lkotlin/coroutines/CoroutineContext;", "c", "i", "h", "e", "kotlinx-coroutines-core"}, k = 5, mv = {1, 6, 0}, xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class t1 {
    public static final y a(o1 o1Var) {
        return new q1(o1Var);
    }

    public static /* synthetic */ y b(o1 o1Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            o1Var = null;
        }
        return r1.a(o1Var);
    }

    public static final void c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        o1 o1Var = (o1) coroutineContext.get(o1.INSTANCE);
        if (o1Var == null) {
            return;
        }
        o1Var.b(cancellationException);
    }

    public static /* synthetic */ void d(CoroutineContext coroutineContext, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        r1.c(coroutineContext, cancellationException);
    }

    public static final void e(CoroutineContext coroutineContext, CancellationException cancellationException) {
        kotlin.sequences.g<o1> gVarA;
        o1 o1Var = (o1) coroutineContext.get(o1.INSTANCE);
        if (o1Var == null || (gVarA = o1Var.a()) == null) {
            return;
        }
        Iterator<o1> it = gVarA.iterator();
        while (it.hasNext()) {
            it.next().b(cancellationException);
        }
    }

    public static final void f(o1 o1Var, CancellationException cancellationException) {
        Iterator<o1> it = o1Var.a().iterator();
        while (it.hasNext()) {
            it.next().b(cancellationException);
        }
    }

    public static /* synthetic */ void g(CoroutineContext coroutineContext, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        r1.e(coroutineContext, cancellationException);
    }

    public static final void h(CoroutineContext coroutineContext) {
        o1 o1Var = (o1) coroutineContext.get(o1.INSTANCE);
        if (o1Var == null) {
            return;
        }
        r1.j(o1Var);
    }

    public static final void i(o1 o1Var) {
        if (!o1Var.isActive()) {
            throw o1Var.t();
        }
    }
}
