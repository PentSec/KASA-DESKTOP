package com.tplink.libtpcontrols.horizontalscrollpage;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class HorizontalPageLayoutManager extends RecyclerView.LayoutManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68778g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68779i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f68772a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68773b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68774c = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SparseArray<Rect> f68780k = new SparseArray<>();

    public HorizontalPageLayoutManager(int i11, int i12) {
        this.f68775d = i11;
        this.f68776e = i12;
        this.f68777f = i11 * i12;
    }

    private int k() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int l() {
        return (getWidth() - getPaddingStart()) - getPaddingEnd();
    }

    private void m(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.isPreLayout()) {
            return;
        }
        Rect rect = new Rect(getPaddingStart() + this.f68774c, getPaddingTop(), ((getWidth() - getPaddingStart()) - getPaddingEnd()) + this.f68774c, (getHeight() - getPaddingTop()) - getPaddingBottom());
        Rect rect2 = new Rect();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            rect2.left = getDecoratedLeft(childAt);
            rect2.top = getDecoratedTop(childAt);
            rect2.right = getDecoratedRight(childAt);
            rect2.bottom = getDecoratedBottom(childAt);
            if (!Rect.intersects(rect, rect2)) {
                removeAndRecycleView(childAt, recycler);
            }
        }
        for (int i12 = 0; i12 < getItemCount(); i12++) {
            if (Rect.intersects(rect, this.f68780k.get(i12))) {
                View viewForPosition = recycler.getViewForPosition(i12);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, this.f68778g, this.f68779i);
                Rect rect3 = this.f68780k.get(i12);
                int i13 = rect3.left;
                int i14 = this.f68774c;
                layoutDecorated(viewForPosition, i13 - i14, rect3.top, rect3.right - i14, rect3.bottom);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return null;
    }

    public void n(boolean z11) {
        this.f68772a = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        this.f68774c = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        if (state.isPreLayout()) {
            return;
        }
        int iL = l() / this.f68776e;
        int iK = k();
        int i11 = this.f68775d;
        int i12 = iK / i11;
        int i13 = 1;
        this.f68778g = (this.f68776e - 1) * iL;
        this.f68779i = (i11 - 1) * i12;
        int itemCount = (getItemCount() / this.f68777f) + (getItemCount() % this.f68777f == 0 ? 0 : 1);
        int width = (itemCount - 1) * getWidth();
        this.f68773b = width;
        if (this.f68772a) {
            this.f68773b = -width;
        }
        detachAndScrapAttachedViews(recycler);
        int itemCount2 = getItemCount();
        int i14 = 0;
        while (i14 < itemCount) {
            int i15 = 0;
            while (i15 < this.f68775d) {
                int i16 = 0;
                while (true) {
                    int i17 = this.f68776e;
                    if (i16 >= i17) {
                        break;
                    }
                    int i18 = (this.f68777f * i14) + (i17 * i15) + i16;
                    if (i18 == itemCount2) {
                        i15 = this.f68775d;
                        i14 = itemCount;
                        break;
                    }
                    View viewForPosition = recycler.getViewForPosition(i18);
                    addView(viewForPosition);
                    measureChildWithMargins(viewForPosition, this.f68778g, this.f68779i);
                    int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
                    int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition);
                    Rect rect = this.f68780k.get(i18);
                    if (rect == null) {
                        rect = new Rect();
                    }
                    int iL2 = (l() * i14) + (i16 * iL);
                    int i19 = i15 * i12;
                    if (this.f68772a) {
                        iL2 = ((this.f68776e - 1) * iL) + (-iL2);
                    }
                    rect.set(iL2, i19, decoratedMeasuredWidth + iL2, decoratedMeasuredHeight + i19);
                    this.f68780k.put(i18, rect);
                    i16++;
                    i13 = 1;
                }
                i15 += i13;
            }
            removeAndRecycleAllViews(recycler);
            i14++;
        }
        m(recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachAndScrapAttachedViews(recycler);
        int i12 = this.f68774c;
        int i13 = i12 + i11;
        if (this.f68772a) {
            int i14 = this.f68773b;
            if (i13 < i14) {
                i11 = i12 - i14;
            } else if (i13 > 0) {
                i11 = i12;
            }
        } else {
            int i15 = this.f68773b;
            if (i13 > i15) {
                i11 = i15 - i12;
            } else if (i13 < 0) {
                i11 = -i12;
            }
        }
        this.f68774c = i12 + i11;
        offsetChildrenHorizontal(-i11);
        m(recycler, state);
        return i11;
    }
}
