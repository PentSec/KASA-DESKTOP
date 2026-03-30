package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.kasadevicescommon.widget.KasaSquareProgressBarButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaOnboardingQsFirmwareBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final KasaSquareProgressBarButton f27514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f27516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f27519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27520g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27521i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f27522k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27523o;

    protected ActivityKasaOnboardingQsFirmwareBinding(Object obj, View view, int i11, KasaSquareProgressBarButton kasaSquareProgressBarButton, TextViewPlus textViewPlus, ButtonWithProgress buttonWithProgress, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, CircularProgressView circularProgressView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f27514a = kasaSquareProgressBarButton;
        this.f27515b = textViewPlus;
        this.f27516c = buttonWithProgress;
        this.f27517d = appSVGImageView;
        this.f27518e = appSVGImageView2;
        this.f27519f = circularProgressView;
        this.f27520g = textViewPlus2;
        this.f27521i = textViewPlus3;
        this.f27522k = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
