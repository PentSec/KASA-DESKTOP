package com.tplink.iot.adapter.databinding;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BlankAndDividerDecoration.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000f\u0012\b\b\u0002\u0010#\u001a\u00020\u001c\u0012\b\b\u0002\u0010'\u001a\u00020\u000f\u0012\b\b\u0002\u0010+\u001a\u00020\u000f\u0012\b\b\u0002\u0010?\u001a\u00020>\u0012\b\b\u0002\u0010@\u001a\u00020>\u0012\b\b\u0002\u0010A\u001a\u00020>\u0012\b\b\u0002\u0010B\u001a\u00020>\u0012\b\b\u0002\u00103\u001a\u00020,¢\u0006\u0004\bC\u0010DJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J(\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\"\u0010\u001b\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u0015R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010\u0015R\"\u0010+\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0011\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010\u0015R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010;\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106R\u0014\u0010=\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00106¨\u0006E"}, d2 = {"Lcom/tplink/iot/adapter/databinding/BlankAndDividerDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "onDrawOver", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "", "a", "F", "getTopMargin", "()F", "setTopMargin", "(F)V", "topMargin", "b", "middleMargin", "getBottomMargin", "setBottomMargin", "bottomMargin", "", "d", "[I", "getSubListStartIndex", "()[I", "setSubListStartIndex", "([I)V", "subListStartIndex", "e", "getDividerHeight", "setDividerHeight", "dividerHeight", "f", "getDividerMarginStart", "setDividerMarginStart", "dividerMarginStart", "", "g", "Z", "getHasFooterView", "()Z", "setHasFooterView", "(Z)V", "hasFooterView", "Landroid/graphics/Paint;", "i", "Landroid/graphics/Paint;", "dividerTopPaint", "k", "dividerBottomPaint", "o", "blankPaint", "p", "whitePaint", "", "dividerTopColor", "dividerBottomColor", "blankColor", "whiteColor", "<init>", "(FFF[IFFIIIIZ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BlankAndDividerDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float topMargin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float middleMargin;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float bottomMargin;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int[] subListStartIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float dividerHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float dividerMarginStart;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean hasFooterView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint dividerTopPaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Paint dividerBottomPaint;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Paint blankPaint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Paint whitePaint;

    public BlankAndDividerDecoration() {
        this(0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0, 0, 0, 0, false, 2047, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        int i11;
        float f11;
        int i12;
        j.h(outRect, "outRect");
        j.h(view, "view");
        j.h(parent, "parent");
        j.h(state, "state");
        int i13 = (int) this.dividerHeight;
        if (parent.getChildAdapterPosition(view) != 0) {
            if (this.hasFooterView) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (childAdapterPosition == (adapter != null ? adapter.getItemCount() : -1)) {
                    return;
                }
            }
            int childAdapterPosition2 = parent.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter2 = parent.getAdapter();
            if (adapter2 != null) {
                itemCount = adapter2.getItemCount();
            } else {
                itemCount = 0 - (this.hasFooterView ? 2 : 1);
            }
            if (childAdapterPosition2 == itemCount) {
                i13 += (int) this.bottomMargin;
            } else if (m.n(this.subListStartIndex, parent.getChildAdapterPosition(view))) {
                i11 = (int) this.middleMargin;
                f11 = this.dividerHeight;
            }
            i12 = 0;
            outRect.set(0, i12, 0, i13);
        }
        i11 = (int) this.topMargin;
        f11 = this.dividerHeight;
        i12 = i11 + ((int) f11);
        outRect.set(0, i12, 0, i13);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDrawOver(android.graphics.Canvas r12, androidx.recyclerview.widget.RecyclerView r13, androidx.recyclerview.widget.RecyclerView.State r14) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.adapter.databinding.BlankAndDividerDecoration.onDrawOver(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    public /* synthetic */ BlankAndDividerDecoration(float f11, float f12, float f13, int[] iArr, float f14, float f15, int i11, int i12, int i13, int i14, boolean z11, int i15, f fVar) {
        this((i15 & 1) != 0 ? 16.0f : f11, (i15 & 2) != 0 ? 0.0f : f12, (i15 & 4) == 0 ? f13 : 16.0f, (i15 & 8) != 0 ? new int[0] : iArr, (i15 & 16) != 0 ? 1.0f : f14, (i15 & 32) == 0 ? f15 : 0.0f, (i15 & 64) != 0 ? Color.parseColor("#F0F0F0") : i11, (i15 & 128) != 0 ? Color.parseColor("#1A000000") : i12, (i15 & 256) != 0 ? Color.parseColor("#FFFFFF") : i13, (i15 & 512) != 0 ? Color.parseColor("#FFFFFF") : i14, (i15 & 1024) == 0 ? z11 : false);
    }

    public BlankAndDividerDecoration(float f11, float f12, float f13, int[] subListStartIndex, float f14, float f15, int i11, int i12, int i13, int i14, boolean z11) {
        j.h(subListStartIndex, "subListStartIndex");
        this.topMargin = f11;
        this.middleMargin = f12;
        this.bottomMargin = f13;
        this.subListStartIndex = subListStartIndex;
        this.dividerHeight = f14;
        this.dividerMarginStart = f15;
        this.hasFooterView = z11;
        Paint paint = new Paint();
        this.dividerTopPaint = paint;
        Paint paint2 = new Paint();
        this.dividerBottomPaint = paint2;
        Paint paint3 = new Paint();
        this.blankPaint = paint3;
        Paint paint4 = new Paint();
        this.whitePaint = paint4;
        paint.setColor(i11);
        paint2.setColor(i12);
        paint3.setColor(i13);
        paint4.setColor(i14);
        m.G(this.subListStartIndex);
    }
}
