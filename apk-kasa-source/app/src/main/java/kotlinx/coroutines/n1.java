package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0006j\u0002`\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R&\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0006j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/n1;", "Lkotlinx/coroutines/u1;", "", "cause", "Lpf0/j;", "x", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "e", "Lyf0/l;", "handler", "<init>", "(Lyf0/l;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class n1 extends u1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final yf0.l<Throwable, pf0.j> handler;

    /* JADX WARN: Multi-variable type inference failed */
    public n1(yf0.l<? super Throwable, pf0.j> lVar) {
        this.handler = lVar;
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        x(th2);
        return pf0.j.f86523a;
    }

    @Override // kotlinx.coroutines.c0
    public void x(Throwable th2) {
        this.handler.invoke(th2);
    }
}
