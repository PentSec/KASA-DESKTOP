package com.tplink.hellotp.ui.adapter.decoration;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import fn.a;

/* JADX INFO: loaded from: classes3.dex */
public class AllLineItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f22315f = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f22316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22317b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22318c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22319d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f22320e;

    public AllLineItemDecoration(Context context, int i11) {
        this.f22316a = ContextCompat.getDrawable(context, i11);
    }

    private boolean b(View view, RecyclerView recyclerView, int i11) {
        if (this.f22318c) {
            return true;
        }
        return this.f22320e.e4(i11, recyclerView.getChildViewHolder(view));
    }

    public void a(a aVar) {
        this.f22320e = aVar;
    }

    public void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (b(childAt, recyclerView, childAdapterPosition) && childAdapterPosition != recyclerView.getAdapter().getItemCount() - 1) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                this.f22316a.setBounds(paddingLeft, bottom, width, this.f22316a.getIntrinsicHeight() + bottom);
                this.f22316a.draw(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (!b(view, recyclerView, childAdapterPosition) || (!this.f22319d && childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1)) {
            super.getItemOffsets(rect, view, recyclerView, state);
        } else {
            rect.set(0, 0, 0, this.f22316a.getIntrinsicHeight());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        drawVertical(canvas, recyclerView);
    }
}
