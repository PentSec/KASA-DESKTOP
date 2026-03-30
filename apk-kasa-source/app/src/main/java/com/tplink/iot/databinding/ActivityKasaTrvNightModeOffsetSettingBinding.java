package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvNightModeOffsetSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding f27710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected TRVSettingsViewModel f27712g;

    protected ActivityKasaTrvNightModeOffsetSettingBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, TextViewPlus textViewPlus, ConstraintLayout constraintLayout2, TextViewPlus textViewPlus2, LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) {
        super(obj, view, i11);
        this.f27706a = constraintLayout;
        this.f27707b = textViewPlus;
        this.f27708c = constraintLayout2;
        this.f27709d = textViewPlus2;
        this.f27710e = layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding;
    }
}
