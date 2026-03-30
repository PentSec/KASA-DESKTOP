package com.tplink.iot.widget.springview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.widget.springview.listener.AppBarStateChangeListener;

/* JADX INFO: loaded from: classes6.dex */
public class PullToRefreshContainer extends ViewGroup {
    private int A;
    private int B;
    private int H;
    private int I;
    private int L;
    private int M;
    private int M1;
    private int P;
    private float Q;
    private int V1;
    private boolean V2;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f63520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f63521b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private float f63522b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private AppBarStateChangeListener.State f63523b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OverScroller f63524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f63525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f63526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f63527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f63528g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63529i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f63530i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private boolean f63531i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f63532k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f63533m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private int f63534n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f63535o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f63536o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f63537p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f63538p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private View f63539p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f63540p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private float f63541p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f63542p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f63543q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean f63544q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f63545r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f63546r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f63547s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private e f63548s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private e f63549t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private e f63550u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Give f63551v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private View f63552v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f63553v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private float f63554v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private e f63555v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Type f63556w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Type f63557x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private View f63558x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f63559x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private double f63560y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private View f63561y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f63562y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f63563z;

    public enum Give {
        BOTH,
        TOP,
        BOTTOM,
        NONE
    }

    public enum Type {
        OVERLAP,
        FOLLOW,
        DRAG
    }

    class a extends AppBarStateChangeListener {
        a() {
        }

        @Override // com.tplink.iot.widget.springview.listener.AppBarStateChangeListener
        public void a(AppBarLayout appBarLayout, AppBarStateChangeListener.State state) {
            PullToRefreshContainer.this.f63523b2 = state;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f63565a;

        b(e eVar) {
            this.f63565a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f63565a.m();
            PullToRefreshContainer.this.D();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PullToRefreshContainer.this.A();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PullToRefreshContainer.this.d();
        }
    }

    public interface e {
        void a(View view);

        int b(View view);

        int c(View view);

        View d(LayoutInflater layoutInflater, ViewGroup viewGroup);

        void e();

        int f();

        void g(View view, int i11);

        void h();

        void i();

        int j(View view);

        int k(View view);

        void l(View view, boolean z11);

        void m();
    }

    public interface f {
        void onRefresh();

        void qc();
    }

    public PullToRefreshContainer(Context context) {
        this(context, null);
    }

    private void C() {
        this.f63553v2 = 2;
        this.f63530i1 = false;
        if (getScrollY() < 0) {
            e eVar = this.f63550u4;
            if (eVar != null) {
                eVar.i();
            }
            this.f63524c.startScroll(0, getScrollY(), 0, (-getScrollY()) - this.M, this.f63547s);
            invalidate();
            return;
        }
        e eVar2 = this.f63555v4;
        if (eVar2 != null) {
            eVar2.i();
        }
        this.f63524c.startScroll(0, getScrollY(), 0, this.P + (-getScrollY()), this.f63547s);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.f63553v2 = 0;
        this.f63530i1 = false;
        this.f63524c.startScroll(0, getScrollY(), 0, -getScrollY(), this.f63547s);
        invalidate();
    }

    private void E() {
        this.f63553v2 = 1;
        this.f63530i1 = false;
        if (getScrollY() < 0) {
            this.f63524c.startScroll(0, getScrollY(), 0, (-getScrollY()) - this.I, this.f63547s);
            invalidate();
        } else {
            this.f63524c.startScroll(0, getScrollY(), 0, (-getScrollY()) + this.L, this.f63547s);
            invalidate();
        }
    }

    private void F() {
        if (this.f63526e == null) {
            D();
            return;
        }
        if (z()) {
            n();
            Give give = this.f63551v;
            if (give == Give.BOTH || give == Give.TOP) {
                E();
                return;
            } else {
                D();
                return;
            }
        }
        if (!t()) {
            D();
            return;
        }
        n();
        Give give2 = this.f63551v;
        if (give2 == Give.BOTH || give2 == Give.BOTTOM) {
            E();
        } else {
            D();
        }
    }

    private void G(boolean z11, boolean z12) {
        View view = this.f63539p1;
        if (view != null) {
            view.setVisibility(z11 ? 0 : 4);
        }
        View view2 = this.f63552v1;
        if (view2 != null) {
            view2.setVisibility(z12 ? 0 : 4);
        }
    }

    private void a() {
        this.f63545r = true;
        this.f63553v2 = 1;
        this.f63532k = true;
        this.f63562y2 = false;
        this.f63540p2 = 1;
        e eVar = this.f63550u4;
        if (eVar != null) {
            eVar.e();
        }
        G(true, false);
        this.f63524c.startScroll(0, getScrollY(), 0, (-getScrollY()) - this.I, this.f63547s);
        invalidate();
    }

