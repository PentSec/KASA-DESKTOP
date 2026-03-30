package com.tplink.iot.view.ipcamera.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;

/* JADX INFO: loaded from: classes5.dex */
public class SwipeMenuLayout extends ViewGroup {
    private static SwipeMenuLayout B;
    private e A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f54922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f54924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f54925g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54926i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private VelocityTracker f54927k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54928o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f54929p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f54930q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f54931r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f54932s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f54933v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f54934w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f54935x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f54936y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f54937z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeMenuLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (SwipeMenuLayout.this.A != null) {
                SwipeMenuLayout.this.A.a(true);
            }
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeMenuLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            SwipeMenuLayout.this.j(true);
            if (SwipeMenuLayout.this.A != null) {
                SwipeMenuLayout.this.A.a(false);
            }
        }
    }

    public interface e {
        void a(boolean z11);
    }

    public SwipeMenuLayout(Context context) {
        this(context, null);
    }

    private void d(MotionEvent motionEvent) {
        if (this.f54927k == null) {
            this.f54927k = VelocityTracker.obtain();
        }
        this.f54927k.addMovement(motionEvent);
    }

    private void e() {
        ValueAnimator valueAnimator = this.f54930q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f54930q.cancel();
        }
        ValueAnimator valueAnimator2 = this.f54929p;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.f54929p.cancel();
    }

    private void h() {
        this.f54920b = ViewConfiguration.get(this.f54919a).getScaledTouchSlop();
        this.f54921c = ViewConfiguration.get(this.f54919a).getScaledMaximumFlingVelocity();
        setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(boolean z11) {
        this.f54933v = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z11) {
        setLongClickable(z11);
    }

    private void l() {
        VelocityTracker velocityTracker = this.f54927k;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f54927k.recycle();
            this.f54927k = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f54925g = motionEvent.getRawX();
            getParent().requestDisallowInterceptTouchEvent(false);
            this.f54933v = false;
            SwipeMenuLayout swipeMenuLayout = B;
            if (swipeMenuLayout != null) {
                if (swipeMenuLayout != this) {
                    swipeMenuLayout.m(new e() { // from class: ow.a
                        @Override // com.tplink.iot.view.ipcamera.widget.SwipeMenuLayout.e
                        public final void a(boolean z11) {
                            this.f86081a.i(z11);
                        }
                    });
                    B.f();
                    this.f54933v = this.f54934w;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 1 || action == 3) {
            this.f54928o = false;
            if (Math.abs(getScrollX()) == Math.abs(this.f54923e) && (((this.f54936y && motionEvent.getX() < this.f54923e) || (!this.f54936y && motionEvent.getX() > getMeasuredWidth() - this.f54923e)) && this.f54937z)) {
                f();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void f() {
        B = null;
        e();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getScrollX(), 0);
        this.f54930q = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new c());
        this.f54930q.addListener(new d());
        this.f54930q.setInterpolator(new AccelerateInterpolator());
        this.f54930q.setDuration(this.f54932s).start();
    }

    public void g() {
        j(false);
        e();
        B = this;
        int[] iArr = new int[2];
        iArr[0] = getScrollX();
        iArr[1] = this.f54936y ? -this.f54923e : this.f54923e;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.f54929p = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new a());
        this.f54929p.addListener(new b());
        this.f54929p.setInterpolator(new OvershootInterpolator());
        this.f54929p.setDuration(this.f54931r).start();
    }

    public SwipeMenuLayout getCacheView() {
        return B;
    }

    public void k() {
        if (getScrollX() != 0) {
            e();
            scrollTo(0, 0);
            B = null;
        }
    }

    public SwipeMenuLayout m(e eVar) {
        this.A = eVar;
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        if (getScrollX() != 0) {
            k();
            B = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f54935x) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2 && Math.abs(motionEvent.getRawX() - this.f54925g) >= this.f54920b) {
                j(false);
                return true;
            }
        } else {
            if (this.f54928o) {
                return true;
            }
            this.f54928o = true;
            this.f54926i = motionEvent.getPointerId(0);
            this.f54924f = motionEvent.getRawX();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int measuredWidth;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i15 = 0;
        int measuredWidth2 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                if (i16 == 0) {
                    childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                    measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                } else if (this.f54936y) {
                    childAt.layout(measuredWidth2 - childAt.getMeasuredWidth(), paddingTop, measuredWidth2, childAt.getMeasuredHeight() + paddingTop);
                    measuredWidth2 -= childAt.getMeasuredWidth();
                } else {
                    childAt.layout(i15, paddingTop, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + paddingTop);
                    measuredWidth = childAt.getMeasuredWidth();
                }
                i15 += measuredWidth;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        this.f54923e = 0;
        int childCount = getChildCount();
        int iMax = 0;
        int measuredWidth = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (i13 == 0) {
                    layoutParams.width = getMeasuredWidth();
                    this.f54922d = childAt;
                }
                measureChild(childAt, i11, i12);
                if (mode != 1073741824) {
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                }
                if (i13 == 0) {
                    measuredWidth = childAt.getMeasuredWidth();
                } else {
                    this.f54923e += childAt.getMeasuredWidth();
                }
            }
        }
        int iMax2 = Math.max(getMeasuredHeight(), iMax);
        setMeasuredDimension(measuredWidth, iMax2);
        if (childCount > 1) {
            for (int i14 = 1; i14 < childCount; i14++) {
                View childAt2 = getChildAt(i14);
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().width, 1073741824), View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.widget.SwipeMenuLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performLongClick() {
        if (getScrollX() != 0) {
            return true;
        }
        return super.performLongClick();
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f54924f = 0.0f;
        this.f54925g = 0.0f;
        this.f54928o = false;
        this.f54931r = 200;
        this.f54932s = 100;
        this.f54933v = false;
        this.f54934w = true;
        this.f54935x = true;
        this.f54936y = false;
        this.f54937z = false;
        this.f54919a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.SwipeMenuLayout, i11, 0);
        this.f54935x = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f54936y = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f54934w = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.f54937z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        h();
    }
}
