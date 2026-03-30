package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisHorizontalScrollView;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisScaleView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSummaryTimeAxisBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SummaryTimeAxisScaleView f38138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SummaryTimeAxisHorizontalScrollView f38139b;

    protected LayoutSummaryTimeAxisBinding(Object obj, View view, int i11, SummaryTimeAxisScaleView summaryTimeAxisScaleView, SummaryTimeAxisHorizontalScrollView summaryTimeAxisHorizontalScrollView) {
        super(obj, view, i11);
        this.f38138a = summaryTimeAxisScaleView;
        this.f38139b = summaryTimeAxisHorizontalScrollView;
    }
}
