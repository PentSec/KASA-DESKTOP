package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\rJ\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00072\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/flow/h1;", "Lkotlinx/coroutines/flow/internal/c;", "Lkotlinx/coroutines/flow/StateFlowImpl;", "flow", "", "c", "(Lkotlinx/coroutines/flow/StateFlowImpl;)Z", "", "Lkotlin/coroutines/c;", "Lpf0/j;", "e", "(Lkotlinx/coroutines/flow/StateFlowImpl;)[Lkotlin/coroutines/c;", "f", "()V", "g", "()Z", "d", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "<init>", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class h1 extends kotlinx.coroutines.flow.internal.c<StateFlowImpl<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f81378a = AtomicReferenceFieldUpdater.newUpdater(h1.class, Object.class, "_state");
    volatile /* synthetic */ Object _state = null;

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(StateFlowImpl<?> flow) {
        if (this._state != null) {
            return false;
        }
        this._state = g1.f81376a;
        return true;
    }

    public final Object d(kotlin.coroutines.c<? super pf0.j> cVar) {
        kotlinx.coroutines.q qVar = new kotlinx.coroutines.q(IntrinsicsKt__IntrinsicsJvmKt.c(cVar), 1);
        qVar.A();
        if (!androidx.concurrent.futures.a.a(f81378a, this, g1.f81376a, qVar)) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m139constructorimpl(pf0.j.f86523a));
        }
        Object objV = qVar.v();
        if (objV == kotlin.coroutines.intrinsics.b.d()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objV == kotlin.coroutines.intrinsics.b.d() ? objV : pf0.j.f86523a;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public kotlin.coroutines.c<pf0.j>[] b(StateFlowImpl<?> flow) {
        this._state = null;
        return kotlinx.coroutines.flow.internal.b.f81389a;
    }

    public final void f() {
        while (true) {
            Object obj = this._state;
            if (obj == null || obj == g1.f81377b) {
                return;
            }
            if (obj == g1.f81376a) {
                if (androidx.concurrent.futures.a.a(f81378a, this, obj, g1.f81377b)) {
                    return;
                }
            } else if (androidx.concurrent.futures.a.a(f81378a, this, obj, g1.f81376a)) {
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.q) obj).resumeWith(Result.m139constructorimpl(pf0.j.f86523a));
                return;
            }
        }
    }

    public final boolean g() {
        Object andSet = f81378a.getAndSet(this, g1.f81376a);
        kotlin.jvm.internal.j.e(andSet);
        return andSet == g1.f81377b;
    }
}
