package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: Supervisor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lkotlinx/coroutines/i2;", "Lkotlinx/coroutines/q1;", "", "cause", "", "Q", "Lkotlinx/coroutines/o1;", "parent", "<init>", "(Lkotlinx/coroutines/o1;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class i2 extends q1 {
    public i2(o1 o1Var) {
        super(o1Var);
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean Q(Throwable cause) {
        return false;
    }
}
