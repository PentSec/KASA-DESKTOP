package r0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: MultiClassKey.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f87426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f87427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f87428c;

    public h() {
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f87426a = cls;
        this.f87427b = cls2;
        this.f87428c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f87426a.equals(hVar.f87426a) && this.f87427b.equals(hVar.f87427b) && j.d(this.f87428c, hVar.f87428c);
    }

    public int hashCode() {
        int iHashCode = ((this.f87426a.hashCode() * 31) + this.f87427b.hashCode()) * 31;
        Class<?> cls = this.f87428c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f87426a + ", second=" + this.f87427b + '}';
    }

    public h(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
