package com.tplink.libbaseui.base.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.Px;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinearSlideItemLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/libbaseui/base/widget/LinearSlideItemLayout;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "getItemOffsets", "", "a", "I", "space", "<init>", "(I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LinearSlideItemLayout extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int space;

    public LinearSlideItemLayout(@Px int i11) {
        this.space = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        kotlin.jvm.internal.j.h(outRect, "outRect");
        kotlin.jvm.internal.j.h(view, "view");
        kotlin.jvm.internal.j.h(parent, "parent");
        kotlin.jvm.internal.j.h(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            outRect.left = this.space;
            return;
        }
        RecyclerView.Adapter adapter = parent.getAdapter();
        boolean z11 = false;
        if (adapter != null && (itemCount = adapter.getItemCount()) > 0 && childAdapterPosition == itemCount - 1) {
            z11 = true;
        }
        if (z11) {
            outRect.right = this.space;
        } else {
            super.getItemOffsets(outRect, view, parent, state);
        }
    }
}