    private void g() {
        e eVar = y() ? this.f63550u4 : this.f63555v4;
        if (eVar == null) {
            return;
        }
        new Handler().postDelayed(new b(eVar), eVar.f());
    }

    private void h() {
        int i11 = this.f63540p2;
        if (i11 == 1) {
            e eVar = this.f63550u4;
            if (eVar != null) {
                eVar.h();
            }
            Give give = this.f63551v;
            if (give == Give.BOTTOM || (give == Give.NONE && !this.f63545r)) {
                this.f63526e.onRefresh();
            }
            this.f63545r = false;
        } else if (i11 == 2) {
            e eVar2 = this.f63555v4;
            if (eVar2 != null) {
                eVar2.h();
            }
            Give give2 = this.f63551v;
            if (give2 == Give.TOP || give2 == Give.NONE) {
                this.f63526e.qc();
            }
        }
        this.f63540p2 = 0;
        if (this.f63544q4) {
            this.f63544q4 = false;
            setHeaderIn(this.f63548s4);
        }
        if (this.f63546r4) {
            this.f63546r4 = false;
            setFooterIn(this.f63549t4);
        }
        if (this.f63529i) {
            o(this.f63557x);
        }
    }

    private void i() {
        if (y()) {
            this.f63526e.onRefresh();
        } else if (s()) {
            this.f63526e.qc();
        }
    }

    private void j() {
        View view;
        Type type = this.f63556w;
        if (type != Type.OVERLAP) {
            if (type != Type.DRAG || (view = this.f63558x1) == null) {
                return;
            }
            view.setTranslationY(getScrollY());
            return;
        }
        View view2 = this.f63539p1;
        if (view2 != null) {
            view2.setTranslationY(view2.getHeight() + getScrollY());
        }
        View view3 = this.f63552v1;
        if (view3 != null) {
            view3.setTranslationY((-view3.getHeight()) + getScrollY());
        }
    }

    private void k() {
        e eVar;
        e eVar2;
        if (getScrollY() < 0 && (eVar2 = this.f63550u4) != null) {
            eVar2.g(this.f63539p1, -getScrollY());
        }
        if (getScrollY() <= 0 || (eVar = this.f63555v4) == null) {
            return;
        }
        eVar.g(this.f63552v1, -getScrollY());
    }

    private void l() {
        e eVar;
        e eVar2;
        int scrollY = getScrollY();
        if (scrollY < 0) {
            if (Math.abs(scrollY) >= this.B && Math.abs(this.f63527f) < this.B) {
                e eVar3 = this.f63550u4;
                if (eVar3 != null) {
                    eVar3.l(this.f63539p1, false);
                }
            } else if (Math.abs(scrollY) <= this.B && Math.abs(this.f63527f) > this.B && (eVar2 = this.f63550u4) != null) {
                eVar2.l(this.f63539p1, true);
            }
        } else if (Math.abs(scrollY) >= this.B && Math.abs(this.f63527f) < this.B) {
            e eVar4 = this.f63555v4;
            if (eVar4 != null) {
                eVar4.l(this.f63539p1, true);
            }
        } else if (Math.abs(scrollY) <= this.B && Math.abs(this.f63527f) > this.B && (eVar = this.f63555v4) != null) {
            eVar.l(this.f63539p1, false);
        }
        this.f63527f = scrollY;
    }

    private void m() {
        if (this.f63536o4) {
            if (y()) {
                e eVar = this.f63550u4;
                if (eVar != null) {
                    eVar.a(this.f63539p1);
                }
                this.f63536o4 = false;
                return;
            }
            if (s()) {
                e eVar2 = this.f63555v4;
                if (eVar2 != null) {
                    eVar2.a(this.f63552v1);
                }
                this.f63536o4 = false;
            }
        }
    }

    private void n() {
        if (y()) {
            this.f63540p2 = 1;
            e eVar = this.f63550u4;
            if (eVar != null) {
                eVar.e();
                return;
            }
            return;
        }
        if (s()) {
            this.f63540p2 = 2;
            e eVar2 = this.f63555v4;
            if (eVar2 != null) {
                eVar2.e();
            }
        }
    }

    private void o(Type type) {
        this.f63556w = type;
        requestLayout();
        this.f63529i = false;
        View view = this.f63539p1;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        View view2 = this.f63552v1;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
        }
    }

