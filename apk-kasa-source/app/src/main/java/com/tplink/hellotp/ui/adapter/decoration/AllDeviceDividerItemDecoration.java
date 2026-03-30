package com.tplink.hellotp.ui.adapter.decoration;

import android.R;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import fn.a;

/* JADX INFO: loaded from: classes3.dex */
public class AllDeviceDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f22308g = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f22309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f22310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f22311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f22314f;

    private boolean a(View view, RecyclerView recyclerView, int i11) {
        if (this.f22312d) {
            return true;
        }
        return this.f22314f.e4(i11, recyclerView.getChildViewHolder(view));
    }

    public void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < (childCount - (!this.f22313e ? 1 : 0)) - (this.f22314f.H3() ? 1 : 0); i11++) {
            View childAt = recyclerView.getChildAt(i11);
            if (a(childAt, recyclerView, i11)) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                int iB3 = this.f22314f.b3(i11, recyclerView.getChildViewHolder(childAt));
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                if (iB3 == 0) {
                    this.f22309a.setBounds(paddingLeft, bottom, width, this.f22309a.getIntrinsicHeight() + bottom);
                    this.f22309a.draw(canvas);
                } else if (iB3 == 1) {
                    this.f22310b.setBounds(paddingLeft, bottom, width, this.f22310b.getIntrinsicHeight() + bottom);
                    this.f22310b.draw(canvas);
                } else if (iB3 == 2) {
                    this.f22311c.setBounds(paddingLeft, bottom, width, this.f22311c.getIntrinsicHeight() + bottom);
                    this.f22311c.draw(canvas);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int iIndexOfChild = recyclerView.indexOfChild(view);
        if (!a(view, recyclerView, iIndexOfChild) || (!this.f22313e && iIndexOfChild == recyclerView.getAdapter().getItemCount() - 1)) {
            super.getItemOffsets(rect, view, recyclerView, state);
            return;
        }
        int iB3 = this.f22314f.b3(iIndexOfChild, recyclerView.getChildViewHolder(view));
        if (iB3 == 0) {
            rect.set(0, 0, 0, this.f22309a.getIntrinsicHeight());
        } else if (iB3 == 1) {
            rect.set(0, 0, 0, this.f22310b.getIntrinsicHeight());
        } else if (iB3 == 2) {
            rect.set(0, 0, 0, this.f22311c.getIntrinsicHeight());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        drawVertical(canvas, recyclerView);
    }
}
