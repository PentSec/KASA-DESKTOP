package x30;

import android.os.Handler;
import g40.c;
import i40.f;
import i40.i;

/* JADX INFO: compiled from: TAMEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g40.b f92456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f92457e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f92454b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92455c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f92453a = new Handler(w30.a.f91950a.getLooper());

    public b(g40.b bVar, c cVar) {
        this.f92456d = bVar;
        this.f92457e = cVar;
    }

    private d40.b l(d40.b bVar) {
        try {
            bVar.s(this.f92457e.a(bVar.e()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(d40.b bVar) {
        i.d(bVar);
        this.f92456d.g(l(bVar));
    }

    private void o(final d40.b bVar) {
        if (f.a()) {
            this.f92454b = System.currentTimeMillis();
            c cVar = this.f92457e;
            if (cVar != null && (cVar instanceof j40.f)) {
                bVar.r(((j40.f) cVar).e());
            }
            this.f92453a.post(new Runnable() { // from class: x30.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f92451a.n(bVar);
                }
            });
        }
    }

    public void b(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void c(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void d(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void e(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void f(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void g(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void h(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void i(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void j(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public void k(d40.b bVar) {
        if (this.f92455c) {
            o(bVar);
        }
    }

    public long m() {
        return this.f92454b;
    }

    public void p(boolean z11) {
        this.f92454b = 0L;
        this.f92455c = z11;
    }
}
