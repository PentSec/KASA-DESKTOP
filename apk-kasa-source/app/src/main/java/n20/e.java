package n20;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: CameraRegion.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83113d;

    public e() {
    }

    public int a() {
        return this.f83113d;
    }

    public int b() {
        return this.f83112c;
    }

    public int c() {
        return this.f83110a;
    }

    public int d() {
        return this.f83111b;
    }

    public void e(int i11) {
        this.f83113d = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        e eVar = (e) obj;
        return eVar.f83110a == this.f83110a && eVar.f83111b == this.f83111b && eVar.f83112c == this.f83112c && eVar.f83113d == this.f83113d;
    }

    public void f(int i11) {
        this.f83112c = i11;
    }

    public void g(int i11) {
        this.f83110a = i11;
    }

    public void h(int i11) {
        this.f83111b = i11;
    }

    public int hashCode() {
        return (((((this.f83110a * 31) + this.f83111b) * 31) + this.f83112c) * 31) + this.f83113d;
    }

    public e(int i11, int i12, int i13, int i14) {
        this.f83110a = i11;
        this.f83111b = i12;
        this.f83112c = i13;
        this.f83113d = i14;
    }
}
