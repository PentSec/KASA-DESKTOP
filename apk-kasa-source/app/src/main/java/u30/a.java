package u30;

import b40.f;
import w30.e;
import x30.b;

/* JADX INFO: compiled from: TAMBackground.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends s30.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f90603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f90604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f90605d;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f90603b = true;
        this.f90605d = true;
        this.f90604c = bVar;
    }

    private void b() {
        d40.b bVarA = f40.a.a(new f40.b("enter_background", this.f88681a));
        if (bVarA != null) {
            this.f90604c.e(bVarA);
        }
    }

    private void c() {
        d40.b bVarA = f40.a.a(new f40.b("enter_foreground", this.f88681a));
        if (bVarA != null) {
            this.f90604c.f(bVarA);
        }
    }

    private void e() {
        b40.b.m().c();
    }

    private void f() {
        f.m().c();
    }

    private void g() {
        if ((System.currentTimeMillis() - this.f90604c.m()) / 1000 > 1800) {
            d();
        }
    }

    private void j() {
        b40.b.m().d();
    }

    private void k() {
        f.m().d();
    }

    public void d() {
        w30.f.a().c();
        d40.b bVarA = f40.a.a(new f40.b("session_start", this.f88681a));
        if (bVarA != null) {
            this.f90604c.j(bVarA);
        }
    }

    public void h() {
        this.f90603b = false;
        this.f90605d = true;
        b();
        v30.a.a().b("bg");
        f();
        e();
    }

    public void i() {
        if (this.f90605d) {
            return;
        }
        v30.a.a().b("timer");
    }

    public void l() {
        this.f90605d = false;
        if (this.f90603b) {
            return;
        }
        g();
        c();
        k();
        j();
    }
}
