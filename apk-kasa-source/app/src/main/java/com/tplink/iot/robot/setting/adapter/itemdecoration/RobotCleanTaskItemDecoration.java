package com.tplink.iot.robot.setting.adapter.itemdecoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotCleanTaskItemDecoration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00152\u00020\u0001:\u0001\rJ(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/itemdecoration/RobotCleanTaskItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "getItemOffsets", "", "a", "I", "getHorizontalSpace", "()I", "horizontalSpace", "b", "getVerticalSpace", "verticalSpace", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCleanTaskItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int horizontalSpace;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int verticalSpace;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        j.h(outRect, "outRect");
        j.h(view, "view");
        j.h(parent, "parent");
        j.h(state, "state");
        if (parent.getChildLayoutPosition(view) % 2 == 0) {
            outRect.left = 0;
            outRect.right = this.horizontalSpace / 2;
        } else {
            outRect.left = this.horizontalSpace / 2;
            outRect.right = 0;
        }
        if (parent.getChildLayoutPosition(view) < 2) {
            outRect.top = 0;
            outRect.bottom = this.verticalSpace / 2;
        } else if (parent.getChildLayoutPosition(view) >= parent.getChildCount() - 2) {
            outRect.top = this.verticalSpace / 2;
            outRect.bottom = 0;
        } else {
            int i11 = this.verticalSpace;
            outRect.top = i11 / 2;
            outRect.bottom = i11 / 2;
        }
    }
}
