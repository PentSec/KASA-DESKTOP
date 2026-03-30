package cn.ljp.swipemenu;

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

/* JADX INFO: loaded from: classes.dex */
public class SwipeMenuLayout extends ViewGroup {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static SwipeMenuLayout f2131z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f2135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2138g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2139i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private VelocityTracker f2140k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2141o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f2142p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f2143q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2144r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2145s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2146v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f2147w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f2148x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2149y;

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
            SwipeMenuLayout.a(SwipeMenuLayout.this);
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
            SwipeMenuLayout.this.h(true);
            SwipeMenuLayout.a(SwipeMenuLayout.this);
        }
    }

    public SwipeMenuLayout(Context context) {
        this(context, null);
    }

    static /* synthetic */ c.b a(SwipeMenuLayout swipeMenuLayout) {
        swipeMenuLayout.getClass();
        return null;
    }

    private void c(MotionEvent motionEvent) {
        if (this.f2140k == null) {
            this.f2140k = VelocityTracker.obtain();
        }
        this.f2140k.addMovement(motionEvent);
    }

    private void d() {
        ValueAnimator valueAnimator = this.f2143q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f2143q.cancel();
        }
        ValueAnimator valueAnimator2 = this.f2142p;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.f2142p.cancel();
    }

    private void g() {
        this.f2133b = ViewConfiguration.get(this.f2132a).getScaledTouchSlop();
        this.f2134c = ViewConfiguration.get(this.f2132a).getScaledMaximumFlingVelocity();
        setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(boolean z11) {
        setLongClickable(z11);
    }

    private void j() {
        VelocityTracker velocityTracker = this.f2140k;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f2140k.recycle();
            this.f2140k = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2138g = motionEvent.getRawX();
            getParent().requestDisallowInterceptTouchEvent(false);
            this.f2145s = false;
            SwipeMenuLayout swipeMenuLayout = f2131z;
            if (swipeMenuLayout != null) {
                if (swipeMenuLayout != this) {
                    swipeMenuLayout.e();
                    this.f2145s = this.f2146v;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 1 || action == 3) {
            this.f2141o = false;
            if (Math.abs(getScrollX()) == Math.abs(this.f2136e)) {
                if ((!this.f2148x || motionEvent.getX() >= this.f2136e) && (this.f2148x || motionEvent.getX() <= getMeasuredWidth() - this.f2136e)) {
                    e();
                    return true;
                }
                if (this.f2149y) {
                    e();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e() {
        f2131z = null;
        d();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getScrollX(), 0);
        this.f2143q = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new c());
        this.f2143q.addListener(new d());
        this.f2143q.setInterpolator(new AccelerateInterpolator());
        this.f2143q.setDuration(this.f2144r).start();
    }

    public void f() {
        h(false);
        d();
        f2131z = this;
        int[] iArr = new int[2];
        iArr[0] = getScrollX();
        iArr[1] = this.f2148x ? -this.f2136e : this.f2136e;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        this.f2142p = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new a());
        this.f2142p.addListener(new b());
        this.f2142p.setInterpolator(new OvershootInterpolator());
        this.f2142p.setDuration(this.f2144r).start();
    }

    public SwipeMenuLayout getCacheView() {
        return f2131z;
    }

    public void i() {
        if (getScrollX() != 0) {
            d();
            scrollTo(0, 0);
            f2131z = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        if (getScrollX() != 0) {
            i();
            f2131z = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f2147w) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2 && Math.abs(motionEvent.getRawX() - this.f2138g) >= this.f2133b) {
                h(false);
                return true;
            }
        } else {
            if (this.f2141o) {
                return true;
            }
            this.f2141o = true;
            this.f2139i = motionEvent.getPointerId(0);
            this.f2137f = motionEvent.getRawX();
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
                } else if (this.f2148x) {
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
        this.f2136e = 0;
        int childCount = getChildCount();
        int iMax = 0;
        int measuredWidth = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (i13 == 0) {
                    layoutParams.width = getMeasuredWidth();
                    this.f2135d = childAt;
                }
                measureChild(childAt, i11, i12);
                if (mode != 1073741824) {
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                }
                if (i13 == 0) {
                    measuredWidth = childAt.getMeasuredWidth();
                } else {
                    this.f2136e += childAt.getMeasuredWidth();
                }
            }
        }
        setMeasuredDimension(measuredWidth, Math.max(getMeasuredHeight(), iMax));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ljp.swipemenu.SwipeMenuLayout.onTouchEvent(android.view.MotionEvent):boolean");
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
        this.f2137f = 0.0f;
        this.f2138g = 0.0f;
        this.f2141o = false;
        this.f2144r = 300;
        this.f2145s = false;
        this.f2146v = true;
        this.f2147w = true;
        this.f2148x = false;
        this.f2149y = false;
        this.f2132a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.SwipeMenuLayout, i11, 0);
        this.f2147w = typedArrayObtainStyledAttributes.getBoolean(c.a.SwipeMenuLayout_isEnableSwipe, true);
        this.f2148x = typedArrayObtainStyledAttributes.getBoolean(c.a.SwipeMenuLayout_isEnableLeftMenu, false);
        this.f2146v = typedArrayObtainStyledAttributes.getBoolean(c.a.SwipeMenuLayout_isOpenChoke, true);
        this.f2149y = typedArrayObtainStyledAttributes.getBoolean(c.a.SwipeMenuLayout_isClickMenuAndClose, false);
        typedArrayObtainStyledAttributes.recycle();
        g();
    }
}
