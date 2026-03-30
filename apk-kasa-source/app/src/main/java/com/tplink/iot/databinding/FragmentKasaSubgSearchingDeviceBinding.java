package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaSubgSearchingDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f33209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f33212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33213g;

    protected FragmentKasaSubgSearchingDeviceBinding(Object obj, View view, int i11, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, ImageView imageView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f33207a = appSVGImageView;
        this.f33208b = appSVGImageView2;
        this.f33209c = imageView;
        this.f33210d = textViewPlus;
        this.f33211e = textViewPlus2;
        this.f33212f = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
