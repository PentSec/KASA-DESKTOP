package com.tplink.hellotp.ui.adapter.decoration;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PartDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f22331f = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f22332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22334c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Integer> f22336e;

    public PartDividerItemDecoration(Context context, int i11, int i12, boolean z11) {
        this.f22335d = z11;
        this.f22332a = ContextCompat.getDrawable(context, i12);
        setOrientation(i11);
    }

    private boolean a(int i11) {
        List<Integer> list = this.f22336e;
        if (list != null && !list.isEmpty()) {
            for (Integer num : this.f22336e) {
                if (num.intValue() > 0 && num.intValue() == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean c(View view, RecyclerView recyclerView) {
        if (this.f22334c) {
            return true;
        }
        return !(recyclerView.getChildViewHolder(view) instanceof SimpleSectionedRecyclerViewAdapter.SectionViewHolder);
    }

    public void b(List<Integer> list) {
        this.f22336e = list;
    }

    public void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop();
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f22335d ? 1 : 0); i11++) {
            if (!a(i11)) {
                View childAt = recyclerView.getChildAt(i11);
                if (c(childAt, recyclerView)) {
                    int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
                    this.f22332a.setBounds(right, paddingTop, this.f22332a.getIntrinsicHeight() + right, height);
                    this.f22332a.draw(canvas);
                }
            }
        }
    }

    public void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount - (!this.f22335d ? 1 : 0); i11++) {
            if (!a(i11)) {
                View childAt = recyclerView.getChildAt(i11);
                if (c(childAt, recyclerView)) {
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                    this.f22332a.setBounds(paddingLeft, bottom, width, this.f22332a.getIntrinsicHeight() + bottom);
                    this.f22332a.draw(canvas);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!c(view, recyclerView) || (!this.f22335d && recyclerView.indexOfChild(view) == recyclerView.getAdapter().getItemCount() - 1)) {
            super.getItemOffsets(rect, view, recyclerView, state);
        } else if (this.f22333b == 1) {
            rect.set(0, 0, 0, this.f22332a.getIntrinsicHeight());
        } else {
            rect.set(0, 0, this.f22332a.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        if (this.f22333b == 1) {
            drawVertical(canvas, recyclerView);
        } else {
            drawHorizontal(canvas, recyclerView);
        }
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation");
        }
        this.f22333b = i11;
    }
}
