package t6;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewPropertyAnimatorICS.java */
/* JADX INFO: loaded from: classes3.dex */
class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<ViewPropertyAnimator> f89944b;

    d(View view) {
        this.f89944b = new WeakReference<>(view.animate());
    }

    @Override // t6.b
    public b b(long j11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f89944b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setDuration(j11);
        }
        return this;
    }

    @Override // t6.b
    public b c(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f89944b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationY(f11);
        }
        return this;
    }
}
