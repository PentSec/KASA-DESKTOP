package com.tplink.libtpcontrols;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;

/* JADX INFO: loaded from: classes6.dex */
public class TPFixHeightListView extends ListView {
    public TPFixHeightListView(Context context) {
        super(context);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }

    public TPFixHeightListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TPFixHeightListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
