package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0003R\u001a\u0010\b\u001a\u00020\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00038PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/q1;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/y;", "", "H0", "b", "Z", "()Z", "handlesException", "a0", "onCancelComplete", "Lkotlinx/coroutines/o1;", "parent", "<init>", "(Lkotlinx/coroutines/o1;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class q1 extends JobSupport implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean handlesException;

    public q1(o1 o1Var) {
        super(true);
        g0(o1Var);
        this.handlesException = H0();
    }

    private final boolean H0() {
        v vVarC0 = c0();
        w wVar = vVarC0 instanceof w ? (w) vVarC0 : null;
        JobSupport jobSupportY = wVar == null ? null : wVar.y();
        if (jobSupportY == null) {
            return false;
        }
        while (!jobSupportY.getHandlesException()) {
            v vVarC02 = jobSupportY.c0();
            w wVar2 = vVarC02 instanceof w ? (w) vVarC02 : null;
            jobSupportY = wVar2 == null ? null : wVar2.y();
            if (jobSupportY == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: Z, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean a0() {
        return true;
    }
}
