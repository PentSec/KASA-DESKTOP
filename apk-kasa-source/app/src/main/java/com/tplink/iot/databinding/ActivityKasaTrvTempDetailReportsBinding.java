package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datepicker.HorizontalDatePicker2;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempReportChart;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVTempRecordViewModel;
import com.tplink.iot.widget.FlowTagLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvTempDetailReportsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final HorizontalDatePicker2 f27892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FlowTagLayout f27893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LayoutTempReportMarkViewBinding f27894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f27895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27896g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27897i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27898k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f27899o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27900p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27901q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TempReportChart f27902r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding f27903s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27904v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected TRVTempRecordViewModel f27905w;

    protected ActivityKasaTrvTempDetailReportsBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, RecyclerView recyclerView, HorizontalDatePicker2 horizontalDatePicker2, FlowTagLayout flowTagLayout, LayoutTempReportMarkViewBinding layoutTempReportMarkViewBinding, ImageView imageView, LinearLayout linearLayout, TextViewPlus textViewPlus, LinearLayout linearLayout2, ImageView imageView2, LinearLayout linearLayout3, TextViewPlus textViewPlus2, TempReportChart tempReportChart, LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding layoutToolbarTrvLeftArrowCenterTitleRightIvBinding, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f27890a = constraintLayout;
        this.f27891b = recyclerView;
        this.f27892c = horizontalDatePicker2;
        this.f27893d = flowTagLayout;
        this.f27894e = layoutTempReportMarkViewBinding;
        this.f27895f = imageView;
        this.f27896g = linearLayout;
        this.f27897i = textViewPlus;
        this.f27898k = linearLayout2;
        this.f27899o = imageView2;
        this.f27900p = linearLayout3;
        this.f27901q = textViewPlus2;
        this.f27902r = tempReportChart;
        this.f27903s = layoutToolbarTrvLeftArrowCenterTitleRightIvBinding;
        this.f27904v = textViewPlus3;
    }
}
