package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import com.tplinkra.smartactions.AbstractSmartActions;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0018\u0010\t\u001a\u00020\u0006*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"", "timeMillis", "Lpf0/j;", "a", "(JLkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/q0;", "b", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/q0;", AbstractSmartActions.delay, "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class r0 {
    public static final Object a(long j11, kotlin.coroutines.c<? super pf0.j> cVar) {
        if (j11 <= 0) {
            return pf0.j.f86523a;
        }
        q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.c(cVar), 1);
        qVar.A();
        if (j11 < LocationRequestCompat.PASSIVE_INTERVAL) {
            b(qVar.getContext()).c(j11, qVar);
        }
        Object objV = qVar.v();
        if (objV == kotlin.coroutines.intrinsics.b.d()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objV == kotlin.coroutines.intrinsics.b.d() ? objV : pf0.j.f86523a;
    }

    public static final q0 b(CoroutineContext coroutineContext) {
        CoroutineContext.a aVar = coroutineContext.get(kotlin.coroutines.d.INSTANCE);
        q0 q0Var = aVar instanceof q0 ? (q0) aVar : null;
        return q0Var == null ? n0.a() : q0Var;
    }
}
