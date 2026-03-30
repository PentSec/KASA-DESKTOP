package com.tplink.iot.robot.setting.adapter.itemdecoration;

import ag0.c;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import wb0.a;

/* JADX INFO: compiled from: RobotSettingsItemDecoration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u0000 +2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010%\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ \u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016J(\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001fR$\u0010%\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\"\u0010\u001f\"\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/itemdecoration/RobotSettingsItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Lpf0/j;", "drawVertical", "drawHorizontal", "Landroid/graphics/drawable/Drawable;", "drawable", "setDrawable", "c", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "onDraw", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "b", "Landroid/graphics/drawable/Drawable;", "divider", "", "I", "marginStart", "value", "d", "setOrientation", "(I)V", "orientation", "e", "Landroid/graphics/Rect;", "bounds", "<init>", "(Landroid/content/Context;I)V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSettingsItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Drawable divider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int marginStart;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int orientation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Rect bounds;

    public RobotSettingsItemDecoration(Context context, int i11) {
        j.h(context, "context");
        this.context = context;
        this.marginStart = a.a(context, 16.0f);
        this.orientation = 1;
        this.bounds = new Rect();
        setOrientation(i11);
    }

    private final void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingStart(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingEnd(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            j.e(layoutManager);
            layoutManager.getDecoratedBoundsWithMargins(childAt, this.bounds);
            int iB = this.bounds.right + c.b(childAt.getTranslationX());
            Drawable drawable = this.divider;
            j.e(drawable);
            int intrinsicWidth = iB - drawable.getIntrinsicWidth();
            Drawable drawable2 = this.divider;
            j.e(drawable2);
            drawable2.setBounds(intrinsicWidth, paddingTop, iB, height);
            Drawable drawable3 = this.divider;
            j.e(drawable3);
            drawable3.draw(canvas);
        }
        canvas.restore();
    }

    private final void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingStart;
        int width;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingStart = recyclerView.getPaddingStart() + this.marginStart;
            width = recyclerView.getWidth() - recyclerView.getPaddingEnd();
            canvas.clipRect(paddingStart, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            paddingStart = this.marginStart;
            width = recyclerView.getWidth();
        }
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.bounds);
            int iB = this.bounds.bottom + c.b(childAt.getTranslationY());
            Drawable drawable = this.divider;
            j.e(drawable);
            int intrinsicHeight = iB - drawable.getIntrinsicHeight();
            Drawable drawable2 = this.divider;
            j.e(drawable2);
            drawable2.setBounds(paddingStart, intrinsicHeight, width, iB);
            Drawable drawable3 = this.divider;
            j.e(drawable3);
            drawable3.draw(canvas);
        }
        canvas.restore();
    }

    private final void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.orientation = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        j.h(outRect, "outRect");
        j.h(view, "view");
        j.h(parent, "parent");
        j.h(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        Drawable drawable = this.divider;
        if (drawable == null) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        if (this.orientation == 1) {
            j.e(drawable);
            outRect.set(0, 0, 0, drawable.getIntrinsicHeight());
            return;
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        j.e(adapter);
        if (childAdapterPosition == adapter.getItemCount() - 1) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        Drawable drawable2 = this.divider;
        j.e(drawable2);
        outRect.set(0, 0, drawable2.getIntrinsicWidth(), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas c11, RecyclerView parent, RecyclerView.State state) {
        j.h(c11, "c");
        j.h(parent, "parent");
        j.h(state, "state");
        super.onDraw(c11, parent, state);
        if (parent.getLayoutManager() != null) {
            if (this.divider == null) {
                throw new IllegalArgumentException("Divider's drawable cannot be null.");
            }
            int i11 = this.orientation;
            if (i11 == 0) {
                drawHorizontal(c11, parent);
            } else if (i11 == 1) {
                drawVertical(c11, parent);
            }
        }
    }

    public final void setDrawable(Drawable drawable) {
        j.h(drawable, "drawable");
        this.divider = drawable;
    }
}
