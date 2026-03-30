package o;

/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f83738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f83739b;

    public d(float f11, float f12) {
        this.f83738a = f11;
        this.f83739b = f12;
    }

    public boolean a(float f11, float f12) {
        return this.f83738a == f11 && this.f83739b == f12;
    }

    public float b() {
        return this.f83738a;
    }

    public float c() {
        return this.f83739b;
    }

    public void d(float f11, float f12) {
        this.f83738a = f11;
        this.f83739b = f12;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
