package com.tplink.libbaseui.base.widget.decoration;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class CommonDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f65089e = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f65090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f65091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f65092c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f65093d;

    public CommonDividerItemDecoration(Context context, int i11, int i12, boolean z11) {
        this.f65093d = z11;
        this.f65090a = ContextCompat.getDrawable(context, i12);
        setOrientation(i11);
    }

    private boolean a(View view, RecyclerView recyclerView) {
        return true;
    }

    public void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop();
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f65093d ? 1 : 0); i11++) {
            View childAt = recyclerView.getChildAt(i11);
            if (a(childAt, recyclerView)) {
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
                this.f65090a.setBounds(right, paddingTop, this.f65090a.getIntrinsicHeight() + right, height);
                this.f65090a.draw(canvas);
            }
        }
    }

    public void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f65093d ? 1 : 0); i11++) {
            View childAt = recyclerView.getChildAt(i11);
            if (a(childAt, recyclerView)) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                this.f65090a.setBounds(paddingLeft, bottom, width, this.f65090a.getIntrinsicHeight() + bottom);
                this.f65090a.draw(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!a(view, recyclerView) || (!this.f65093d && recyclerView.indexOfChild(view) == recyclerView.getAdapter().getItemCount() - 1)) {
            super.getItemOffsets(rect, view, recyclerView, state);
        } else if (this.f65091b == 1) {
            rect.set(0, 0, 0, this.f65090a.getIntrinsicHeight());
        } else {
            rect.set(0, 0, this.f65090a.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        if (this.f65091b == 1) {
            drawVertical(canvas, recyclerView);
        } else {
            drawHorizontal(canvas, recyclerView);
        }
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation");
        }
        this.f65091b = i11;
    }
}
