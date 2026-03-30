package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n2;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aH\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0012\u0010\f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00060\nH\u0000\"\u001a\u0010\u0012\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u0012\u0004\b\u0013\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/coroutines/c;", "Lkotlin/Result;", "result", "Lkotlin/Function1;", "", "Lpf0/j;", "onCancellation", "b", "(Lkotlin/coroutines/c;Ljava/lang/Object;Lyf0/l;)V", "Lkotlinx/coroutines/internal/f;", "", "d", "Lkotlinx/coroutines/internal/y;", "a", "Lkotlinx/coroutines/internal/y;", "getUNDEFINED$annotations", "()V", "UNDEFINED", "getREUSABLE_CLAIMED$annotations", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f81434a = new y("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f81435b = new y("REUSABLE_CLAIMED");

    /* JADX WARN: Finally extract failed */
    public static final <T> void b(kotlin.coroutines.c<? super T> cVar, Object obj, yf0.l<? super Throwable, pf0.j> lVar) {
        boolean z11;
        if (!(cVar instanceof f)) {
            cVar.resumeWith(obj);
            return;
        }
        f fVar = (f) cVar;
        Object objC = kotlinx.coroutines.d0.c(obj, lVar);
        if (fVar.dispatcher.isDispatchNeeded(fVar.getContext())) {
            fVar._state = objC;
            fVar.resumeMode = 1;
            fVar.dispatcher.dispatch(fVar.getContext(), fVar);
            return;
        }
        z0 z0VarB = l2.f81468a.b();
        if (z0VarB.A()) {
            fVar._state = objC;
            fVar.resumeMode = 1;
            z0VarB.o(fVar);
            return;
        }
        z0VarB.s(true);
        try {
            o1 o1Var = (o1) fVar.getContext().get(o1.INSTANCE);
            if (o1Var == null || o1Var.isActive()) {
                z11 = false;
            } else {
                CancellationException cancellationExceptionT = o1Var.t();
                fVar.a(objC, cancellationExceptionT);
                Result.Companion companion = Result.INSTANCE;
                fVar.resumeWith(Result.m139constructorimpl(pf0.g.a(cancellationExceptionT)));
                z11 = true;
            }
            if (!z11) {
                kotlin.coroutines.c<T> cVar2 = fVar.continuation;
                Object obj2 = fVar.countOrElement;
                CoroutineContext context = cVar2.getContext();
                Object objC2 = ThreadContextKt.c(context, obj2);
                n2<?> n2VarG = objC2 != ThreadContextKt.f81411a ? CoroutineContextKt.g(cVar2, context, objC2) : null;
                try {
                    fVar.continuation.resumeWith(obj);
                    pf0.j jVar = pf0.j.f86523a;
                    if (n2VarG == null || n2VarG.M0()) {
                        ThreadContextKt.a(context, objC2);
                    }
                } catch (Throwable th2) {
                    if (n2VarG == null || n2VarG.M0()) {
                        ThreadContextKt.a(context, objC2);
                    }
                    throw th2;
                }
            }
            while (z0VarB.G()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static /* synthetic */ void c(kotlin.coroutines.c cVar, Object obj, yf0.l lVar, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        b(cVar, obj, lVar);
    }

    public static final boolean d(f<? super pf0.j> fVar) {
        pf0.j jVar = pf0.j.f86523a;
        z0 z0VarB = l2.f81468a.b();
        if (z0VarB.D()) {
            return false;
        }
        if (z0VarB.A()) {
            fVar._state = jVar;
            fVar.resumeMode = 1;
            z0VarB.o(fVar);
            return true;
        }
        z0VarB.s(true);
        try {
            fVar.run();
            do {
            } while (z0VarB.G());
        } finally {
            try {
            } finally {
            }
        }
        return false;
    }
}
