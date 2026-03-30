package com.handmark.pulltorefresh.library;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.internal.LoadingLayout;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes2.dex */
public class PullToRefreshListView extends PullToRefreshAdapterViewBase<ListView> {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private LoadingLayout f9494p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private LoadingLayout f9495v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private FrameLayout f9496x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f9497y1;

    protected class InternalListView extends ListView implements com.handmark.pulltorefresh.library.internal.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f9498a;

        public InternalListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9498a = false;
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            try {
                super.dispatchDraw(canvas);
            } catch (IndexOutOfBoundsException e11) {
                e11.printStackTrace();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            try {
                return super.dispatchTouchEvent(motionEvent);
            } catch (IndexOutOfBoundsException e11) {
                e11.printStackTrace();
                return false;
            }
        }

        @Override // android.widget.AdapterView
        public void setEmptyView(View view) {
            PullToRefreshListView.this.setEmptyView(view);
        }

        @Override // com.handmark.pulltorefresh.library.internal.a
        public void setEmptyViewInternal(View view) {
            super.setEmptyView(view);
        }

        @Override // android.widget.AdapterView
        public void setAdapter(ListAdapter listAdapter) {
            if (PullToRefreshListView.this.f9496x1 != null && !this.f9498a) {
                addFooterView(PullToRefreshListView.this.f9496x1, null, false);
                this.f9498a = true;
            }
            super.setAdapter(listAdapter);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9500a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f9500a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.MANUAL_REFRESH_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9500a[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9500a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @TargetApi(9)
    final class b extends InternalListView {
        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.view.View
        protected boolean overScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
            boolean zOverScrollBy = super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
            c.d(PullToRefreshListView.this, i11, i13, i12, i14, z11);
            return zOverScrollBy;
        }
    }

    public PullToRefreshListView(Context context) {
        super(context);
    }

    protected ListView Q(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ListView i(Context context, AttributeSet attributeSet) {
        ListView listViewQ = Q(context, attributeSet);
        listViewQ.setId(R.id.list);
        return listViewQ;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshBase
    protected com.handmark.pulltorefresh.library.b h(boolean z11, boolean z12) {
        com.handmark.pulltorefresh.library.b bVarH = super.h(z11, z12);
        if (this.f9497y1) {
            PullToRefreshBase.Mode mode = getMode();
            if (z11 && mode.showHeaderLoadingLayout()) {
                bVarH.a(this.f9494p1);
            }
            if (z12 && mode.showFooterLoadingLayout()) {
                bVarH.a(this.f9495v1);
            }
        }
        return bVarH;
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void l(TypedArray typedArray) {
        super.l(typedArray);
        boolean z11 = typedArray.getBoolean(n.PullToRefresh_ptrListViewExtrasEnabled, true);
        this.f9497y1 = z11;
        if (z11) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 1);
            FrameLayout frameLayout = new FrameLayout(getContext());
            LoadingLayout loadingLayoutG = g(getContext(), PullToRefreshBase.Mode.PULL_FROM_START, typedArray);
            this.f9494p1 = loadingLayoutG;
            loadingLayoutG.setVisibility(8);
            frameLayout.addView(this.f9494p1, layoutParams);
            ((ListView) this.f9468q).addHeaderView(frameLayout, null, false);
            this.f9496x1 = new FrameLayout(getContext());
            LoadingLayout loadingLayoutG2 = g(getContext(), PullToRefreshBase.Mode.PULL_FROM_END, typedArray);
            this.f9495v1 = loadingLayoutG2;
            loadingLayoutG2.setVisibility(8);
            this.f9496x1.addView(this.f9495v1, layoutParams);
            if (typedArray.hasValue(n.PullToRefresh_ptrScrollingWhileRefreshingEnabled)) {
                return;
            }
            setScrollingWhileRefreshingEnabled(true);
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void x(boolean z11) {
        LoadingLayout footerLayout;
        int count;
        int scrollY;
        LoadingLayout loadingLayout;
        LoadingLayout loadingLayout2;
        ListAdapter adapter = ((ListView) this.f9468q).getAdapter();
        if (!this.f9497y1 || !getShowViewWhileRefreshing() || adapter == null || adapter.isEmpty()) {
            super.x(z11);
            return;
        }
        super.x(false);
        int i11 = a.f9500a[getCurrentMode().ordinal()];
        if (i11 == 1 || i11 == 2) {
            footerLayout = getFooterLayout();
            LoadingLayout loadingLayout3 = this.f9495v1;
            LoadingLayout loadingLayout4 = this.f9494p1;
            count = ((ListView) this.f9468q).getCount() - 1;
            scrollY = getScrollY() - getFooterSize();
            loadingLayout = loadingLayout3;
            loadingLayout2 = loadingLayout4;
        } else {
            footerLayout = getHeaderLayout();
            loadingLayout = this.f9494p1;
            loadingLayout2 = this.f9495v1;
            scrollY = getScrollY() + getHeaderSize();
            count = 0;
        }
        footerLayout.k();
        footerLayout.a();
        loadingLayout2.setVisibility(8);
        loadingLayout.setVisibility(0);
        loadingLayout.g();
        if (z11) {
            j();
            setHeaderScroll(scrollY);
            ((ListView) this.f9468q).setSelection(count);
            E(0);
        }
    }

    @Override // com.handmark.pulltorefresh.library.PullToRefreshAdapterViewBase, com.handmark.pulltorefresh.library.PullToRefreshBase
    protected void z() {
        LoadingLayout footerLayout;
        LoadingLayout loadingLayout;
        int i11;
        if (!this.f9497y1) {
            super.z();
            return;
        }
        int i12 = a.f9500a[getCurrentMode().ordinal()];
        int i13 = 1;
        if (i12 == 1 || i12 == 2) {
            footerLayout = getFooterLayout();
            loadingLayout = this.f9495v1;
            int count = ((ListView) this.f9468q).getCount() - 1;
            int footerSize = getFooterSize();
            i13 = Math.abs(((ListView) this.f9468q).getLastVisiblePosition() - count) <= 1 ? 1 : 0;
            i = count;
            i11 = footerSize;
        } else {
            footerLayout = getHeaderLayout();
            loadingLayout = this.f9494p1;
            i11 = -getHeaderSize();
            if (Math.abs(((ListView) this.f9468q).getFirstVisiblePosition() - 0) > 1) {
                i13 = 0;
            }
        }
        if (loadingLayout.getVisibility() == 0) {
            footerLayout.m();
            loadingLayout.setVisibility(8);
            if (i13 != 0 && getState() != PullToRefreshBase.State.MANUAL_REFRESHING) {
                ((ListView) this.f9468q).setSelection(i);
                setHeaderScroll(i11);
            }
        }
        super.z();
    }

    public PullToRefreshListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
