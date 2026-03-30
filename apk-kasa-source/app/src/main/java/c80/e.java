package c80;

/* JADX INFO: compiled from: PatProgram.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1770c;

    public int a() {
        return this.f1770c & 8191;
    }

    public int b() {
        return this.f1768a & 65535;
    }

    public int c() {
        return this.f1769b & 7;
    }

    public void d(int programMapPID) {
        this.f1770c = programMapPID & 8191;
    }

    public void e(int programNumber) {
        this.f1768a = programNumber & 65535;
    }

    public void f(int reserved3) {
        this.f1769b = reserved3 & 7;
    }
}
