package com.tplink.iot.kasahome.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes4.dex */
public class BridgeScrollView extends NestedScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45778a;

    public BridgeScrollView(@NonNull Context context) {
        super(context);
    }

    public int getMaxScroll() {
        return this.f45778a;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View view, int i11, int i12, @NonNull int[] iArr, int i13) {
        int i14;
        super.onNestedPreScroll(view, i11, i12, iArr, i13);
        int scrollY = getScrollY();
        if (i12 <= 0 || scrollY >= (i14 = this.f45778a)) {
            return;
        }
        int i15 = i12 - iArr[1];
        if (scrollY + i15 > i14) {
            i15 = i14 - scrollY;
        }
        if (canScrollVertically(1)) {
            scrollBy(0, i15);
            iArr[1] = i12;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(@NonNull View view, int i11, int i12, int i13, int i14, int i15, @NonNull int[] iArr) {
        if (i14 > 0) {
            return;
        }
        super.onNestedScroll(view, i11, i12, i13, i14, i15, iArr);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onOverScrolled(int i11, int i12, boolean z11, boolean z12) {
        scrollTo(i11, i12);
    }

    @Override // android.view.View
    public void scrollBy(int i11, int i12) {
        if (i12 <= 0) {
            super.scrollBy(i11, i12);
            return;
        }
        int scrollY = getScrollY();
        int i13 = scrollY + i12;
        int i14 = this.f45778a;
        if (i13 > i14) {
            super.scrollBy(i11, i14 - scrollY);
        } else {
            super.scrollBy(i11, i12);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void scrollTo(int i11, int i12) {
        super.scrollTo(i11, Math.min(i12, this.f45778a));
    }

    public void setMaxScroll(int i11) {
        this.f45778a = i11;
    }

    public BridgeScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BridgeScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
