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
public abstract class FragmentKasaSubgQsFirmwareBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final KasaSquareProgressBarButton f33158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f33160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f33163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33164g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33165i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f33166k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33167o;

    protected FragmentKasaSubgQsFirmwareBinding(Object obj, View view, int i11, KasaSquareProgressBarButton kasaSquareProgressBarButton, TextViewPlus textViewPlus, ButtonWithProgress buttonWithProgress, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, CircularProgressView circularProgressView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f33158a = kasaSquareProgressBarButton;
        this.f33159b = textViewPlus;
        this.f33160c = buttonWithProgress;
        this.f33161d = appSVGImageView;
        this.f33162e = appSVGImageView2;
        this.f33163f = circularProgressView;
        this.f33164g = textViewPlus2;
        this.f33165i = textViewPlus3;
        this.f33166k = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
