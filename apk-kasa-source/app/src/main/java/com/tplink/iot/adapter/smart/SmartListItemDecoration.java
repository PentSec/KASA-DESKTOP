package com.tplink.iot.adapter.smart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartActionAdapter;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class SmartListItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f24738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24739b;

    public SmartListItemDecoration(Context context) {
        Paint paint = new Paint();
        this.f24738a = paint;
        paint.setColor(context.getResources().getColor(R.color.divider_color));
        this.f24739b = context.getResources().getDimensionPixelSize(R.dimen.smart_action_padding_left);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        rect.set(0, 0, 0, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        int childCount = recyclerView.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = recyclerView.getChildAt(i11);
            RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
            View childAt2 = i11 < childCount + (-1) ? recyclerView.getChildAt(i11 + 1) : null;
            RecyclerView.ViewHolder childViewHolder2 = childAt2 != null ? recyclerView.getChildViewHolder(childAt2) : null;
            int left = childAt.getLeft();
            int right = childAt.getRight();
            int bottom = childAt.getBottom();
            int i12 = bottom + 1;
            if ((childViewHolder instanceof SmartActionAdapter.ActionHolder) && (childViewHolder2 instanceof SmartActionAdapter.ActionHolder)) {
                left += this.f24739b;
            }
            canvas.drawRect(left, bottom, right, i12, this.f24738a);
            i11++;
        }
    }
}
