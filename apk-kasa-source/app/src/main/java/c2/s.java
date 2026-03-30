package c2;

import e2.a;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f1596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d2.d f1597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f1598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e2.a f1599d;

    s(Executor executor, d2.d dVar, u uVar, e2.a aVar) {
        this.f1596a = executor;
        this.f1597b = dVar;
        this.f1598c = uVar;
        this.f1599d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d() {
        Iterator<u1.o> it = this.f1597b.F().iterator();
        while (it.hasNext()) {
            this.f1598c.a(it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f1599d.a(new a.InterfaceC0460a() { // from class: c2.r
            @Override // e2.a.InterfaceC0460a
            public final Object execute() {
                return this.f1595a.d();
            }
        });
    }

    public void c() {
        this.f1596a.execute(new Runnable() { // from class: c2.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f1594a.e();
            }
        });
    }
}
