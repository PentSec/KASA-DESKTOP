package hf;

import android.graphics.PointF;

/* JADX INFO: compiled from: Coordinate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f77247b;

    public a(int i11, float f11, float f12) {
        this.f77246a = i11;
        this.f77247b = new PointF(f11, f12);
    }

    public void a(float f11) {
        this.f77247b.x -= f11;
    }

    public void b(float f11) {
        this.f77247b.y -= f11;
    }

    public float c() {
        return this.f77247b.x;
    }

    public float d() {
        return this.f77247b.y;
    }

    public void e(float f11) {
        this.f77247b.x += f11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f77247b.equals(((a) obj).f77247b);
    }

    public void f(float f11) {
        this.f77247b.y += f11;
    }

    public int hashCode() {
        return this.f77247b.hashCode();
    }

    public String toString() {
        return "Coordinate{id=" + this.f77246a + ", point=" + this.f77247b + '}';
    }
}
