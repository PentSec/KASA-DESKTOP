package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentWifiSwitchInstallGuideCommonKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f36079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f36080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f36081g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36082i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36083k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f36084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f36085p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36086q;

    protected FragmentWifiSwitchInstallGuideCommonKasaStyleBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, AppSVGImageView appSVGImageView, TextViewPlus textViewPlus4, TextViewPlus textViewPlus5, KasaLottieAnimationView kasaLottieAnimationView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f36075a = textViewPlus;
        this.f36076b = textViewPlus2;
        this.f36077c = textViewPlus3;
        this.f36078d = constraintLayout;
        this.f36079e = imageView;
        this.f36080f = imageView2;
        this.f36081g = appSVGImageView;
        this.f36082i = textViewPlus4;
        this.f36083k = textViewPlus5;
        this.f36084o = kasaLottieAnimationView;
        this.f36085p = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
