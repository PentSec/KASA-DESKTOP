package com.tplink.hellotp.ui.pagination;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: loaded from: classes3.dex */
public class TPPaginationLinearLayoutManager extends LinearLayoutManager {
    public TPPaginationLinearLayoutManager(Context context) {
        super(context);
    }

    public int k() {
        return findFirstCompletelyVisibleItemPosition() - 2;
    }

    public void l(int i11, int i12) {
        scrollToPositionWithOffset(i11 + 2, i12);
    }

    public TPPaginationLinearLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }
}
