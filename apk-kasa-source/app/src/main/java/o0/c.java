package o0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f83741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private com.bumptech.glide.request.d f83743c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // o0.k
    public final void g(@NonNull j jVar) {
        jVar.d(this.f83741a, this.f83742b);
    }

    @Override // o0.k
    @Nullable
    public final com.bumptech.glide.request.d getRequest() {
        return this.f83743c;
    }

    @Override // o0.k
    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        this.f83743c = dVar;
    }

    public c(int i11, int i12) {
        if (r0.j.u(i11, i12)) {
            this.f83741a = i11;
            this.f83742b = i12;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i11 + " and height: " + i12);
    }

    @Override // l0.f
    public void onDestroy() {
    }

    @Override // l0.f
    public void onStart() {
    }

    @Override // l0.f
    public void onStop() {
    }

    @Override // o0.k
    public final void d(@NonNull j jVar) {
    }

    @Override // o0.k
    public void e(@Nullable Drawable drawable) {
    }

    @Override // o0.k
    public void k(@Nullable Drawable drawable) {
    }
}
