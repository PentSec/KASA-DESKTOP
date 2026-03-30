package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaSubgQsFirmwareDoneBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33178g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33179i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f33180k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33181o;

    protected FragmentKasaSubgQsFirmwareDoneBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, LinearLayout linearLayout, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, TextViewPlus textViewPlus5, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f33172a = textViewPlus;
        this.f33173b = textViewPlus2;
        this.f33174c = appSVGImageView;
        this.f33175d = appSVGImageView2;
        this.f33176e = linearLayout;
        this.f33177f = textViewPlus3;
        this.f33178g = textViewPlus4;
        this.f33179i = textViewPlus5;
        this.f33180k = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
