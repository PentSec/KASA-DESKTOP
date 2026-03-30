package p20;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes6.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f86215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86216b;

    public a(T t11) {
        this.f86216b = false;
        if (t11 == null) {
            throw new IllegalArgumentException("null values in Event are not allowed.");
        }
        this.f86215a = t11;
    }

    @Nullable
    public T a() {
        if (this.f86216b) {
            return null;
        }
        this.f86216b = true;
        return this.f86215a;
    }

    public boolean b() {
        return this.f86216b;
    }

    public T c() {
        return this.f86215a;
    }

    public a(T t11, boolean z11) {
        this.f86216b = false;
        if (t11 != null) {
            this.f86215a = t11;
            this.f86216b = z11;
            return;
        }
        throw new IllegalArgumentException("null values in Event are not allowed.");
    }
}
