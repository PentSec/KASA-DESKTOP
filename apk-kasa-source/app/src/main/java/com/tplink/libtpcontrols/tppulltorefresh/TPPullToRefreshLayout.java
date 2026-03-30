package com.tplink.libtpcontrols.tppulltorefresh;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpcontrols.k;
import com.tplink.libtpcontrols.n;
import g60.d;
import java.util.Timer;

/* JADX INFO: loaded from: classes6.dex */
public class TPPullToRefreshLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f69294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f69295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f69296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f69297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f69298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPCircleProgressBar f69299g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f69300i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f69301k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f69302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Timer f69303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f69304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f69305r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f69306s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f69307v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f69308w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f69309x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f69310y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ValueAnimator f69311z;

    public TPPullToRefreshLayout(@NonNull Context context) {
        this(context, null, -1);
    }

    private boolean i(View view) {
        return view.canScrollVertically(-1);
    }

    private boolean j(ViewGroup viewGroup) {
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (i(childAt)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && j((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    private int k(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void l() {
        float f11 = this.f69306s;
        if (f11 < this.f69305r) {
            m();
            return;
        }
        this.f69307v = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, this.f69304q);
        valueAnimatorOfFloat.setDuration((long) (((double) (this.f69306s - this.f69304q)) * 0.6d));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: g60.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f76374a.p(valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        valueAnimatorOfFloat.addListener(new a());
    }

    private void m() {
        ValueAnimator valueAnimator = this.f69311z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f69306s, -this.f69309x);
        this.f69311z = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.f69311z.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: g60.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f76376a.q(valueAnimator2);
            }
        });
        this.f69311z.addListener(new b());
        this.f69311z.start();
    }

    private void n(Context context, AttributeSet attributeSet) {
        this.f69309x = k(54.0f);
        this.f69310y = k(24.0f);
        this.f69299g = new TPCircleProgressBar(getContext());
        ImageView imageView = new ImageView(context);
        this.f69300i = imageView;
        imageView.setImageResource(k.loading_bg);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPPullToRefreshLayout);
        float dimension = typedArrayObtainStyledAttributes.getDimension(n.TPPullToRefreshLayout_progress_bar_elevation, 0.0f);
        this.f69299g.setElevation(dimension);
        this.f69300i.setElevation(dimension);
        typedArrayObtainStyledAttributes.recycle();
        post(new Runnable() { // from class: g60.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f76375a.r();
            }
        });
        this.f69293a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f69306s = -this.f69309x;
        this.f69304q = k(20.0f);
        this.f69305r = k(24.0f);
    }

    private boolean o() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (!(childAt instanceof TPCircleProgressBar)) {
                if (i(childAt)) {
                    return false;
                }
                if ((childAt instanceof ViewGroup) && j((ViewGroup) childAt)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(ValueAnimator valueAnimator) {
        this.f69306s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f69306s = fFloatValue;
        TPCircleProgressBar tPCircleProgressBar = this.f69299g;
        int i11 = this.f69309x;
        tPCircleProgressBar.setProgress((fFloatValue + i11) / (this.f69305r + i11));
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        int i11 = this.f69309x;
        addView(this.f69300i, -1, new RelativeLayout.LayoutParams(i11, i11));
        int i12 = this.f69310y;
        addView(this.f69299g, -1, new RelativeLayout.LayoutParams(i12, i12));
    }

    private void s(int i11) {
        ImageView imageView = this.f69300i;
        if (imageView != null) {
            imageView.layout((getWidth() - this.f69300i.getWidth()) / 2, i11, (getWidth() + this.f69300i.getWidth()) / 2, this.f69309x + i11);
        }
        TPCircleProgressBar tPCircleProgressBar = this.f69299g;
        if (tPCircleProgressBar != null) {
            tPCircleProgressBar.layout((getWidth() - this.f69299g.getWidth()) / 2, ((this.f69309x - this.f69299g.getHeight()) / 2) + i11, (getWidth() + this.f69299g.getWidth()) / 2, this.f69299g.getHeight() + i11 + ((this.f69309x - this.f69299g.getHeight()) / 2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action != 1) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f69307v && this.f69302o) {
            int action = motionEvent.getAction();
            if (action != 3 && action != 1) {
                if (action != 0 && this.f69294b) {
                    return true;
                }
                if (action != 0) {
                    if (action == 2 && o()) {
                        float y11 = motionEvent.getY();
                        float x11 = motionEvent.getX();
                        float f11 = y11 - this.f69296d;
                        float f12 = x11 - this.f69295c;
                        float fAbs = Math.abs(f11);
                        if (fAbs > this.f69293a && f11 > 1.0f && fAbs > Math.abs(f12)) {
                            this.f69294b = true;
                        }
                    }
                } else if (o()) {
                    float y12 = motionEvent.getY();
                    this.f69298f = y12;
                    this.f69296d = y12;
                    float x12 = motionEvent.getX();
                    this.f69297e = x12;
                    this.f69295c = x12;
                    this.f69294b = false;
                }
                return this.f69294b;
            }
            this.f69294b = false;
        }
        return false;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f69294b) {
            float f11 = (this.f69296d - this.f69298f) * this.f69301k;
            int i15 = this.f69309x;
            float f12 = f11 - i15;
            this.f69306s = f12;
            this.f69299g.setProgress((f12 + i15) / (this.f69305r + i15));
        }
        s((int) this.f69306s);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r8.getAction()
            r1 = 0
            if (r0 != 0) goto Ld
            int r0 = r8.getEdgeFlags()
            if (r0 != 0) goto L11
        Ld:
            boolean r0 = r7.f69302o
            if (r0 != 0) goto L12
        L11:
            return r1
        L12:
            int r0 = r8.getAction()
            r2 = 1
            if (r0 == 0) goto L85
            if (r0 == r2) goto L79
            r3 = 2
            if (r0 == r3) goto L23
            r8 = 3
            if (r0 == r8) goto L79
            goto L9c
        L23:
            boolean r0 = r7.f69308w
            if (r0 != 0) goto L65
            boolean r0 = r7.o()
            if (r0 == 0) goto L65
            float r0 = r8.getY()
            float r3 = r8.getX()
            float r4 = r7.f69296d
            float r0 = r0 - r4
            float r4 = r7.f69295c
            float r3 = r3 - r4
            float r4 = java.lang.Math.abs(r0)
            int r5 = r7.f69293a
            float r5 = (float) r5
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r5 <= 0) goto L58
            int r5 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r5 <= 0) goto L58
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L58
            r7.f69294b = r2
            r7.f69308w = r2
        L58:
            int r3 = r7.f69293a
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L65
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 >= 0) goto L65
            r7.f69308w = r2
        L65:
            boolean r0 = r7.f69294b
            if (r0 == 0) goto L9c
            float r0 = r8.getY()
            r7.f69296d = r0
            float r8 = r8.getX()
            r7.f69295c = r8
            r7.requestLayout()
            return r2
        L79:
            r7.f69308w = r1
            boolean r8 = r7.f69294b
            if (r8 == 0) goto L9c
            r7.f69294b = r1
            r7.l()
            return r2
        L85:
            boolean r0 = r7.o()
            if (r0 == 0) goto L9c
            float r0 = r8.getY()
            r7.f69298f = r0
            r7.f69296d = r0
            float r8 = r8.getX()
            r7.f69297e = r8
            r7.f69295c = r8
            return r2
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.tppulltorefresh.TPPullToRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setRefreshable(boolean z11) {
        this.f69302o = z11;
    }

    public TPPullToRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public TPPullToRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f69294b = false;
        this.f69299g = null;
        this.f69300i = null;
        this.f69301k = 0.5f;
        this.f69302o = true;
        this.f69303p = null;
        this.f69304q = 0.0f;
        this.f69305r = 0.0f;
        this.f69306s = 0.0f;
        this.f69307v = false;
        this.f69308w = false;
        this.f69309x = 0;
        this.f69310y = 0;
        this.f69311z = null;
        n(context, attributeSet);
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            TPPullToRefreshLayout.this.f69299g.g();
            TPPullToRefreshLayout tPPullToRefreshLayout = TPPullToRefreshLayout.this;
            tPPullToRefreshLayout.f69306s = tPPullToRefreshLayout.f69304q;
            TPPullToRefreshLayout.this.requestLayout();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPPullToRefreshLayout.this.f69299g.g();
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
            TPPullToRefreshLayout.this.f69299g.i();
            TPPullToRefreshLayout.this.f69306s = -r2.f69309x;
            TPPullToRefreshLayout.this.requestLayout();
            TPPullToRefreshLayout.this.f69307v = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPPullToRefreshLayout.this.f69299g.i();
            TPPullToRefreshLayout.this.f69307v = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public void setOnRefreshListener(d dVar) {
    }

    public void setOnScrollListener(t50.a aVar) {
    }
}
