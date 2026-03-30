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
public abstract class ActivityKasaOnboardingQsFirmwareFailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f27533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27534g;

    protected ActivityKasaOnboardingQsFirmwareFailBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f27528a = textViewPlus;
        this.f27529b = appSVGImageView;
        this.f27530c = appSVGImageView2;
        this.f27531d = textViewPlus2;
        this.f27532e = textViewPlus3;
        this.f27533f = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
