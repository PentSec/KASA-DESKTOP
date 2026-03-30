package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaOnboardingQsFirmwareSuccessBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f27544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27545g;

    protected ActivityKasaOnboardingQsFirmwareSuccessBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f27539a = textViewPlus;
        this.f27540b = appSVGImageView;
        this.f27541c = appSVGImageView2;
        this.f27542d = textViewPlus2;
        this.f27543e = textViewPlus3;
        this.f27544f = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
