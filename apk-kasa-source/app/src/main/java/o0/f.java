package o0;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p0.d;

/* JADX INFO: compiled from: ImageViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<Z> extends l<ImageView, Z> implements d.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Animatable f83756k;

    public f(ImageView imageView) {
        super(imageView);
    }

    private void n(@Nullable Z z11) {
        if (!(z11 instanceof Animatable)) {
            this.f83756k = null;
            return;
        }
        Animatable animatable = (Animatable) z11;
        this.f83756k = animatable;
        animatable.start();
    }

    private void p(@Nullable Z z11) {
        o(z11);
        n(z11);
    }

    @Override // p0.d.a
    @Nullable
    public Drawable a() {
        return ((ImageView) this.f83763b).getDrawable();
    }

    @Override // o0.l, o0.a, o0.k
    public void b(@Nullable Drawable drawable) {
        super.b(drawable);
        Animatable animatable = this.f83756k;
        if (animatable != null) {
            animatable.stop();
        }
        p(null);
        c(drawable);
    }

    @Override // p0.d.a
    public void c(Drawable drawable) {
        ((ImageView) this.f83763b).setImageDrawable(drawable);
    }

    @Override // o0.l, o0.a, o0.k
    public void e(@Nullable Drawable drawable) {
        super.e(drawable);
        p(null);
        c(drawable);
    }

    @Override // o0.k
    public void h(@NonNull Z z11, @Nullable p0.d<? super Z> dVar) {
        if (dVar == null || !dVar.a(z11, this)) {
            p(z11);
        } else {
            n(z11);
        }
    }

    @Override // o0.a, o0.k
    public void k(@Nullable Drawable drawable) {
        super.k(drawable);
        p(null);
        c(drawable);
    }

    protected abstract void o(@Nullable Z z11);

    @Override // o0.a, l0.f
    public void onStart() {
        Animatable animatable = this.f83756k;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // o0.a, l0.f
    public void onStop() {
        Animatable animatable = this.f83756k;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
