package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/u1;", "Lkotlinx/coroutines/c0;", "Lkotlinx/coroutines/w0;", "Lkotlinx/coroutines/j1;", "Lpf0/j;", "dispose", "", "toString", "Lkotlinx/coroutines/JobSupport;", "d", "Lkotlinx/coroutines/JobSupport;", "y", "()Lkotlinx/coroutines/JobSupport;", "z", "(Lkotlinx/coroutines/JobSupport;)V", "job", "", "isActive", "()Z", "Lkotlinx/coroutines/z1;", "c", "()Lkotlinx/coroutines/z1;", "list", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class u1 extends c0 implements w0, j1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public JobSupport job;

    @Override // kotlinx.coroutines.j1
    /* JADX INFO: renamed from: c */
    public z1 getList() {
        return null;
    }

    @Override // kotlinx.coroutines.w0
    public void dispose() {
        y().v0(this);
    }

    @Override // kotlinx.coroutines.j1
    /* JADX INFO: renamed from: isActive */
    public boolean getIsActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return l0.a(this) + '@' + l0.b(this) + "[job@" + l0.b(y()) + ']';
    }

    public final JobSupport y() {
        JobSupport jobSupport = this.job;
        if (jobSupport != null) {
            return jobSupport;
        }
        kotlin.jvm.internal.j.y("job");
        return null;
    }

    public final void z(JobSupport jobSupport) {
        this.job = jobSupport;
    }
}
