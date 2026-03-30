package r10;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes6.dex */
public class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f87433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f87434b = false;

    public b(T t11) {
        if (t11 == null) {
            throw new IllegalArgumentException("null values in Event are not allowed.");
        }
        this.f87433a = t11;
    }

    @Nullable
    public T a() {
        if (this.f87434b) {
            return null;
        }
        this.f87434b = true;
        return this.f87433a;
    }

    public boolean b() {
        return this.f87434b;
    }

    public T c() {
        return this.f87433a;
    }
}
