package com.tplink.hellotp.ui.tab.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import com.tplink.hellotp.ui.tab.impl.b;

/* JADX INFO: compiled from: ValueAnimatorCompatImplHoneycombMr1.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends b.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ValueAnimator f22932a = new ValueAnimator();

    /* JADX INFO: compiled from: ValueAnimatorCompatImplHoneycombMr1.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.g.InterfaceC0357b f22933a;

        a(b.g.InterfaceC0357b interfaceC0357b) {
            this.f22933a = interfaceC0357b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f22933a.a();
        }
    }

    /* JADX INFO: compiled from: ValueAnimatorCompatImplHoneycombMr1.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.g.a f22935a;

        b(b.g.a aVar) {
            this.f22935a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f22935a.onAnimationCancel();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f22935a.onAnimationEnd();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f22935a.a();
        }
    }

    c() {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void a() {
        this.f22932a.cancel();
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public float b() {
        return this.f22932a.getAnimatedFraction();
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public int c() {
        return ((Integer) this.f22932a.getAnimatedValue()).intValue();
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public long d() {
        return this.f22932a.getDuration();
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public boolean e() {
        return this.f22932a.isRunning();
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void f(int i11) {
        this.f22932a.setDuration(i11);
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void g(float f11, float f12) {
        this.f22932a.setFloatValues(f11, f12);
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void h(int i11, int i12) {
        this.f22932a.setIntValues(i11, i12);
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void i(Interpolator interpolator) {
        this.f22932a.setInterpolator(interpolator);
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void j(b.g.a aVar) {
        this.f22932a.addListener(new b(aVar));
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void k(b.g.InterfaceC0357b interfaceC0357b) {
        this.f22932a.addUpdateListener(new a(interfaceC0357b));
    }

    @Override // com.tplink.hellotp.ui.tab.impl.b.g
    public void l() {
        this.f22932a.start();
    }
}
