package com.tplink.pulltorefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.tplink.pulltorefresh.PullToRefreshBase;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PullToRefreshAdapterViewBase<T extends AbsListView> extends PullToRefreshBase<T> implements AbsListView.OnScrollListener {
    private int B;
    private AbsListView.OnScrollListener H;
    private View I;
    private FrameLayout L;
    private ImageView M;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            T t11 = PullToRefreshAdapterViewBase.this.f71597r;
            if (t11 instanceof ListView) {
                ((ListView) t11).setSelection(0);
            } else if (t11 instanceof GridView) {
                ((GridView) t11).setSelection(0);
            }
        }
    }

    public PullToRefreshAdapterViewBase(Context context) {
        super(context);
        this.B = -1;
        ((AbsListView) this.f71597r).setOnScrollListener(this);
    }

    private boolean l() {
        View childAt;
        if (((AbsListView) this.f71597r).getCount() == 0) {
            return true;
        }
        return ((AbsListView) this.f71597r).getFirstVisiblePosition() == 0 && (childAt = ((AbsListView) this.f71597r).getChildAt(0)) != null && childAt.getTop() >= ((AbsListView) this.f71597r).getTop();
    }

    private boolean m() {
        int count = ((AbsListView) this.f71597r).getCount();
        int lastVisiblePosition = ((AbsListView) this.f71597r).getLastVisiblePosition();
        if (count == 0) {
            return true;
        }
        if (lastVisiblePosition == count - 1) {
            View childAt = ((AbsListView) this.f71597r).getChildAt(lastVisiblePosition - ((AbsListView) this.f71597r).getFirstVisiblePosition());
            return childAt != null && childAt.getBottom() <= ((AbsListView) this.f71597r).getBottom();
        }
        return false;
    }

    @Override // com.tplink.pulltorefresh.PullToRefreshBase
    protected boolean e() {
        return l();
    }

    @Override // com.tplink.pulltorefresh.PullToRefreshBase
    protected boolean f() {
        return m();
    }

    @Override // android.view.View
    public abstract ContextMenu.ContextMenuInfo getContextMenuInfo();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.pulltorefresh.PullToRefreshBase
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void a(Context context, T t11) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.addView(t11, -1, -1);
        addView(this.L, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        AbsListView.OnScrollListener onScrollListener = this.H;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i11, i12, i13);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i11) {
        AbsListView.OnScrollListener onScrollListener = this.H;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i11);
        }
    }

    public void setBackToTopView(ImageView imageView) {
        this.M = imageView;
        imageView.setOnClickListener(new a());
    }

    public final void setEmptyView(View view) {
        View view2 = this.I;
        if (view2 != null) {
            this.L.removeView(view2);
        }
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(view);
            }
            this.L.addView(view, -1, -1);
        }
        T t11 = this.f71597r;
        if (t11 instanceof sd0.a) {
            ((sd0.a) t11).setEmptyViewInternal(view);
        } else {
            ((AbsListView) t11).setEmptyView(view);
        }
    }

    public final void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.H = onScrollListener;
    }

    public PullToRefreshAdapterViewBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = -1;
        ((AbsListView) this.f71597r).setOnScrollListener(this);
    }

    public final void setOnLastItemVisibleListener(PullToRefreshBase.a aVar) {
    }
}
