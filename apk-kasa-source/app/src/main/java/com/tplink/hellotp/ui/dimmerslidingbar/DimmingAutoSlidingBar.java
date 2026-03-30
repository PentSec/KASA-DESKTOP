package com.tplink.hellotp.ui.dimmerslidingbar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DimmingAutoSlidingBar extends RelativeLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f22541w = DimmerSlidingBar.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f22542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClipDrawable f22543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClipDrawable f22544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ClipDrawable f22545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ClipDrawable f22546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ClipDrawable f22547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f22548g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f22549i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f22550k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f22551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f22553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f22554r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f22555s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueAnimator f22556v;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DimmingAutoSlidingBar.this.i(fFloatValue);
            DimmingAutoSlidingBar.this.p(fFloatValue);
        }
    }

    public interface c {
        void Gb();
    }

    public DimmingAutoSlidingBar(Context context) {
        super(context);
    }

    private float e(float f11) {
        return (f11 - this.f22554r) / this.f22555s;
    }

    private float f(float f11) {
        return (f11 - this.f22551o) / this.f22552p;
    }

    private int g(float f11) {
        return (int) (f11 * 10000.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(float f11) {
        if (f11 < this.f22554r) {
            n();
            l();
            return;
        }
        if (f11 < this.f22553q) {
            n();
            j(e(f11));
        } else if (f11 < this.f22551o) {
            n();
            k();
        } else if (f11 < this.f22550k) {
            o(f(f11));
            k();
        } else {
            m();
            k();
        }
    }

    private void j(float f11) {
        this.f22546e.setLevel(g(f11));
        this.f22547f.setLevel(g(1.0f - f11));
    }

    private void k() {
        this.f22546e.setLevel(g(0.0f));
        this.f22547f.setLevel(g(1.0f));
    }

    private void l() {
        this.f22546e.setLevel(g(1.0f));
        this.f22547f.setLevel(g(0.0f));
    }

    private void m() {
        this.f22544c.setLevel(g(0.0f));
        this.f22545d.setLevel(g(1.0f));
    }

    private void n() {
        this.f22544c.setLevel(g(1.0f));
        this.f22545d.setLevel(g(0.0f));
    }

    private void o(float f11) {
        this.f22544c.setLevel(g(f11));
        this.f22545d.setLevel(g(f11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(float f11) {
        this.f22543b.setLevel(g(f11));
    }

    public void h() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(3000L);
        this.f22556v = duration;
        duration.addUpdateListener(new a());
        this.f22556v.addListener(new b());
        this.f22556v.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f22556v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22543b = (ClipDrawable) ((ImageView) findViewById(i.dimmer_sliding_bar)).getDrawable();
        this.f22544c = (ClipDrawable) ((ImageView) findViewById(i.increase_value_button_light)).getDrawable();
        ImageView imageView = (ImageView) findViewById(i.increase_value_button_dark);
        this.f22548g = imageView;
        this.f22545d = (ClipDrawable) imageView.getDrawable();
        this.f22546e = (ClipDrawable) ((ImageView) findViewById(i.decrease_value_button_light)).getDrawable();
        ImageView imageView2 = (ImageView) findViewById(i.decrease_value_button_dark);
        this.f22549i = imageView2;
        this.f22547f = (ClipDrawable) imageView2.getDrawable();
        n();
        l();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        float height = getHeight();
        this.f22550k = (r1 - this.f22548g.getTop()) / height;
        float bottom = (r1 - this.f22548g.getBottom()) / height;
        this.f22551o = bottom;
        this.f22552p = this.f22550k - bottom;
        this.f22553q = (r1 - this.f22549i.getTop()) / height;
        float bottom2 = (r1 - this.f22549i.getBottom()) / height;
        this.f22554r = bottom2;
        this.f22555s = this.f22553q - bottom2;
    }

    public void setDimmerAutoSlidingBarListener(c cVar) {
        this.f22542a = cVar;
    }

    public DimmingAutoSlidingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DimmingAutoSlidingBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            new Handler().postDelayed(new a(), 1000L);
        }

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DimmingAutoSlidingBar.this.f22556v.removeAllListeners();
                DimmingAutoSlidingBar.this.f22556v.addListener(new C0354a());
                DimmingAutoSlidingBar.this.f22556v.reverse();
            }

            /* JADX INFO: renamed from: com.tplink.hellotp.ui.dimmerslidingbar.DimmingAutoSlidingBar$b$a$a, reason: collision with other inner class name */
            class C0354a implements Animator.AnimatorListener {
                C0354a() {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    DimmingAutoSlidingBar.this.f22556v.cancel();
                    if (DimmingAutoSlidingBar.this.f22542a != null) {
                        DimmingAutoSlidingBar.this.f22542a.Gb();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