    private void q() {
        double scrollY;
        double d11;
        if (!this.f63524c.isFinished()) {
            this.f63524c.forceFinished(true);
        }
        if (this.f63541p3 > 0.0f) {
            scrollY = ((this.f63563z + getScrollY()) / this.f63563z) * this.f63541p3;
            d11 = this.f63560y;
        } else {
            scrollY = ((this.A - getScrollY()) / this.A) * this.f63541p3;
            d11 = this.f63560y;
        }
        scrollBy(0, -((int) (scrollY / d11)));
        j();
    }

    private void r(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = this.f63520a.obtainStyledAttributes(attributeSet, oo.b.PullToRefreshContainer);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f63556w = Type.values()[typedArrayObtainStyledAttributes.getInt(3, 0)];
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f63551v = Give.values()[typedArrayObtainStyledAttributes.getInt(1, 0)];
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            this.M1 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.V1 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private boolean s() {
        return getScrollY() > 0;
    }

    private void setFooterIn(e eVar) {
        this.f63555v4 = eVar;
        View view = this.f63552v1;
        if (view != null) {
            removeView(view);
        }
        eVar.d(this.f63521b, this);
        this.f63552v1 = getChildAt(getChildCount() - 1);
        requestLayout();
    }

    private void setHeaderIn(e eVar) {
        this.f63550u4 = eVar;
        View view = this.f63539p1;
        if (view != null) {
            removeView(view);
        }
        eVar.d(this.f63521b, this);
        this.f63539p1 = getChildAt(getChildCount() - 1);
        requestLayout();
    }

    private boolean t() {
        return getScrollY() > this.H;
    }

    private boolean u() {
        return !this.f63561y1.canScrollVertically(1);
    }

    private boolean w() {
        return getScrollY() > -30 && getScrollY() < 30;
    }

    private boolean x() {
        if (this.f63558x1 == null || this.f63542p4 || Math.abs(this.f63541p3) <= Math.abs(this.f63554v3)) {
            return false;
        }
        boolean zV = v();
        boolean zU = u();
        if (!this.f63537p && zV && this.f63541p3 > 0.0f) {
            return false;
        }
        if (!this.f63543q && zU && this.f63541p3 < 0.0f) {
            return false;
        }
        if (this.f63539p1 == null || Math.abs(this.f63541p3) <= 3.0f || ((!zV || this.f63541p3 <= 0.0f) && getScrollY() >= -20)) {
            return this.f63552v1 != null && ((zU && this.f63541p3 < 0.0f) || getScrollY() > 20);
        }
        return true;
    }

    private boolean y() {
        return getScrollY() < 0;
    }

    private boolean z() {
        return (-getScrollY()) > this.B;
    }

    public void A() {
        Give give;
        Give give2;
        if (this.f63535o || !this.f63532k) {
            return;
        }
        if (this.f63545r) {
            if (y()) {
                e eVar = this.f63550u4;
                if (eVar == null || eVar.f() <= 0) {
                    D();
                    return;
                } else {
                    C();
                    return;
                }
            }
            return;
        }
        boolean z11 = true;
        boolean z12 = y() && ((give2 = this.f63551v) == Give.TOP || give2 == Give.BOTH);
        if (!s() || ((give = this.f63551v) != Give.BOTTOM && give != Give.BOTH)) {
            z11 = false;
        }
        if (z12 || z11) {
            e eVar2 = this.f63550u4;
            if (eVar2 == null || eVar2.f() <= 0) {
                D();
            } else {
                C();
            }
        }
    }

    public void B(int i11) {
        this.f63525d.postDelayed(new c(), i11);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f63524c.computeScrollOffset()) {
            scrollTo(0, this.f63524c.getCurrY());
            this.f63527f = getScrollY();
            k();
            j();
            invalidate();
        }
        if (this.f63535o || !this.f63524c.isFinished()) {
            return;
        }
        int i11 = this.f63553v2;
        if (i11 == 0) {
            if (this.f63559x2) {
                return;
            }
            this.f63559x2 = true;
            h();
            return;
        }
        if (i11 == 1) {
            if (this.f63562y2) {
                return;
            }
            this.f63562y2 = true;
            i();
            return;
        }
        if (i11 != 2 || this.V2) {
            return;
        }
        this.V2 = true;
        g();
    }

