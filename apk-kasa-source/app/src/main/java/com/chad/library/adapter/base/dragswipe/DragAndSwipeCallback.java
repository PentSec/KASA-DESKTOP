package com.chad.library.adapter.base.dragswipe;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import u0.a;

/* JADX INFO: loaded from: classes.dex */
public class DragAndSwipeCallback extends ItemTouchHelper.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f3569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3572d;

    private boolean a(@NonNull RecyclerView.ViewHolder viewHolder) {
        int itemViewType = viewHolder.getItemViewType();
        return itemViewType == 268435729 || itemViewType == 268436002 || itemViewType == 268436275 || itemViewType == 268436821;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        if (a(viewHolder)) {
            return;
        }
        View view = viewHolder.itemView;
        int i11 = a.BaseQuickAdapter_dragging_support;
        if (view.getTag(i11) != null && ((Boolean) viewHolder.itemView.getTag(i11)).booleanValue()) {
            viewHolder.itemView.setTag(i11, Boolean.FALSE);
        }
        View view2 = viewHolder.itemView;
        int i12 = a.BaseQuickAdapter_swiping_support;
        if (view2.getTag(i12) == null || !((Boolean) viewHolder.itemView.getTag(i12)).booleanValue()) {
            return;
        }
        viewHolder.itemView.setTag(i12, Boolean.FALSE);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getMoveThreshold(@NonNull RecyclerView.ViewHolder viewHolder) {
        return this.f3569a;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        return a(viewHolder) ? ItemTouchHelper.Callback.makeMovementFlags(0, 0) : ItemTouchHelper.Callback.makeMovementFlags(this.f3571c, this.f3572d);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeThreshold(@NonNull RecyclerView.ViewHolder viewHolder) {
        return this.f3570b;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDrawOver(@NonNull Canvas c11, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
        super.onChildDrawOver(c11, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
        if (actionState != 1 || a(viewHolder)) {
            return;
        }
        View view = viewHolder.itemView;
        c11.save();
        if (dX > 0.0f) {
            c11.clipRect(view.getLeft(), view.getTop(), view.getLeft() + dX, view.getBottom());
            c11.translate(view.getLeft(), view.getTop());
        } else {
            c11.clipRect(view.getRight() + dX, view.getTop(), view.getRight(), view.getBottom());
            c11.translate(view.getRight() + dX, view.getTop());
        }
        c11.restore();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder source, @NonNull RecyclerView.ViewHolder target) {
        return source.getItemViewType() == target.getItemViewType();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onMoved(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder source, int fromPos, @NonNull RecyclerView.ViewHolder target, int toPos, int x11, int y11) {
        super.onMoved(recyclerView, source, fromPos, target, toPos, x11, y11);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int actionState) {
        if (actionState == 2 && !a(viewHolder)) {
            viewHolder.itemView.setTag(a.BaseQuickAdapter_dragging_support, Boolean.TRUE);
        } else if (actionState == 1 && !a(viewHolder)) {
            viewHolder.itemView.setTag(a.BaseQuickAdapter_swiping_support, Boolean.TRUE);
        }
        super.onSelectedChanged(viewHolder, actionState);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
        a(viewHolder);
    }
}
