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
public abstract class ActivityBleResetHintKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f25992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f25993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f25994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f25995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f25996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f25997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f25998g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f25999i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26000k;

    protected ActivityBleResetHintKasaStyleBinding(Object obj, View view, int i11, KasaLottieAnimationView kasaLottieAnimationView, TextViewPlus textViewPlus, ImageView imageView, AppSVGImageView appSVGImageView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f25992a = kasaLottieAnimationView;
        this.f25993b = textViewPlus;
        this.f25994c = imageView;
        this.f25995d = appSVGImageView;
        this.f25996e = textViewPlus2;
        this.f25997f = textViewPlus3;
        this.f25998g = textViewPlus4;
        this.f25999i = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
