package com.tplink.libwidgetui.common;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f71467e = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f71468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f71470c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f71471d = true;

    public DividerItemDecoration(Context context, int i11, int i12) {
        this.f71468a = ContextCompat.getDrawable(context, i12);
        setOrientation(i11);
    }

    private boolean a(View view, RecyclerView recyclerView) {
        if (this.f71470c) {
            return true;
        }
        return !(recyclerView.getChildViewHolder(view) instanceof SimpleSectionedRecyclerViewAdapter.SectionViewHolder);
    }

    public void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop();
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f71471d ? 1 : 0); i11++) {
            View childAt = recyclerView.getChildAt(i11);
            if (a(childAt, recyclerView)) {
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
                this.f71468a.setBounds(right, paddingTop, this.f71468a.getIntrinsicHeight() + right, height);
                this.f71468a.draw(canvas);
            }
        }
    }

    public void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f71471d ? 1 : 0); i11++) {
            View childAt = recyclerView.getChildAt(i11);
            if (a(childAt, recyclerView)) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                this.f71468a.setBounds(paddingLeft, bottom, width, this.f71468a.getIntrinsicHeight() + bottom);
                this.f71468a.draw(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!a(view, recyclerView) || (!this.f71471d && recyclerView.indexOfChild(view) == recyclerView.getAdapter().getItemCount() - 1)) {
            super.getItemOffsets(rect, view, recyclerView, state);
        } else if (this.f71469b == 1) {
            rect.set(0, 0, 0, this.f71468a.getIntrinsicHeight());
        } else {
            rect.set(0, 0, this.f71468a.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        if (this.f71469b == 1) {
            drawVertical(canvas, recyclerView);
        } else {
            drawHorizontal(canvas, recyclerView);
        }
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation");
        }
        this.f71469b = i11;
    }
}
