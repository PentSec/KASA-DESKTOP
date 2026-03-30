package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVTempRecordViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvTempOverallReportsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f27909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding f27914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected TRVTempRecordViewModel f27915g;

    protected ActivityKasaTrvTempOverallReportsBinding(Object obj, View view, int i11, NestedScrollView nestedScrollView, RecyclerView recyclerView, TextViewPlus textViewPlus, RecyclerView recyclerView2, TextViewPlus textViewPlus2, LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding layoutToolbarTrvLeftArrowCenterTitleRightIvBinding) {
        super(obj, view, i11);
        this.f27909a = nestedScrollView;
        this.f27910b = recyclerView;
        this.f27911c = textViewPlus;
        this.f27912d = recyclerView2;
        this.f27913e = textViewPlus2;
        this.f27914f = layoutToolbarTrvLeftArrowCenterTitleRightIvBinding;
    }
}
