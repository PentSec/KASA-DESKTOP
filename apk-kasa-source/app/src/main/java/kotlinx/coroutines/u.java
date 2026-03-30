package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/u;", "Lkotlinx/coroutines/p1;", "", "cause", "Lpf0/j;", "x", "Lkotlinx/coroutines/q;", "e", "Lkotlinx/coroutines/q;", "child", "<init>", "(Lkotlinx/coroutines/q;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class u extends p1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final q<?> child;

    public u(q<?> qVar) {
        this.child = qVar;
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        x(th2);
        return pf0.j.f86523a;
    }

    @Override // kotlinx.coroutines.c0
    public void x(Throwable th2) {
        q<?> qVar = this.child;
        qVar.G(qVar.t(y()));
    }
}
