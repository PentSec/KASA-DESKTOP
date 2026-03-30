package gn;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: ViewPropertyObjectAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v.c f76735a;

    private c(v.c cVar) {
        this.f76735a = cVar;
    }

    public static c c(View view) {
        return new c(v.c.e(view));
    }

    public c a(Animator.AnimatorListener animatorListener) {
        this.f76735a.c(animatorListener);
        return this;
    }

    public c b(float f11) {
        this.f76735a.d(f11);
        return this;
    }

    @SuppressLint({"NewApi"})
    public ObjectAnimator d() {
        return this.f76735a.h();
    }

    public c e(int i11) {
        this.f76735a.j(i11);
        return this;
    }

    public c f(float f11) {
        this.f76735a.m(f11);
        return this;
    }

    public c g(float f11) {
        this.f76735a.n(f11);
        return this;
    }

    public c h(long j11) {
        this.f76735a.o(j11);
        return this;
    }

    public c i(Interpolator interpolator) {
        this.f76735a.p(interpolator);
        return this;
    }

    public void j() {
        this.f76735a.q();
    }

    public c k(int i11) {
        this.f76735a.r(i11);
        return this;
    }

    public c l(Runnable runnable) {
        this.f76735a.s(runnable);
        return this;
    }

    public c m(Runnable runnable) {
        this.f76735a.t(runnable);
        return this;
    }
}