    public void d() {
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AppBarStateChangeListener.State state;
        p(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f63559x2 = false;
            if (this.f63553v2 != 1) {
                this.f63562y2 = false;
            }
            this.V2 = false;
            this.f63538p0 = motionEvent.getY();
            this.f63533m4 = false;
        } else if (action == 1) {
            this.f63535o = false;
        } else if (action == 2) {
            v();
            u();
            if (!this.f63531i2 || (state = this.f63523b2) == AppBarStateChangeListener.State.EXPANDED || (state == AppBarStateChangeListener.State.COLLAPSED && this.f63541p3 < 0.0f)) {
                this.f63522b1 += this.f63541p3;
                this.f63535o = true;
                boolean zX = x();
                this.f63533m4 = zX;
                if (zX && !this.f63530i1) {
                    this.f63530i1 = true;
                    motionEvent.setAction(3);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    dispatchTouchEvent(motionEvent);
                    motionEventObtain.setAction(0);
                    return dispatchTouchEvent(motionEventObtain);
                }
            }
        } else if (action == 3) {
            this.f63535o = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e() {
        f(100);
    }

    public void f(int i11) {
        this.f63525d.postDelayed(new d(), i11);
    }

    public e getFooter() {
        return this.f63555v4;
    }

    public View getFooterView() {
        return this.f63552v1;
    }

    public e getHeader() {
        return this.f63550u4;
    }

    public View getHeaderView() {
        return this.f63539p1;
    }

    public Type getType() {
        return this.f63556w;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AppBarLayout appBarLayoutC = com.tplink.iot.widget.springview.widget.a.c(this);
        this.f63531i2 = com.tplink.iot.widget.springview.widget.a.a(appBarLayoutC);
        if (appBarLayoutC != null) {
            appBarLayoutC.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new a());
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        setPadding(0, 0, 0, 0);
        int i11 = this.M1;
        if (i11 != 0) {
            this.f63521b.inflate(i11, (ViewGroup) this, true);
            this.f63539p1 = getChildAt(getChildCount() - 1);
        }
        int i12 = this.V1;
        if (i12 != 0) {
            this.f63521b.inflate(i12, (ViewGroup) this, true);
            this.f63552v1 = getChildAt(getChildCount() - 1);
        }
        if (com.tplink.iot.widget.springview.widget.a.e(childAt)) {
            this.f63558x1 = childAt;
            this.f63561y1 = childAt;
        } else {
            View viewD = com.tplink.iot.widget.springview.widget.a.d(childAt);
            if (viewD != null) {
                this.f63561y1 = viewD;
            } else {
                this.f63561y1 = childAt;
            }
            this.f63558x1 = childAt;
        }
        super.onFinishInflate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f63533m4;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        if (this.f63558x1 != null) {
            View view = this.f63539p1;
            if (view != null) {
                view.layout(0, -view.getMeasuredHeight(), getWidth(), 0);
            }
            View view2 = this.f63552v1;
            if (view2 != null) {
                view2.layout(0, getHeight(), getWidth(), getHeight() + this.f63552v1.getMeasuredHeight());
            }
            View view3 = this.f63558x1;
            view3.layout(0, 0, view3.getMeasuredWidth(), this.f63558x1.getMeasuredHeight());
            Type type = this.f63556w;
            if (type == Type.OVERLAP) {
                this.f63558x1.bringToFront();
                return;
            }
            if (type == Type.DRAG) {
                View view4 = this.f63539p1;
                if (view4 != null) {
                    view4.bringToFront();
                }
                View view5 = this.f63552v1;
                if (view5 != null) {
                    view5.bringToFront();
                }
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (getChildCount() > 0) {
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                measureChild(getChildAt(i13), i11, i12);
            }
        }
        e eVar = this.f63550u4;
        if (eVar != null) {
            int iB = eVar.b(this.f63539p1);
            if (iB > 0) {
                this.f63563z = iB;
            }
            int iC = this.f63550u4.c(this.f63539p1);
            if (iC <= 0) {
                iC = this.f63539p1.getMeasuredHeight();
            }
            this.B = iC;
            int iK = this.f63550u4.k(this.f63539p1);
            if (iK <= 0) {
                iK = this.B;
            }
            this.I = iK;
            this.M = this.f63550u4.j(this.f63539p1);
        } else {
            View view = this.f63539p1;
            if (view != null) {
                this.B = view.getMeasuredHeight();
            }
            this.I = this.B;
        }
        e eVar2 = this.f63555v4;
        if (eVar2 != null) {
            int iB2 = eVar2.b(this.f63552v1);
            if (iB2 > 0) {
                this.A = iB2;
            }
            int iC2 = this.f63555v4.c(this.f63552v1);
            if (iC2 <= 0) {
                iC2 = this.f63552v1.getMeasuredHeight();
            }
            this.H = iC2;
            int iK2 = this.f63555v4.k(this.f63552v1);
            if (iK2 <= 0) {
                iK2 = this.H;
            }
            this.L = iK2;
            this.P = this.f63555v4.j(this.f63552v1);
        } else {
            View view2 = this.f63552v1;
            if (view2 != null) {
                this.H = view2.getMeasuredHeight();
            }
            this.L = this.H;
        }
        setMeasuredDimension(i11, i12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f63558x1 == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f63528g = true;
        } else if (action == 1) {
            this.f63532k = true;
            this.f63528g = true;
            this.f63536o4 = true;
            F();
            this.f63522b1 = 0.0f;
            this.f63541p3 = 0.0f;
        } else if (action == 2) {
            if (this.f63533m4) {
                this.f63532k = false;
                q();
                if (y()) {
                    G(true, false);
                } else if (s()) {
                    G(false, true);
                }
                k();
                m();
                l();
                this.f63528g = false;
            } else if (this.f63541p3 != 0.0f && w()) {
                D();
                motionEvent.setAction(0);
                dispatchTouchEvent(motionEvent);
                this.f63530i1 = false;
            }
        }
        return false;
    }

    public void p(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int actionIndex = motionEvent.getActionIndex();
            float x11 = motionEvent.getX(actionIndex);
            float y11 = motionEvent.getY(actionIndex);
            this.W = x11;
            this.Q = y11;
            this.f63534n4 = motionEvent.getPointerId(0);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f63534n4);
                float x12 = motionEvent.getX(iFindPointerIndex);
                float y12 = motionEvent.getY(iFindPointerIndex);
                this.f63554v3 = x12 - this.W;
                this.f63541p3 = y12 - this.Q;
                this.Q = y12;
                this.W = x12;
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int actionIndex2 = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex2) != this.f63534n4) {
                        this.W = motionEvent.getX(actionIndex2);
                        this.Q = motionEvent.getY(actionIndex2);
                        this.f63534n4 = motionEvent.getPointerId(actionIndex2);
                        return;
                    }
                    return;
                }
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex3 = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex3) == this.f63534n4) {
                    int i11 = actionIndex3 == 0 ? 1 : 0;
                    this.W = motionEvent.getX(i11);
                    this.Q = motionEvent.getY(i11);
                    this.f63534n4 = motionEvent.getPointerId(i11);
                    return;
                }
                return;
            }
        }
        this.f63534n4 = -1;
    }

    public void setEnable(boolean z11) {
        this.f63537p = z11;
        this.f63543q = z11;
    }

    public void setEnableFooter(boolean z11) {
        this.f63543q = z11;
    }

    public void setEnableHeader(boolean z11) {
        this.f63537p = z11;
    }

    public void setFooter(e eVar) {
        if (this.f63555v4 == null || !s()) {
            setFooterIn(eVar);
            return;
        }
        this.f63546r4 = true;
        this.f63549t4 = eVar;
        D();
    }

    public void setGive(Give give) {
        this.f63551v = give;
    }

    public void setHasViewScroll(boolean z11) {
        this.f63542p4 = z11;
    }

    public void setHeader(e eVar) {
        if (this.f63550u4 == null || !y()) {
            setHeaderIn(eVar);
            return;
        }
        this.f63544q4 = true;
        this.f63548s4 = eVar;
        D();
    }

    public void setListener(f fVar) {
        this.f63526e = fVar;
    }

    public void setMovePara(double d11) {
        this.f63560y = d11;
    }

    public void setMoveTime(int i11) {
        this.f63547s = i11;
    }

    public void setType(Type type) {
        if (!y() && !s()) {
            o(type);
        } else {
            this.f63529i = true;
            this.f63557x = type;
        }
    }

    public boolean v() {
        return !this.f63561y1.canScrollVertically(-1);
    }

    public PullToRefreshContainer(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PullToRefreshContainer(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63525d = new Handler();
        this.f63528g = true;
        this.f63529i = false;
        this.f63532k = false;
        this.f63535o = false;
        this.f63537p = true;
        this.f63543q = true;
        this.f63545r = false;
        this.f63547s = 400;
        this.f63551v = Give.BOTH;
        this.f63556w = Type.FOLLOW;
        this.f63560y = 2.0d;
        this.f63563z = 600;
        this.A = 600;
        this.f63530i1 = false;
        this.f63523b2 = AppBarStateChangeListener.State.EXPANDED;
        this.f63531i2 = false;
        this.f63540p2 = 0;
        this.f63559x2 = false;
        this.f63562y2 = false;
        this.V2 = false;
        this.f63534n4 = -1;
        this.f63536o4 = true;
        this.f63542p4 = false;
        this.f63544q4 = false;
        this.f63546r4 = false;
        this.f63520a = context;
        this.f63521b = LayoutInflater.from(context);
        this.f63524c = new OverScroller(context);
        r(attributeSet);
    }
}
