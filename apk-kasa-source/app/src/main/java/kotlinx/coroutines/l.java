package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aL\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aX\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aR\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/j0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/CoroutineStart;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "Lpf0/j;", "", "block", "Lkotlinx/coroutines/o1;", "c", "(Lkotlinx/coroutines/j0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lyf0/p;)Lkotlinx/coroutines/o1;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/o0;", "a", "(Lkotlinx/coroutines/j0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lyf0/p;)Lkotlinx/coroutines/o0;", "e", "(Lkotlin/coroutines/CoroutineContext;Lyf0/p;Lkotlin/coroutines/c;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {1, 6, 0}, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class l {
    public static final <T> o0<T> a(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, yf0.p<? super j0, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar) {
        CoroutineContext coroutineContextE = CoroutineContextKt.e(j0Var, coroutineContext);
        p0 w1Var = coroutineStart.isLazy() ? new w1(coroutineContextE, pVar) : new p0(coroutineContextE, true);
        ((a) w1Var).K0(coroutineStart, w1Var, pVar);
        return (o0<T>) w1Var;
    }

    public static /* synthetic */ o0 b(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, yf0.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return j.a(j0Var, coroutineContext, coroutineStart, pVar);
    }

    public static final o1 c(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, yf0.p<? super j0, ? super kotlin.coroutines.c<? super pf0.j>, ? extends Object> pVar) {
        CoroutineContext coroutineContextE = CoroutineContextKt.e(j0Var, coroutineContext);
        a x1Var = coroutineStart.isLazy() ? new x1(coroutineContextE, pVar) : new g2(coroutineContextE, true);
        x1Var.K0(coroutineStart, x1Var, pVar);
        return x1Var;
    }

    public static /* synthetic */ o1 d(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, yf0.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return j.c(j0Var, coroutineContext, coroutineStart, pVar);
    }

    public static final <T> Object e(CoroutineContext coroutineContext, yf0.p<? super j0, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar, kotlin.coroutines.c<? super T> cVar) throws Throwable {
        Object objM0;
        CoroutineContext context = cVar.getContext();
        CoroutineContext coroutineContextD = CoroutineContextKt.d(context, coroutineContext);
        r1.i(coroutineContextD);
        if (coroutineContextD == context) {
            kotlinx.coroutines.internal.w wVar = new kotlinx.coroutines.internal.w(coroutineContextD, cVar);
            objM0 = hg0.b.c(wVar, wVar, pVar);
        } else {
            d.Companion companion = kotlin.coroutines.d.INSTANCE;
            if (kotlin.jvm.internal.j.c(coroutineContextD.get(companion), context.get(companion))) {
                n2 n2Var = new n2(coroutineContextD, cVar);
                Object objC = ThreadContextKt.c(coroutineContextD, null);
                try {
                    Object objC2 = hg0.b.c(n2Var, n2Var, pVar);
                    ThreadContextKt.a(coroutineContextD, objC);
                    objM0 = objC2;
                } catch (Throwable th2) {
                    ThreadContextKt.a(coroutineContextD, objC);
                    throw th2;
                }
            } else {
                s0 s0Var = new s0(coroutineContextD, cVar);
                hg0.a.e(pVar, s0Var, s0Var, null, 4, null);
                objM0 = s0Var.M0();
            }
        }
        if (objM0 == kotlin.coroutines.intrinsics.b.d()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objM0;
    }
}
