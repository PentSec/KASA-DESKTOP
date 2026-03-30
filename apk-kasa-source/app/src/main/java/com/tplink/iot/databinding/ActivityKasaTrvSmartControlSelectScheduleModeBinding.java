package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvSmartControlSelectScheduleModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutItemTrvLeftTextRightCheckmarkBinding f27865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutItemTrvLeftTextRightCheckmarkBinding f27866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding f27868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LayoutItemTrvLeftTextRightCheckmarkBinding f27869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected TRVSmartControlScheduleViewModel f27870f;

    protected ActivityKasaTrvSmartControlSelectScheduleModeBinding(Object obj, View view, int i11, LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding2, TextViewPlus textViewPlus, LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding, LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding3) {
        super(obj, view, i11);
        this.f27865a = layoutItemTrvLeftTextRightCheckmarkBinding;
        this.f27866b = layoutItemTrvLeftTextRightCheckmarkBinding2;
        this.f27867c = textViewPlus;
        this.f27868d = layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding;
        this.f27869e = layoutItemTrvLeftTextRightCheckmarkBinding3;
    }
}
