package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/i1;", "Lkotlinx/coroutines/j1;", "", "toString", "Lkotlinx/coroutines/z1;", "a", "Lkotlinx/coroutines/z1;", "c", "()Lkotlinx/coroutines/z1;", "list", "", "isActive", "()Z", "<init>", "(Lkotlinx/coroutines/z1;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class i1 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z1 list;

    public i1(z1 z1Var) {
        this.list = z1Var;
    }

    @Override // kotlinx.coroutines.j1
    /* JADX INFO: renamed from: c, reason: from getter */
    public z1 getList() {
        return this.list;
    }

    @Override // kotlinx.coroutines.j1
    public boolean isActive() {
        return false;
    }

    public String toString() {
        return super.toString();
    }
}
