package v;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import v.a;

/* JADX INFO: compiled from: DimensionChangeListener.java */
/* JADX INFO: loaded from: classes.dex */
class b extends a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewGroup.LayoutParams f91002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.C0756a f91003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a.C0756a f91004d;

    b(View view) {
        super(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        this.f91002b = layoutParams;
        if (layoutParams == null) {
            throw new IllegalStateException("View does not have layout params yet.");
        }
    }

    private int c() {
        int i11 = this.f91002b.height;
        if (i11 > 0) {
            return i11;
        }
        if (b()) {
            return this.f90998a.get().getHeight();
        }
        return 0;
    }

    private int d() {
        int i11 = this.f91002b.width;
        if (i11 > 0) {
            return i11;
        }
        if (b()) {
            return this.f90998a.get().getWidth();
        }
        return 0;
    }

    public void e(int i11) {
        this.f91004d = new a.C0756a(c(), i11);
    }

    public void f(int i11) {
        this.f91003c = new a.C0756a(d(), i11);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (b()) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            if (this.f91003c != null) {
                this.f91002b.width = (int) a(r0.f90999a, r0.f91000b, animatedFraction);
            }
            if (this.f91004d != null) {
                this.f91002b.height = (int) a(r0.f90999a, r0.f91000b, animatedFraction);
            }
            this.f90998a.get().requestLayout();
        }
    }
}
