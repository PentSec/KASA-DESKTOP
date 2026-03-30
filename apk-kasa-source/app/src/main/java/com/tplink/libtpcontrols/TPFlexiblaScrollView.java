package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ScrollView;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes6.dex */
public class TPFlexiblaScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f68357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f68358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f68360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f68361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f68362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f68363g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f68364i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f68365k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f68366o;

    public TPFlexiblaScrollView(Context context) {
        super(context);
        this.f68357a = 0.35f;
        this.f68360d = new Rect();
        this.f68361e = false;
        this.f68362f = false;
        this.f68363g = true;
        this.f68364i = 0;
        this.f68365k = 0;
        this.f68366o = 0L;
    }

    private void h(final boolean z11, int i11) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, Math.min((i11 / 100) + 10, BR.onBoardingViewModel));
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.m0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f68849a.l(z11, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new a());
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(boolean z11, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (z11) {
            View view = this.f68358b;
            view.layout(view.getLeft(), this.f68360d.top + iIntValue, this.f68358b.getRight(), this.f68360d.bottom + iIntValue);
        } else {
            View view2 = this.f68358b;
            view2.layout(view2.getLeft(), this.f68360d.top - iIntValue, this.f68358b.getRight(), this.f68360d.bottom - iIntValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.f68360d.set(this.f68358b.getLeft(), this.f68358b.getTop(), this.f68358b.getRight(), this.f68358b.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        View view = this.f68358b;
        Rect rect = this.f68360d;
        view.layout(rect.left, rect.top - iIntValue, rect.right, rect.bottom - iIntValue);
        this.f68363g = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f68358b != null) {
            i(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void i(MotionEvent motionEvent) {
        if (this.f68361e) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f68359c = motionEvent.getRawY();
            this.f68362f = false;
            return;
        }
        if (action == 1) {
            this.f68362f = true;
            if (j()) {
                o();
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float f11 = this.f68359c;
        float rawY = motionEvent.getRawY();
        int i11 = (int) ((f11 - rawY) * this.f68357a);
        this.f68359c = rawY;
        if (k()) {
            int top = this.f68358b.getTop() - i11;
            View view = this.f68358b;
            view.layout(view.getLeft(), top, this.f68358b.getRight(), this.f68358b.getBottom() - i11);
        }
    }

    public boolean j() {
        return !this.f68360d.isEmpty();
    }

    public boolean k() {
        int measuredHeight = this.f68358b.getMeasuredHeight() - getHeight();
        int scrollY = getScrollY();
        return scrollY == 0 || scrollY == measuredHeight;
    }

    public void o() {
        this.f68363g = false;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f68360d.top - this.f68358b.getTop(), 0);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.n0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f69102a.n(valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new b());
        valueAnimatorOfInt.setDuration(Math.abs((this.f68360d.top - this.f68358b.getTop()) / 2) + 200);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.start();
        this.f68361e = true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            this.f68358b = childAt;
            childAt.post(new Runnable() { // from class: com.tplink.libtpcontrols.l0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f68848a.m();
                }
            });
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onOverScrolled(int i11, int i12, boolean z11, boolean z12) {
        super.onOverScrolled(i11, i12, z11, z12);
        if ((i12 == 0 || i12 == computeVerticalScrollRange() - getMeasuredHeight()) && this.f68362f) {
            this.f68362f = false;
            h(i12 == 0, Math.abs(((i12 - this.f68365k) * 1000) / ((int) (System.currentTimeMillis() - this.f68366o))));
        }
        this.f68365k = i12;
        this.f68366o = System.currentTimeMillis();
    }

    @Override // android.view.View
    protected void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
        getScrollY();
    }

    public TPFlexiblaScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68357a = 0.35f;
        this.f68360d = new Rect();
        this.f68361e = false;
        this.f68362f = false;
        this.f68363g = true;
        this.f68364i = 0;
        this.f68365k = 0;
        this.f68366o = 0L;
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            TPFlexiblaScrollView tPFlexiblaScrollView = TPFlexiblaScrollView.this;
            tPFlexiblaScrollView.f68362f = true;
            tPFlexiblaScrollView.o();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPFlexiblaScrollView tPFlexiblaScrollView = TPFlexiblaScrollView.this;
            tPFlexiblaScrollView.f68362f = true;
            tPFlexiblaScrollView.o();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            TPFlexiblaScrollView.this.f68358b.layout(TPFlexiblaScrollView.this.f68360d.left, TPFlexiblaScrollView.this.f68360d.top, TPFlexiblaScrollView.this.f68360d.right, TPFlexiblaScrollView.this.f68360d.bottom);
            TPFlexiblaScrollView.this.f68361e = false;
            TPFlexiblaScrollView.this.f68362f = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPFlexiblaScrollView.this.f68361e = false;
            TPFlexiblaScrollView.this.f68363g = true;
            TPFlexiblaScrollView.this.f68362f = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TPFlexiblaScrollView.this.f68361e = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    public TPFlexiblaScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68357a = 0.35f;
        this.f68360d = new Rect();
        this.f68361e = false;
        this.f68362f = false;
        this.f68363g = true;
        this.f68364i = 0;
        this.f68365k = 0;
        this.f68366o = 0L;
    }
}
