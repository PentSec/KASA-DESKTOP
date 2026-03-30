package x40;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: MediaEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f92488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f92489b = false;

    public f(T content) {
        if (content == null) {
            throw new IllegalArgumentException("null values in Event are not allowed.");
        }
        this.f92488a = content;
    }

    @Nullable
    public T a() {
        if (this.f92489b) {
            return null;
        }
        this.f92489b = true;
        return this.f92488a;
    }

    public T b() {
        return this.f92488a;
    }
}
