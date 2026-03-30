package b2;

import c2.u;
import e2.a;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import u1.o;
import u1.t;
import v1.k;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f964f = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v1.d f967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d2.d f968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e2.a f969e;

    public c(Executor executor, v1.d dVar, u uVar, d2.d dVar2, e2.a aVar) {
        this.f966b = executor;
        this.f967c = dVar;
        this.f965a = uVar;
        this.f968d = dVar2;
        this.f969e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(o oVar, u1.i iVar) {
        this.f968d.Y(oVar, iVar);
        this.f965a.a(oVar, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(final o oVar, s1.g gVar, u1.i iVar) {
        try {
            k kVar = this.f967c.get(oVar.b());
            if (kVar == null) {
                String str = String.format("Transport backend '%s' is not registered", oVar.b());
                f964f.warning(str);
                gVar.a(new IllegalArgumentException(str));
            } else {
                final u1.i iVarA = kVar.a(iVar);
                this.f969e.a(new a.InterfaceC0460a() { // from class: b2.b
                    @Override // e2.a.InterfaceC0460a
                    public final Object execute() {
                        return this.f961a.d(oVar, iVarA);
                    }
                });
                gVar.a(null);
            }
        } catch (Exception e11) {
            f964f.warning("Error scheduling event " + e11.getMessage());
            gVar.a(e11);
        }
    }

    @Override // b2.e
    public void a(final o oVar, final u1.i iVar, final s1.g gVar) {
        this.f966b.execute(new Runnable() { // from class: b2.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f957a.e(oVar, gVar, iVar);
            }
        });
    }
}
