package com.tplink.hellotp.ui.adapter.decoration;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;

/* JADX INFO: loaded from: classes3.dex */
public class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f22321e = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f22322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22325d;

    public DividerItemDecoration(Context context, int i11) {
        this.f22324c = false;
        this.f22325d = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f22321e);
        this.f22322a = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(i11);
    }

    private boolean b(View view, RecyclerView recyclerView) {
        if (this.f22324c) {
            return true;
        }
        return !(recyclerView.getChildViewHolder(view) instanceof SimpleSectionedRecyclerViewAdapter.SectionViewHolder);
    }

    public void a(boolean z11) {
        this.f22324c = z11;
    }

    public void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop();
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f22325d ? 1 : 0); i11++) {
            View childAt = recyclerView.getChildAt(i11);
            if (b(childAt, recyclerView)) {
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
                this.f22322a.setBounds(right, paddingTop, this.f22322a.getIntrinsicHeight() + right, height);
                this.f22322a.draw(canvas);
            }
        }
    }

    public void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f22325d ? 1 : 0); i11++) {
            View childAt = recyclerView.getChildAt(i11);
            if (b(childAt, recyclerView)) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                this.f22322a.setBounds(paddingLeft, bottom, width, this.f22322a.getIntrinsicHeight() + bottom);
                this.f22322a.draw(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!b(view, recyclerView) || (!this.f22325d && recyclerView.indexOfChild(view) == recyclerView.getAdapter().getItemCount() - 1)) {
            super.getItemOffsets(rect, view, recyclerView, state);
        } else if (this.f22323b == 1) {
            rect.set(0, 0, 0, this.f22322a.getIntrinsicHeight());
        } else {
            rect.set(0, 0, this.f22322a.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        if (this.f22323b == 1) {
            drawVertical(canvas, recyclerView);
        } else {
            drawHorizontal(canvas, recyclerView);
        }
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation");
        }
        this.f22323b = i11;
    }

    public DividerItemDecoration(Context context, int i11, int i12) {
        this.f22324c = false;
        this.f22325d = true;
        this.f22322a = ContextCompat.getDrawable(context, i12);
        setOrientation(i11);
    }

    public DividerItemDecoration(Context context, int i11, int i12, boolean z11) {
        this.f22324c = false;
        this.f22325d = z11;
        this.f22322a = ContextCompat.getDrawable(context, i12);
        setOrientation(i11);
    }
}
