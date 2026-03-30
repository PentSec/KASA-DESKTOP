package o;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: LottieValueCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<T> f83735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private g.a<?, ?> f83736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    protected T f83737c;

    public c() {
        this.f83735a = new b<>();
        this.f83737c = null;
    }

    @Nullable
    public T a(b<T> bVar) {
        return this.f83737c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T b(float f11, float f12, T t11, T t12, float f13, float f14, float f15) {
        return a(this.f83735a.a(f11, f12, t11, t12, f13, f14, f15));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void c(@Nullable g.a<?, ?> aVar) {
        this.f83736b = aVar;
    }

    public c(@Nullable T t11) {
        this.f83735a = new b<>();
        this.f83737c = t11;
    }
}
