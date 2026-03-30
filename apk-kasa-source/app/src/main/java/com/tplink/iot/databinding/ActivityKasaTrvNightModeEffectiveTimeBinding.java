package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvNightModeEffectiveTimeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f27694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27695g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f27696i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f27697k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding f27699p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27700q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected TRVSettingsViewModel f27701r;

    protected ActivityKasaTrvNightModeEffectiveTimeBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ImageView imageView, ConstraintLayout constraintLayout, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, ImageView imageView2, TextViewPlus textViewPlus4, ImageView imageView3, ImageView imageView4, TextViewPlus textViewPlus5, LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) {
        super(obj, view, i11);
        this.f27689a = textViewPlus;
        this.f27690b = imageView;
        this.f27691c = constraintLayout;
        this.f27692d = textViewPlus2;
        this.f27693e = textViewPlus3;
        this.f27694f = imageView2;
        this.f27695g = textViewPlus4;
        this.f27696i = imageView3;
        this.f27697k = imageView4;
        this.f27698o = textViewPlus5;
        this.f27699p = layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding;
    }
}
