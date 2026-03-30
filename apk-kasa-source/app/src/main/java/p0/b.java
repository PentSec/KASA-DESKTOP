package p0;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import p0.d;

/* JADX INFO: compiled from: DrawableCrossFadeTransition.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f86122b;

    public b(int i11, boolean z11) {
        this.f86121a = i11;
        this.f86122b = z11;
    }

    @Override // p0.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, d.a aVar) {
        Drawable drawableA = aVar.a();
        if (drawableA == null) {
            drawableA = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableA, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f86122b);
        transitionDrawable.startTransition(this.f86121a);
        aVar.c(transitionDrawable);
        return true;
    }
}
