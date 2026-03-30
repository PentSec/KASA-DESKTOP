package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySoftApCommonGuideKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f29829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f29831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f29832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29835g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f29836i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29837k;

    protected ActivitySoftApCommonGuideKasaStyleBinding(Object obj, View view, int i11, KasaLottieAnimationView kasaLottieAnimationView, TextViewPlus textViewPlus, ImageView imageView, AppSVGImageView appSVGImageView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f29829a = kasaLottieAnimationView;
        this.f29830b = textViewPlus;
        this.f29831c = imageView;
        this.f29832d = appSVGImageView;
        this.f29833e = textViewPlus2;
        this.f29834f = textViewPlus3;
        this.f29835g = textViewPlus4;
        this.f29836i = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
