package b40;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseTimer.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends e implements g40.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<g40.e> f1004c;

    public a(long j11, long j12) {
        super(j11, j12);
        this.f1004c = new ArrayList();
    }

    @Override // g40.d
    public void a() {
        l();
    }

    @Override // g40.d
    public void b(g40.e eVar) {
        if (eVar != null) {
            synchronized (this.f1004c) {
                this.f1004c.add(eVar);
            }
        }
    }

    @Override // g40.d
    public void c() {
        h();
    }

    @Override // g40.d
    public void d() {
        h();
        l();
    }

    @Override // g40.d
    public void e(g40.e eVar) {
        if (eVar != null) {
            synchronized (this.f1004c) {
                this.f1004c.remove(eVar);
            }
        }
    }

    @Override // b40.e
    public void k() {
        for (g40.e eVar : this.f1004c) {
            if (eVar != null) {
                eVar.a();
            }
        }
    }
}
