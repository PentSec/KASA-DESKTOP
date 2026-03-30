package com.handmark.pulltorefresh.library;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.internal.IndicatorLayout;
import com.tplink.libtpcontrols.g;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PullToRefreshAdapterViewBase<T extends AbsListView> extends PullToRefreshBase<T> implements AbsListView.OnScrollListener {
    private AbsListView.OnScrollListener P;
    private View Q;
    private IndicatorLayout W;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f9453b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f9454i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private IndicatorLayout f9455p0;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9456a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f9456a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9456a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PullToRefreshAdapterViewBase(Context context) {
        super(context);
        this.f9454i1 = true;
        ((AbsListView) this.f9468q).setOnScrollListener(this);
    }

    private void J() {
        IndicatorLayout indicatorLayout;
        IndicatorLayout indicatorLayout2;
        PullToRefreshBase.Mode mode = getMode();
        FrameLayout refreshableViewWrapper = getRefreshableViewWrapper();
        if (mode.showHeaderLoadingLayout() && this.W == null) {
            this.W = new IndicatorLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_START);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = getResources().getDimensionPixelSize(g.indicator_right_padding);
            layoutParams.gravity = 53;
            refreshableViewWrapper.addView(this.W, layoutParams);
        } else if (!mode.showHeaderLoadingLayout() && (indicatorLayout = this.W) != null) {
            refreshableViewWrapper.removeView(indicatorLayout);
            this.W = null;
        }
        if (mode.showFooterLoadingLayout() && this.f9455p0 == null) {
            this.f9455p0 = new IndicatorLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_END);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.rightMargin = getResources().getDimensionPixelSize(g.indicator_right_padding);
            layoutParams2.gravity = 85;
            refreshableViewWrapper.addView(this.f9455p0, layoutParams2);
            return;
        }
        if (mode.showFooterLoadingLayout() || (indicatorLayout2 = this.f9455p0) == null) {
            return;
        }
        refreshableViewWrapper.removeView(indicatorLayout2);
        this.f9455p0 = null;
    }

    private static FrameLayout.LayoutParams K(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return null;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams2.gravity = ((LinearLayout.LayoutParams) layoutParams).gravity;
            return layoutParams2;
        }
        layoutParams2.gravity = 17;
        return layoutParams2;
    }

    private boolean L() {
        View childAt;
        Adapter adapter = ((AbsListView) this.f9468q).getAdapter();
        if (adapter == null || adapter.isEmpty()) {
            return true;
        }
        return ((AbsListView) this.f9468q).getFirstVisiblePosition() <= 1 && (childAt = ((AbsListView) this.f9468q).getChildAt(0)) != null && childAt.getTop() >= ((AbsListView) this.f9468q).getTop();
    }

    private boolean M() {
        Adapter adapter = ((AbsListView) this.f9468q).getAdapter();
        if (adapter == null || adapter.isEmpty()) {
            return true;
        }
        int count = ((AbsListView) this.f9468q).getCount() - 1;
        int lastVisiblePosition = ((AbsListView) this.f9468q).getLastVisiblePosition();
        if (lastVisiblePosition >= count - 1) {
            View childAt = ((AbsListView) this.f9468q).getChildAt(lastVisiblePosition - ((AbsListView) this.f9468q).getFirstVisiblePosition());
            return childAt != null && childAt.getBottom() <= ((AbsListView) this.f9468q).getBottom();
        }
        return false;
    }

    private void N() {
        if (this.W != null) {
            getRefreshableViewWrapper().removeView(this.W);
            this.W = null;
        }
        if (this.f9455p0 != null) {
            getRefreshableViewWrapper().removeView(this.f9455p0);
            this.f9455p0 = null;
        }
    }

    private void O() {
        if (this.W != null) {
            if (s() || !r()) {
                if (this.W.b()) {
                    this.W.a();
                }
            } else if (!this.W.b()) {
                this.W.e();
            }
        }
        if (this.f9455p0 != null) {
            if (s() || !q()) {
                if (this.f9455p0.b()) {
                    this.f9455p0.a();
                }
            } else {
                if (this.f9455p0.b()) {
                    return;
                }
                this.f9455p0.e();
            }
        }
    }

    private boolean getShowIndicatorInternal() {
        return this.f9453b1 && n();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void I() {
        super.I();
        if (getShowIndicatorInternal()) {
            J();
        } else {
            N();
        }
    }

    public boolean getShowIndicator() {
        return this.f9453b1;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void l(TypedArray typedArray) {
        this.f9453b1 = typedArray.getBoolean(n.PullToRefresh_ptrShowIndicator, !o());
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        if (getShowIndicatorInternal()) {
            O();
        }
        AbsListView.OnScrollListener onScrollListener = this.P;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
        View view = this.Q;
        if (view == null || this.f9454i1) {
            return;
        }
        view.scrollTo(-i11, -i12);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i11) {
        AbsListView.OnScrollListener onScrollListener = this.P;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i11);
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean q() {
        return M();
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected boolean r() {
        return L();
    }

    public void setAdapter(ListAdapter listAdapter) {
        ((AdapterView) this.f9468q).setAdapter(listAdapter);
    }

    public final void setEmptyView(View view) {
        FrameLayout refreshableViewWrapper = getRefreshableViewWrapper();
        if (view != null) {
            view.setClickable(true);
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            FrameLayout.LayoutParams layoutParamsK = K(view.getLayoutParams());
            if (layoutParamsK != null) {
                refreshableViewWrapper.addView(view, layoutParamsK);
            } else {
                refreshableViewWrapper.addView(view);
            }
        }
        T t11 = this.f9468q;
        if (t11 instanceof com.handmark.pulltorefresh.library.internal.a) {
            ((com.handmark.pulltorefresh.library.internal.a) t11).setEmptyViewInternal(view);
        } else {
            ((AbsListView) t11).setEmptyView(view);
        }
        this.Q = view;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        ((AbsListView) this.f9468q).setOnItemClickListener(onItemClickListener);
    }

    public final void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.P = onScrollListener;
    }

    public final void setScrollEmptyView(boolean z11) {
        this.f9454i1 = z11;
    }

    public void setShowIndicator(boolean z11) {
        this.f9453b1 = z11;
        if (getShowIndicatorInternal()) {
            J();
        } else {
            N();
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void v() {
        super.v();
        if (getShowIndicatorInternal()) {
            int i11 = a.f9456a[getCurrentMode().ordinal()];
            if (i11 == 1) {
                this.f9455p0.c();
            } else {
                if (i11 != 2) {
                    return;
                }
                this.W.c();
            }
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void x(boolean z11) {
        super.x(z11);
        if (getShowIndicatorInternal()) {
            O();
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void y() {
        super.y();
        if (getShowIndicatorInternal()) {
            int i11 = a.f9456a[getCurrentMode().ordinal()];
            if (i11 == 1) {
                this.f9455p0.d();
            } else {
                if (i11 != 2) {
                    return;
                }
                this.W.d();
            }
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void z() {
        super.z();
        if (getShowIndicatorInternal()) {
            O();
        }
    }

    public PullToRefreshAdapterViewBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9454i1 = true;
        ((AbsListView) this.f9468q).setOnScrollListener(this);
    }

    public final void setOnLastItemVisibleListener(PullToRefreshBase.b bVar) {
    }
}
