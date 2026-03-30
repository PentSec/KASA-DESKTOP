package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0007j\u0002`\b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R&\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0007j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/m1;", "Lkotlinx/coroutines/p1;", "", "cause", "Lpf0/j;", "x", "(Ljava/lang/Throwable;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "e", "Lyf0/l;", "handler", "<init>", "(Lyf0/l;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class m1 extends p1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f81473f = AtomicIntegerFieldUpdater.newUpdater(m1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final yf0.l<Throwable, pf0.j> handler;

    /* JADX WARN: Multi-variable type inference failed */
    public m1(yf0.l<? super Throwable, pf0.j> lVar) {
        this.handler = lVar;
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        x(th2);
        return pf0.j.f86523a;
    }

    @Override // kotlinx.coroutines.c0
    public void x(Throwable cause) {
        if (f81473f.compareAndSet(this, 0, 1)) {
            this.handler.invoke(cause);
        }
    }
}
