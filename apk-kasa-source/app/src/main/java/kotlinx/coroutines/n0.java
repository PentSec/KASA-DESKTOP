package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\b\u0010\u0001\u001a\u00020\u0000H\u0002\"\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/q0;", "b", "", "a", "Z", "defaultMainDelayOptIn", "Lkotlinx/coroutines/q0;", "()Lkotlinx/coroutines/q0;", "DefaultDelay", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f81476a = kotlinx.coroutines.internal.z.e("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q0 f81477b = b();

    public static final q0 a() {
        return f81477b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final q0 b() {
        if (!f81476a) {
            return m0.f81471f;
        }
        y1 y1VarC = v0.c();
        return (kotlinx.coroutines.internal.r.c(y1VarC) || !(y1VarC instanceof q0)) ? m0.f81471f : (q0) y1VarC;
    }
}
