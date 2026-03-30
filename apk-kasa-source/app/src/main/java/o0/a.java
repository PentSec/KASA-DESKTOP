package o0;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: BaseTarget.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class a<Z> implements k<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bumptech.glide.request.d f83740a;

    @Override // o0.k
    @Nullable
    public com.bumptech.glide.request.d getRequest() {
        return this.f83740a;
    }

    @Override // o0.k
    public void i(@Nullable com.bumptech.glide.request.d dVar) {
        this.f83740a = dVar;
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
    public void b(@Nullable Drawable drawable) {
    }

    @Override // o0.k
    public void e(@Nullable Drawable drawable) {
    }

    @Override // o0.k
    public void k(@Nullable Drawable drawable) {
    }
}
