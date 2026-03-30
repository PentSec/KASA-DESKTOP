package tk;

/* JADX INFO: compiled from: ConnectingToDeviceStateModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f90147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f90148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f90149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f90150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f90151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f90152f;

    public boolean a() {
        return this.f90147a;
    }

    public boolean b() {
        return this.f90148b;
    }

    public boolean c() {
        return (this.f90149c || a()) ? false : true;
    }

    public boolean d() {
        return this.f90150d;
    }

    public boolean e() {
        return this.f90151e;
    }

    public void f() {
        this.f90149c = true;
    }

    public void g() {
        this.f90151e = true;
    }

    public void h(com.tplink.hellotp.features.onboarding.b bVar) {
        boolean z11 = false;
        this.f90147a = bVar.i0() != null;
        this.f90148b = bVar.getData() != null;
        if (this.f90147a) {
            this.f90149c = true;
        }
        boolean z12 = bVar.j0() != null;
        this.f90152f = z12;
        if (this.f90147a && this.f90148b && z12) {
            z11 = true;
        }
        this.f90150d = z11;
    }

    public void i() {
        this.f90147a = false;
        this.f90148b = false;
        this.f90149c = false;
        this.f90150d = false;
        this.f90151e = false;
        this.f90152f = false;
    }
}
