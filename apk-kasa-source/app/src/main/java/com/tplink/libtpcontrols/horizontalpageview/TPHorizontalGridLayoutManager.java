package com.tplink.libtpcontrols.horizontalpageview;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class TPHorizontalGridLayoutManager extends GridLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseArray<Rect> f68750c;

    public TPHorizontalGridLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f68750c = new SparseArray<>();
    }

    private int k() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int l() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void m(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.isPreLayout()) {
            return;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), (getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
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
            if (Rect.intersects(rect, this.f68750c.get(i12))) {
                View viewForPosition = recycler.getViewForPosition(i12);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, this.f68748a, this.f68749b);
                Rect rect3 = this.f68750c.get(i12);
                layoutDecorated(viewForPosition, rect3.left, rect3.top, rect3.right, rect3.bottom);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return false;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        if (state.isPreLayout()) {
            return;
        }
        int iL = l() / 4;
        int iK = k() / 2;
        this.f68748a = iL * 3;
        this.f68749b = iK * 1;
        detachAndScrapAttachedViews(recycler);
        int itemCount = getItemCount();
        int i11 = 0;
        while (i11 < 2) {
            int i12 = 0;
            while (true) {
                if (i12 >= 4) {
                    break;
                }
                int i13 = (i11 * 4) + i12;
                if (i13 == itemCount) {
                    i11 = 2;
                    break;
                }
                View viewForPosition = recycler.getViewForPosition(i13);
                addView(viewForPosition);
                measureChildWithMargins(viewForPosition, this.f68748a, this.f68749b);
                int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
                int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition);
                Rect rect = this.f68750c.get(i13);
                if (rect == null) {
                    rect = new Rect();
                }
                int i14 = i12 * iL;
                int i15 = i11 * iK;
                rect.set(i14, i15, decoratedMeasuredWidth + i14, decoratedMeasuredHeight + i15);
                this.f68750c.put(i13, rect);
                i12++;
            }
            i11++;
        }
        removeAndRecycleAllViews(recycler);
        m(recycler, state);
    }

    public TPHorizontalGridLayoutManager(Context context, int i11, int i12, boolean z11) {
        super(context, i11, i12, z11);
        this.f68750c = new SparseArray<>();
    }
}
