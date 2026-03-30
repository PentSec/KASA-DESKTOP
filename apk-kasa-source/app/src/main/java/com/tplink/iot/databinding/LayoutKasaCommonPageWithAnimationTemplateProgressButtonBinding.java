package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f37340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f37343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37344g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37345i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f37346k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f37347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37348p;

    protected LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, ButtonWithProgress buttonWithProgress, ImageView imageView, ImageView imageView2, CircularProgressView circularProgressView, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, KasaLottieAnimationView kasaLottieAnimationView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f37338a = textViewPlus;
        this.f37339b = textViewPlus2;
        this.f37340c = buttonWithProgress;
        this.f37341d = imageView;
        this.f37342e = imageView2;
        this.f37343f = circularProgressView;
        this.f37344g = textViewPlus3;
        this.f37345i = textViewPlus4;
        this.f37346k = kasaLottieAnimationView;
        this.f37347o = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
