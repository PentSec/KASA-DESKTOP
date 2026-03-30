package w30;

import android.app.Application;

/* JADX INFO: compiled from: TPAContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f91981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f91982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n7.b f91983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f91984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f91985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f91986f;

    /* JADX INFO: compiled from: TPAContext.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f91987a = new g();

        public g a() {
            return this.f91987a;
        }

        public b b(String str) {
            this.f91987a.g(str);
            return this;
        }

        public b c(Application application) {
            this.f91987a.h(application);
            return this;
        }

        public b d(boolean z11) {
            this.f91987a.i(z11);
            return this;
        }

        public b e(String str) {
            this.f91987a.j(str);
            return this;
        }

        public b f(n7.b bVar) {
            this.f91987a.k(bVar);
            return this;
        }

        public b g(String str) {
            this.f91987a.l(str);
            return this;
        }
    }

    public String a() {
        return this.f91984d;
    }

    public Application b() {
        return this.f91981a;
    }

    public String c() {
        return this.f91985e;
    }

    public n7.b d() {
        return this.f91983c;
    }

    public String e() {
        return this.f91982b;
    }

    public boolean f() {
        return this.f91986f;
    }

    public void g(String str) {
        this.f91984d = str;
    }

    public void h(Application application) {
        this.f91981a = application;
    }

    public void i(boolean z11) {
        this.f91986f = z11;
    }

    public void j(String str) {
        this.f91985e = str;
    }

    public void k(n7.b bVar) {
        this.f91983c = bVar;
    }

    public void l(String str) {
        this.f91982b = str;
    }

    private g() {
    }
}
