package com.tplink.hellotp.ui.pagination.horizontal;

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
import com.aspsine.irecyclerview.OnLoadMoreScrollListener;
import com.aspsine.irecyclerview.RefreshHeaderLayout;
import com.aspsine.irecyclerview.WrapperAdapter;
import t.e;

/* JADX INFO: loaded from: classes3.dex */
public class TPPaginationHorizontalRecyclerView extends RecyclerView {
    private static final String H = "TPPaginationHorizontalRecyclerView";
    private t.d A;
    private OnLoadMoreScrollListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t.b f22633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t.a f22634g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RefreshHeaderLayout f22635i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f22636k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinearLayout f22637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f22638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f22639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f22640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22641s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22642v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22643w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ValueAnimator f22644x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f22645y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Animator.AnimatorListener f22646z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            TPPaginationHorizontalRecyclerView.this.setRefreshHeaderContainerWidth(iIntValue);
            int i11 = TPPaginationHorizontalRecyclerView.this.f22628a;
            if (i11 == 1) {
                TPPaginationHorizontalRecyclerView.this.A.c(false, true, iIntValue);
            } else if (i11 == 2) {
                TPPaginationHorizontalRecyclerView.this.A.c(false, true, iIntValue);
            } else {
                if (i11 != 3) {
                    return;
                }
                TPPaginationHorizontalRecyclerView.this.A.c(true, true, iIntValue);
            }
        }
    }

    class b extends e {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int unused = TPPaginationHorizontalRecyclerView.this.f22628a;
            int i11 = TPPaginationHorizontalRecyclerView.this.f22628a;
            if (i11 == 1) {
                if (!TPPaginationHorizontalRecyclerView.this.f22629b) {
                    TPPaginationHorizontalRecyclerView.this.f22635i.getLayoutParams().width = 0;
                    TPPaginationHorizontalRecyclerView.this.f22635i.requestLayout();
                    TPPaginationHorizontalRecyclerView.this.setStatus(0);
                    return;
                }
                TPPaginationHorizontalRecyclerView.this.f22635i.getLayoutParams().width = TPPaginationHorizontalRecyclerView.this.f22639q.getMeasuredWidth();
                TPPaginationHorizontalRecyclerView.this.f22635i.requestLayout();
                TPPaginationHorizontalRecyclerView.this.setStatus(3);
                if (TPPaginationHorizontalRecyclerView.this.f22633f != null) {
                    TPPaginationHorizontalRecyclerView.this.f22633f.onRefresh();
                    TPPaginationHorizontalRecyclerView.this.A.onRefresh();
                    return;
                }
                return;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                TPPaginationHorizontalRecyclerView.this.f22629b = false;
                TPPaginationHorizontalRecyclerView.this.f22635i.getLayoutParams().width = 0;
                TPPaginationHorizontalRecyclerView.this.f22635i.requestLayout();
                TPPaginationHorizontalRecyclerView.this.setStatus(0);
                TPPaginationHorizontalRecyclerView.this.A.d();
                return;
            }
            TPPaginationHorizontalRecyclerView.this.f22635i.getLayoutParams().width = TPPaginationHorizontalRecyclerView.this.f22639q.getMeasuredWidth();
            TPPaginationHorizontalRecyclerView.this.f22635i.requestLayout();
            TPPaginationHorizontalRecyclerView.this.setStatus(3);
            if (TPPaginationHorizontalRecyclerView.this.f22633f != null) {
                TPPaginationHorizontalRecyclerView.this.f22633f.onRefresh();
                TPPaginationHorizontalRecyclerView.this.A.onRefresh();
            }
        }
    }

    class c implements t.d {
        c() {
        }

        @Override // t.d
        public void a(boolean z11, int i11, int i12) {
            if (TPPaginationHorizontalRecyclerView.this.f22639q == null || !(TPPaginationHorizontalRecyclerView.this.f22639q instanceof t.d)) {
                return;
            }
            ((t.d) TPPaginationHorizontalRecyclerView.this.f22639q).a(z11, i11, i12);
        }

        @Override // t.d
        public void b() {
            if (TPPaginationHorizontalRecyclerView.this.f22639q == null || !(TPPaginationHorizontalRecyclerView.this.f22639q instanceof t.d)) {
                return;
            }
            ((t.d) TPPaginationHorizontalRecyclerView.this.f22639q).b();
        }

        @Override // t.d
        public void c(boolean z11, boolean z12, int i11) {
            if (TPPaginationHorizontalRecyclerView.this.f22639q == null || !(TPPaginationHorizontalRecyclerView.this.f22639q instanceof t.d)) {
                return;
            }
            ((t.d) TPPaginationHorizontalRecyclerView.this.f22639q).c(z11, z12, i11);
        }

        @Override // t.d
        public void d() {
            if (TPPaginationHorizontalRecyclerView.this.f22639q == null || !(TPPaginationHorizontalRecyclerView.this.f22639q instanceof t.d)) {
                return;
            }
            ((t.d) TPPaginationHorizontalRecyclerView.this.f22639q).d();
        }

        @Override // t.d
        public void onComplete() {
            if (TPPaginationHorizontalRecyclerView.this.f22639q == null || !(TPPaginationHorizontalRecyclerView.this.f22639q instanceof t.d)) {
                return;
            }
            ((t.d) TPPaginationHorizontalRecyclerView.this.f22639q).onComplete();
        }

        @Override // t.d
        public void onRefresh() {
            if (TPPaginationHorizontalRecyclerView.this.f22639q == null || !(TPPaginationHorizontalRecyclerView.this.f22639q instanceof t.d)) {
                return;
            }
            ((t.d) TPPaginationHorizontalRecyclerView.this.f22639q).onRefresh();
        }
    }

    class d extends OnLoadMoreScrollListener {
        d() {
        }

        @Override // com.aspsine.irecyclerview.OnLoadMoreScrollListener
        public void b(RecyclerView recyclerView) {
            if (TPPaginationHorizontalRecyclerView.this.f22634g == null || TPPaginationHorizontalRecyclerView.this.f22628a != 0) {
                return;
            }
            TPPaginationHorizontalRecyclerView.this.f22634g.a();
        }
    }

    public TPPaginationHorizontalRecyclerView(Context context) {
        this(context, null);
    }

    private void A() {
        this.A.b();
        int measuredWidth = this.f22639q.getMeasuredWidth();
        x(300, new DecelerateInterpolator(), this.f22635i.getMeasuredWidth(), measuredWidth);
    }

    private void B() {
        x(300, new DecelerateInterpolator(), this.f22635i.getMeasuredWidth(), 0);
    }

    private void l() {
        if (this.f22638p == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f22638p = linearLayout;
            linearLayout.setOrientation(0);
            this.f22638p.setLayoutParams(new RecyclerView.LayoutParams(-2, -1));
        }
    }

    private void m() {
        if (this.f22637o == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f22637o = linearLayout;
            linearLayout.setOrientation(0);
            this.f22637o.setLayoutParams(new RecyclerView.LayoutParams(-2, -1));
        }
    }

    private void n() {
        if (this.f22636k == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.f22636k = frameLayout;
            frameLayout.setLayoutParams(new RecyclerView.LayoutParams(-2, -1));
        }
    }

    private void o() {
        if (this.f22635i == null) {
            RefreshHeaderLayout refreshHeaderLayout = new RefreshHeaderLayout(getContext());
            this.f22635i = refreshHeaderLayout;
            refreshHeaderLayout.setLayoutParams(new RecyclerView.LayoutParams(0, -2));
        }
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.f22641s) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f22641s = MotionEventCompat.getPointerId(motionEvent, i11);
            this.f22642v = q(motionEvent, i11);
            this.f22643w = r(motionEvent, i11);
        }
    }

    private void p(int i11) {
        int i12 = (int) ((i11 * 0.5f) + 0.5f);
        int measuredWidth = this.f22635i.getMeasuredWidth();
        int i13 = this.f22632e;
        int i14 = measuredWidth + i12;
        if (i13 > 0 && i14 > i13) {
            i12 = i13 - measuredWidth;
        }
        if (i14 < 0) {
            i12 = -measuredWidth;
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
    public void setRefreshHeaderContainerWidth(int i11) {
        this.f22635i.getLayoutParams().width = i11;
        this.f22635i.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i11) {
        this.f22628a = i11;
    }

    private void t(int i11) {
        if (i11 != 0) {
            int measuredWidth = this.f22635i.getMeasuredWidth() + i11;
            setRefreshHeaderContainerWidth(measuredWidth);
            this.A.c(false, false, measuredWidth);
        }
    }

    private void u() {
        int i11 = this.f22628a;
        if (i11 == 2) {
            A();
        } else if (i11 == 1) {
            B();
        }
    }

    private void v() {
        FrameLayout frameLayout = this.f22636k;
        if (frameLayout != null) {
            frameLayout.removeView(this.f22640r);
        }
    }

    private void w() {
        RefreshHeaderLayout refreshHeaderLayout = this.f22635i;
        if (refreshHeaderLayout != null) {
            refreshHeaderLayout.removeView(this.f22639q);
        }
    }

    private void x(int i11, Interpolator interpolator, int i12, int i13) {
        if (this.f22644x == null) {
            this.f22644x = new ValueAnimator();
        }
        this.f22644x.removeAllUpdateListeners();
        this.f22644x.removeAllListeners();
        this.f22644x.cancel();
        this.f22644x.setIntValues(i12, i13);
        this.f22644x.setDuration(i11);
        this.f22644x.setInterpolator(interpolator);
        this.f22644x.addUpdateListener(this.f22645y);
        this.f22644x.addListener(this.f22646z);
        this.f22644x.start();
    }

    private void y() {
        this.A.a(true, this.f22639q.getMeasuredWidth(), this.f22632e);
        int measuredWidth = this.f22639q.getMeasuredWidth();
        x(400, new AccelerateInterpolator(), this.f22635i.getMeasuredWidth(), measuredWidth);
    }

    private void z() {
        this.A.onComplete();
        x(400, new DecelerateInterpolator(), this.f22635i.getMeasuredWidth(), 0);
    }

    public LinearLayout getFooterContainer() {
        l();
        return this.f22638p;
    }

    public LinearLayout getHeaderContainer() {
        m();
        return this.f22637o;
    }

    public RecyclerView.Adapter getIAdapter() {
        return ((WrapperAdapter) getAdapter()).n();
    }

    public View getLoadMoreFooterView() {
        return this.f22640r;
    }

    public View getRefreshHeaderView() {
        return this.f22639q;
    }

    public boolean k() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() <= 0) {
            return true;
        }
        View childAt = getChildAt(0);
        return getChildLayoutPosition(childAt) == 0 && childAt.getRight() == this.f22635i.getRight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            this.f22641s = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f22642v = (int) (MotionEventCompat.getX(motionEvent, actionIndex) + 0.5f);
            this.f22643w = (int) (MotionEventCompat.getY(motionEvent, actionIndex) + 0.5f);
        } else if (actionMasked == 5) {
            this.f22641s = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            this.f22642v = (int) (MotionEventCompat.getX(motionEvent, actionIndex) + 0.5f);
            this.f22643w = (int) (MotionEventCompat.getY(motionEvent, actionIndex) + 0.5f);
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        View view = this.f22639q;
        if (view == null || view.getMeasuredWidth() <= this.f22632e) {
            return;
        }
        this.f22632e = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 0) {
            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
            this.f22641s = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f22642v = q(motionEvent, actionIndex);
            this.f22643w = r(motionEvent, actionIndex);
        } else if (actionMasked == 1) {
            u();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.f22641s);
            if (iFindPointerIndex < 0) {
                Log.e(H, "Error processing scroll; pointer index for id " + iFindPointerIndex + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int iQ = q(motionEvent, iFindPointerIndex);
            int iR = r(motionEvent, iFindPointerIndex);
            int i11 = this.f22642v - iQ;
            this.f22642v = iQ;
            this.f22643w = iR;
            if (isEnabled() && this.f22630c && this.f22639q != null && s() && k()) {
                int measuredWidth = this.f22635i.getMeasuredWidth();
                int measuredWidth2 = this.f22639q.getMeasuredWidth();
                if (i11 > 0 && this.f22628a == 0) {
                    setStatus(1);
                    this.A.a(false, measuredWidth2, this.f22632e);
                } else if (i11 < 0) {
                    if (this.f22628a == 1 && measuredWidth <= 0) {
                        setStatus(0);
                    }
                    if (this.f22628a != 0) {
                    }
                }
                int i12 = this.f22628a;
                if (i12 == 1 || i12 == 2) {
                    if (measuredWidth >= measuredWidth2) {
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
            this.f22641s = MotionEventCompat.getPointerId(motionEvent, actionIndex2);
            this.f22642v = q(motionEvent, actionIndex2);
            this.f22643w = r(motionEvent, actionIndex2);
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
        setAdapter(new WrapperAdapter(adapter, this.f22635i, this.f22637o, this.f22638p, this.f22636k));
    }

    public void setLoadMoreEnabled(boolean z11) {
        this.f22631d = z11;
        if (!z11) {
            removeOnScrollListener(this.B);
        } else {
            removeOnScrollListener(this.B);
            addOnScrollListener(this.B);
        }
    }

    public void setLoadMoreFooterView(View view) {
        if (this.f22640r != null) {
            v();
        }
        if (this.f22640r != view) {
            this.f22640r = view;
            n();
            this.f22636k.addView(view);
        }
    }

    public void setOnLoadMoreListener(t.a aVar) {
        this.f22634g = aVar;
    }

    public void setOnRefreshListener(t.b bVar) {
        this.f22633f = bVar;
    }

    public void setRefreshEnabled(boolean z11) {
        this.f22630c = z11;
    }

    public void setRefreshFinalMoveOffset(int i11) {
        this.f22632e = i11;
    }

    public void setRefreshHeaderView(View view) {
        if (!(view instanceof t.d)) {
            throw new ClassCastException("Refresh header view must be an implement of RefreshTrigger");
        }
        if (this.f22639q != null) {
            w();
        }
        if (this.f22639q != view) {
            this.f22639q = view;
            o();
            this.f22635i.addView(view);
        }
    }

    public void setRefreshing(boolean z11) {
        int i11 = this.f22628a;
        if (i11 == 0 && z11) {
            this.f22629b = true;
            setStatus(1);
            y();
        } else {
            if (i11 == 3 && !z11) {
                this.f22629b = false;
                z();
                return;
            }
            this.f22629b = false;
            Log.w(H, "isRefresh = " + z11 + " current status = " + this.f22628a);
        }
    }

    public TPPaginationHorizontalRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPPaginationHorizontalRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22641s = -1;
        this.f22642v = 0;
        this.f22643w = 0;
        this.f22645y = new a();
        this.f22646z = new b();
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
        View viewInflate = LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f22636k, false);
        if (viewInflate != null) {
            setLoadMoreFooterView(viewInflate);
        }
    }

    public void setRefreshHeaderView(@LayoutRes int i11) {
        o();
        View viewInflate = LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f22635i, false);
        if (viewInflate != null) {
            setRefreshHeaderView(viewInflate);
        }
    }
}
