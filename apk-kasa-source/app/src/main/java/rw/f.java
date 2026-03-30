package rw;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import androidx.annotation.RequiresApi;
import rw.e;

/* JADX INFO: compiled from: ValueAnimatorCompatImplHoneycombMr1.java */
/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(12)
@TargetApi(12)
class f extends e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ValueAnimator f88493a = new ValueAnimator();

    /* JADX INFO: compiled from: ValueAnimatorCompatImplHoneycombMr1.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e.d.a f88494a;

        a(e.d.a aVar) {
            this.f88494a = aVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f88494a.a();
        }
    }

    f() {
    }

    @Override // rw.e.d
    public void a(e.d.a aVar) {
        this.f88493a.addUpdateListener(new a(aVar));
    }

    @Override // rw.e.d
    public void b() {
        this.f88493a.cancel();
    }

    @Override // rw.e.d
    public float c() {
        return ((Float) this.f88493a.getAnimatedValue()).floatValue();
    }

    @Override // rw.e.d
    public boolean d() {
        return this.f88493a.isRunning();
    }

    @Override // rw.e.d
    public void e(long j11) {
        this.f88493a.setDuration(j11);
    }

    @Override // rw.e.d
    public void f(float f11, float f12) {
        this.f88493a.setFloatValues(f11, f12);
    }

    @Override // rw.e.d
    public void g(Interpolator interpolator) {
        this.f88493a.setInterpolator(interpolator);
    }

    @Override // rw.e.d
    public void h() {
        this.f88493a.start();
    }
}
