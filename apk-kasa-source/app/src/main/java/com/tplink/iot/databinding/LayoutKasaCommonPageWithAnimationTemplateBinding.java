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

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaCommonPageWithAnimationTemplateBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f37331g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f37332i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37333k;

    protected LayoutKasaCommonPageWithAnimationTemplateBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, ImageView imageView, ImageView imageView2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, KasaLottieAnimationView kasaLottieAnimationView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f37325a = textViewPlus;
        this.f37326b = textViewPlus2;
        this.f37327c = imageView;
        this.f37328d = imageView2;
        this.f37329e = textViewPlus3;
        this.f37330f = textViewPlus4;
        this.f37331g = kasaLottieAnimationView;
        this.f37332i = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
