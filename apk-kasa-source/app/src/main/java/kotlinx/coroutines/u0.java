package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a \u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u001a.\u0010\n\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0000\u001a\u0010\u0010\u000b\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002\"\u0018\u0010\u000e\u001a\u00020\b*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0018\u0010\u0010\u001a\u00020\b*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/t0;", "", RtspHeaders.Values.MODE, "Lpf0/j;", "a", "Lkotlin/coroutines/c;", "delegate", "", "undispatched", "d", "e", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class u0 {
    public static final <T> void a(t0<? super T> t0Var, int i11) {
        kotlin.coroutines.c<? super T> cVarB = t0Var.b();
        boolean z11 = i11 == 4;
        if (z11 || !(cVarB instanceof kotlinx.coroutines.internal.f) || b(i11) != b(t0Var.resumeMode)) {
            d(t0Var, cVarB, z11);
            return;
        }
        CoroutineDispatcher coroutineDispatcher = ((kotlinx.coroutines.internal.f) cVarB).dispatcher;
        CoroutineContext context = cVarB.getContext();
        if (coroutineDispatcher.isDispatchNeeded(context)) {
            coroutineDispatcher.dispatch(context, t0Var);
        } else {
            e(t0Var);
        }
    }

    public static final boolean b(int i11) {
        return i11 == 1 || i11 == 2;
    }

    public static final boolean c(int i11) {
        return i11 == 2;
    }

    public static final <T> void d(t0<? super T> t0Var, kotlin.coroutines.c<? super T> cVar, boolean z11) {
        Object objE;
        Object objH = t0Var.h();
        Throwable thD = t0Var.d(objH);
        if (thD != null) {
            Result.Companion companion = Result.INSTANCE;
            objE = pf0.g.a(thD);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objE = t0Var.e(objH);
        }
        Object objM139constructorimpl = Result.m139constructorimpl(objE);
        if (!z11) {
            cVar.resumeWith(objM139constructorimpl);
            return;
        }
        kotlinx.coroutines.internal.f fVar = (kotlinx.coroutines.internal.f) cVar;
        kotlin.coroutines.c<T> cVar2 = fVar.continuation;
        Object obj = fVar.countOrElement;
        CoroutineContext context = cVar2.getContext();
        Object objC = ThreadContextKt.c(context, obj);
        n2<?> n2VarG = objC != ThreadContextKt.f81411a ? CoroutineContextKt.g(cVar2, context, objC) : null;
        try {
            fVar.continuation.resumeWith(objM139constructorimpl);
            pf0.j jVar = pf0.j.f86523a;
        } finally {
            if (n2VarG == null || n2VarG.M0()) {
                ThreadContextKt.a(context, objC);
            }
        }
    }

    private static final void e(t0<?> t0Var) {
        z0 z0VarB = l2.f81468a.b();
        if (z0VarB.A()) {
            z0VarB.o(t0Var);
            return;
        }
        z0VarB.s(true);
        try {
            d(t0Var, t0Var.b(), true);
            do {
            } while (z0VarB.G());
        } finally {
            try {
            } finally {
            }
        }
    }
}
