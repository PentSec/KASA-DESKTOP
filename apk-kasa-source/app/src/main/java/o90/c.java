package o90;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: KasaLocalContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends h90.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicBoolean f83998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f83999j;

    public c(m90.a cloudInfo, String clientHwaddr, String clientType) {
        super(cloudInfo, clientHwaddr, clientType);
        this.f83998i = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.f83999j.i();
        if (!this.f83999j.d()) {
            v70.d.c("LOCAL_CONTEXT", "local connection failure");
            this.f77107f.a();
        } else {
            v70.d.c("LOCAL_CONTEXT", "local connection success");
            this.f77107f.c();
            this.f83999j.j();
        }
    }

    @Override // h90.a
    public void b(m90.b device, int streamType, int resolution) {
        d dVar = new d(this.f77106e, this.f77103b);
        this.f83999j = dVar;
        dVar.h(this.f77105d);
        this.f83999j.g(this.f77107f);
        n90.b.a(new Runnable() { // from class: o90.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f83997a.l();
            }
        });
    }

    @Override // h90.a
    public void e() {
        d dVar = this.f83999j;
        if (dVar != null) {
            dVar.b();
        }
        this.f83998i.set(true);
    }

    @Override // h90.a
    public void g(byte[] data) {
        this.f83999j.f(data);
    }
}
