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
public abstract class FragmentKasaSubgQsFirmwareTransferFailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f33201g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33202i;

    protected FragmentKasaSubgQsFirmwareTransferFailBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f33195a = textViewPlus;
        this.f33196b = textViewPlus2;
        this.f33197c = appSVGImageView;
        this.f33198d = appSVGImageView2;
        this.f33199e = textViewPlus3;
        this.f33200f = textViewPlus4;
        this.f33201g = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
