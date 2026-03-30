package com.aspsine.irecyclerview;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public class IRecyclerView extends RecyclerView {
    private static final String H = "IRecyclerView";
    private t.d A;
    private OnLoadMoreScrollListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t.b f2584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t.a f2585g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RefreshHeaderLayout f2586i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f2587k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinearLayout f2588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f2589p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f2590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f2591r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2592s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2593v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2594w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ValueAnimator f2595x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f2596y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Animator.AnimatorListener f2597z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            IRecyclerView.this.setRefreshHeaderContainerHeight(iIntValue);
            int i11 = IRecyclerView.this.f2579a;
            if (i11 == 1) {
                IRecyclerView.this.A.c(false, true, iIntValue);
            } else if (i11 == 2) {
                IRecyclerView.this.A.c(false, true, iIntValue);
            } else {
                if (i11 != 3) {
                    return;
                }
                IRecyclerView.this.A.c(true, true, iIntValue);
            }
        }
    }

    class b extends e {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int unused = IRecyclerView.this.f2579a;
            int i11 = IRecyclerView.this.f2579a;
            if (i11 == 1) {
                if (!IRecyclerView.this.f2580b) {
                    IRecyclerView.this.f2586i.getLayoutParams().height = 0;
                    IRecyclerView.this.f2586i.requestLayout();
                    IRecyclerView.this.setStatus(0);
                    return;
                }
                IRecyclerView.this.f2586i.getLayoutParams().height = IRecyclerView.this.f2590q.getMeasuredHeight();
                IRecyclerView.this.f2586i.requestLayout();
                IRecyclerView.this.setStatus(3);
                if (IRecyclerView.this.f2584f != null) {
                    IRecyclerView.this.f2584f.onRefresh();
                    IRecyclerView.this.A.onRefresh();
                    return;
                }
                return;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                IRecyclerView.this.f2580b = false;
                IRecyclerView.this.f2586i.getLayoutParams().height = 0;
                IRecyclerView.this.f2586i.requestLayout();
                IRecyclerView.this.setStatus(0);
                IRecyclerView.this.A.d();
                return;
            }
            IRecyclerView.this.f2586i.getLayoutParams().height = IRecyclerView.this.f2590q.getMeasuredHeight();
            IRecyclerView.this.f2586i.requestLayout();
            IRecyclerView.this.setStatus(3);
            if (IRecyclerView.this.f2584f != null) {
                IRecyclerView.this.f2584f.onRefresh();
                IRecyclerView.this.A.onRefresh();
            }
        }
    }

    class c implements t.d {
        c() {
        }

        @Override // t.d
        public void a(boolean z11, int i11, int i12) {
            if (IRecyclerView.this.f2590q == null || !(IRecyclerView.this.f2590q instanceof t.d)) {
                return;
            }
            ((t.d) IRecyclerView.this.f2590q).a(z11, i11, i12);
        }

        @Override // t.d
        public void b() {
            if (IRecyclerView.this.f2590q == null || !(IRecyclerView.this.f2590q instanceof t.d)) {
                return;
            }
            ((t.d) IRecyclerView.this.f2590q).b();
        }

        @Override // t.d
        public void c(boolean z11, boolean z12, int i11) {
            if (IRecyclerView.this.f2590q == null || !(IRecyclerView.this.f2590q instanceof t.d)) {
                return;
            }
            ((t.d) IRecyclerView.this.f2590q).c(z11, z12, i11);
        }

        @Override // t.d
        public void d() {
            if (IRecyclerView.this.f2590q == null || !(IRecyclerView.this.f2590q instanceof t.d)) {
                return;
            }
            ((t.d) IRecyclerView.this.f2590q).d();
        }

        @Override // t.d
        public void onComplete() {
            if (IRecyclerView.this.f2590q == null || !(IRecyclerView.this.f2590q instanceof t.d)) {
                return;
            }
            ((t.d) IRecyclerView.this.f2590q).onComplete();
        }

        @Override // t.d
        public void onRefresh() {
            if (IRecyclerView.this.f2590q == null || !(IRecyclerView.this.f2590q instanceof t.d)) {
                return;
            }
            ((t.d) IRecyclerView.this.f2590q).onRefresh();
        }
    }

    class d extends OnLoadMoreScrollListener {
        d() {
        }

        @Override // com.aspsine.irecyclerview.OnLoadMoreScrollListener
        public void b(RecyclerView recyclerView) {
            if (IRecyclerView.this.f2585g == null || IRecyclerView.this.f2579a != 0) {
                return;
            }
            IRecyclerView.this.f2585g.a();
        }
    }

    public IRecyclerView(Context context) {
        this(context, null);
    }

    private void A() {
        this.A.b();
        int measuredHeight = this.f2590q.getMeasuredHeight();
        x(300, new DecelerateInterpolator(), this.f2586i.getMeasuredHeight(), measuredHeight);
    }

    private void B() {
        x(300, new DecelerateInterpolator(), this.f2586i.getMeasuredHeight(), 0);
    }

    private void l() {
        if (this.f2589p == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f2589p = linearLayout;
            linearLayout.setOrientation(1);
            this.f2589p.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        }
    }

    private void m() {
        if (this.f2588o == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f2588o = linearLayout;
            linearLayout.setOrientation(1);
            this.f2588o.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        }
    }

    private void n() {
        if (this.f2587k == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.f2587k = frameLayout;
            frameLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        }
    }

    private void o() {
        if (this.f2586i == null) {
            RefreshHeaderLayout refreshHeaderLayout = new RefreshHeaderLayout(getContext());
            this.f2586i = refreshHeaderLayout;
            refreshHeaderLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, 0));
        }
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.f2592s) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f2592s = MotionEventCompat.getPointerId(motionEvent, i11);
            this.f2593v = q(motionEvent, i11);
            this.f2594w = r(motionEvent, i11);
        }
    }

    private void p(int i11) {
        int i12 = (int) ((i11 * 0.5f) + 0.5f);
        int measuredHeight = this.f2586i.getMeasuredHeight();
        int i13 = this.f2583e;
        int i14 = measuredHeight + i12;
        if (i13 > 0 && i14 > i13) {
            i12 = i13 - measuredHeight;
        }
        if (i14 < 0) {
            i12 = -measuredHeight;
        }
        t(i12);
    }

    private int q(MotionEvent motionEvent, int i11) {
        return (int) (MotionEventCompat.getX(motionEvent, i11) + 0.5f);
    }

    private int r(MotionEvent motionEvent, int i11) {
        return (int) (MotionEventCompat.getY(motionEvent, i11) + 0.5f);
    }

    private boolean s() {
        return getScrollState() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRefreshHeaderContainerHeight(int i11) {
        this.f2586i.getLayoutParams().height = i11;
        this.f2586i.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i11) {
        this.f2579a = i11;
    }

    private void t(int i11) {
        if (i11 != 0) {
            int measuredHeight = this.f2586i.getMeasuredHeight() + i11;
            setRefreshHeaderContainerHeight(measuredHeight);
            this.A.c(false, false, measuredHeight);
        }
    }

    private void u() {
        int i11 = this.f2579a;
        if (i11 == 2) {
            A();
        } else if (i11 == 1) {
            B();
        }
    }

    private void v() {
        FrameLayout frameLayout = this.f2587k;
        if (frameLayout != null) {
            frameLayout.removeView(this.f2591r);
        }
    }

    private void w() {
        RefreshHeaderLayout refreshHeaderLayout = this.f2586i;
        if (refreshHeaderLayout != null) {
            refreshHeaderLayout.removeView(this.f2590q);
        }
    }

    private void x(int i11, Interpolator interpolator, int i12, int i13) {
        if (this.f2595x == null) {
            this.f2595x = new ValueAnimator();
        }
        this.f2595x.removeAllUpdateListeners();
        this.f2595x.removeAllListeners();
        this.f2595x.cancel();
        this.f2595x.setIntValues(i12, i13);
        this.f2595x.setDuration(i11);
        this.f2595x.setInterpolator(interpolator);
        this.f2595x.addUpdateListener(this.f2596y);
        this.f2595x.addListener(this.f2597z);
        this.f2595x.start();
    }

    private void y() {
        this.A.a(true, this.f2590q.getMeasuredHeight(), this.f2583e);
        int measuredHeight = this.f2590q.getMeasuredHeight();
        x(400, new AccelerateInterpolator(), this.f2586i.getMeasuredHeight(), measuredHeight);
    }

    private void z() {
        this.A.onComplete();
        x(400, new DecelerateInterpolator(), this.f2586i.getMeasuredHeight(), 0);
    }

    public LinearLayout getFooterContainer() {
        l();
        return this.f2589p;
    }

    public LinearLayout getHeaderContainer() {
        m();
        return this.f2588o;
    }

    public RecyclerView.Adapter getIAdapter() {
        return ((WrapperAdapter) getAdapter()).n();
    }

    public View getLoadMoreFooterView() {
        return this.f2591r;
    }

    public View getRefreshHeaderView() {
        return this.f2590q;
    }

    public boolean k() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() <= 0) {
            return true;
        }
        View childAt = getChildAt(0);
        return getChildLayoutPosition(childAt) == 0 && childAt.getTop() == this.f2586i.getTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            this.f2592s = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f2593v = (int) (MotionEventCompat.getX(motionEvent, actionIndex) + 0.5f);
            this.f2594w = (int) (MotionEventCompat.getY(motionEvent, actionIndex) + 0.5f);
        } else if (actionMasked == 5) {
            this.f2592s = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            this.f2593v = (int) (MotionEventCompat.getX(motionEvent, actionIndex) + 0.5f);
            this.f2594w = (int) (MotionEventCompat.getY(motionEvent, actionIndex) + 0.5f);
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        View view = this.f2590q;
        if (view == null || view.getMeasuredHeight() <= this.f2583e) {
            return;
        }
        this.f2583e = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 0) {
            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
            this.f2592s = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f2593v = q(motionEvent, actionIndex);
            this.f2594w = r(motionEvent, actionIndex);
        } else if (actionMasked == 1) {
            u();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.f2592s);
            if (iFindPointerIndex < 0) {
                Log.e(H, "Error processing scroll; pointer index for id " + iFindPointerIndex + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int iQ = q(motionEvent, iFindPointerIndex);
            int iR = r(motionEvent, iFindPointerIndex);
            int i11 = iR - this.f2594w;
            this.f2593v = iQ;
            this.f2594w = iR;
            if (isEnabled() && this.f2581c && this.f2590q != null && s() && k()) {
                int measuredHeight = this.f2586i.getMeasuredHeight();
                int measuredHeight2 = this.f2590q.getMeasuredHeight();
                if (i11 > 0 && this.f2579a == 0) {
                    setStatus(1);
                    this.A.a(false, measuredHeight2, this.f2583e);
                } else if (i11 < 0) {
                    if (this.f2579a == 1 && measuredHeight <= 0) {
                        setStatus(0);
                    }
                    if (this.f2579a != 0) {
                    }
                }
                int i12 = this.f2579a;
                if (i12 == 1 || i12 == 2) {
                    if (measuredHeight >= measuredHeight2) {
                        setStatus(2);
                    } else {
                        setStatus(1);
                    }
                    p(i11);
                    return true;
                }
            }
        } else if (actionMasked == 3) {
            u();
        } else if (actionMasked == 5) {
            int actionIndex2 = MotionEventCompat.getActionIndex(motionEvent);
            this.f2592s = MotionEventCompat.getPointerId(motionEvent, actionIndex2);
            this.f2593v = q(motionEvent, actionIndex2);
            this.f2594w = r(motionEvent, actionIndex2);
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIAdapter(RecyclerView.Adapter adapter) {
        o();
        m();
        l();
        n();
        setAdapter(new WrapperAdapter(adapter, this.f2586i, this.f2588o, this.f2589p, this.f2587k));
    }

    public void setLoadMoreEnabled(boolean z11) {
        this.f2582d = z11;
        if (!z11) {
            removeOnScrollListener(this.B);
        } else {
            removeOnScrollListener(this.B);
            addOnScrollListener(this.B);
        }
    }

    public void setLoadMoreFooterView(View view) {
        if (this.f2591r != null) {
            v();
        }
        if (this.f2591r != view) {
            this.f2591r = view;
            n();
            this.f2587k.addView(view);
        }
    }

    public void setOnLoadMoreListener(t.a aVar) {
        this.f2585g = aVar;
    }

    public void setOnRefreshListener(t.b bVar) {
        this.f2584f = bVar;
    }

    public void setRefreshEnabled(boolean z11) {
        this.f2581c = z11;
    }

    public void setRefreshFinalMoveOffset(int i11) {
        this.f2583e = i11;
    }

    public void setRefreshHeaderView(View view) {
        if (!(view instanceof t.d)) {
            throw new ClassCastException("Refresh header view must be an implement of RefreshTrigger");
        }
        if (this.f2590q != null) {
            w();
        }
        if (this.f2590q != view) {
            this.f2590q = view;
            o();
            this.f2586i.addView(view);
        }
    }

    public void setRefreshing(boolean z11) {
        int i11 = this.f2579a;
        if (i11 == 0 && z11) {
            this.f2580b = true;
            setStatus(1);
            y();
        } else {
            if (i11 == 3 && !z11) {
                this.f2580b = false;
                z();
                return;
            }
            this.f2580b = false;
            Log.w(H, "isRefresh = " + z11 + " current status = " + this.f2579a);
        }
    }

    public IRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2592s = -1;
        this.f2593v = 0;
        this.f2594w = 0;
        this.f2596y = new a();
        this.f2597z = new b();
        this.A = new c();
        this.B = new d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.c.IRecyclerView, i11, 0);
        try {
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(t.c.IRecyclerView_refreshEnabled, false);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(t.c.IRecyclerView_loadMoreEnabled, false);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(t.c.IRecyclerView_refreshHeaderLayout, -1);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(t.c.IRecyclerView_loadMoreFooterLayout, -1);
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(t.c.IRecyclerView_refreshFinalMoveOffset, -1);
            typedArrayObtainStyledAttributes.recycle();
            setRefreshEnabled(z11);
            setLoadMoreEnabled(z12);
            if (resourceId != -1) {
                setRefreshHeaderView(resourceId);
            }
            if (resourceId2 != -1) {
                setLoadMoreFooterView(resourceId2);
            }
            if (dimensionPixelOffset != -1) {
                setRefreshFinalMoveOffset(dimensionPixelOffset);
            }
            setStatus(0);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void setLoadMoreFooterView(@LayoutRes int i11) {
        n();
        View viewInflate = LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f2587k, false);
        if (viewInflate != null) {
            setLoadMoreFooterView(viewInflate);
        }
    }

    public void setRefreshHeaderView(@LayoutRes int i11) {
        o();
        View viewInflate = LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f2586i, false);
        if (viewInflate != null) {
            setRefreshHeaderView(viewInflate);
        }
    }
}
