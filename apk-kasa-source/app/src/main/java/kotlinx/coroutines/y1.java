package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0005R\u0014\u0010\n\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/y1;", "Lkotlinx/coroutines/CoroutineDispatcher;", "", "toString", "", "parallelism", "limitedParallelism", "m", "l", "()Lkotlinx/coroutines/y1;", "immediate", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class y1 extends CoroutineDispatcher {
    public abstract y1 l();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        kotlinx.coroutines.internal.l.a(parallelism);
        return this;
    }

    protected final String m() {
        y1 y1VarL;
        y1 y1VarC = v0.c();
        if (this == y1VarC) {
            return "Dispatchers.Main";
        }
        try {
            y1VarL = y1VarC.l();
        } catch (UnsupportedOperationException unused) {
            y1VarL = null;
        }
        if (this == y1VarL) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String strM = m();
        if (strM != null) {
            return strM;
        }
        return l0.a(this) + '@' + l0.b(this);
    }
}
