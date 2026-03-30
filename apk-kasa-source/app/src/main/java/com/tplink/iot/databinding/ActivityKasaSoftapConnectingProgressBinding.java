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
public abstract class ActivityKasaSoftapConnectingProgressBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f27579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f27584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27585g;

    protected ActivityKasaSoftapConnectingProgressBinding(Object obj, View view, int i11, ImageView imageView, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f27579a = imageView;
        this.f27580b = appSVGImageView;
        this.f27581c = appSVGImageView2;
        this.f27582d = textViewPlus;
        this.f27583e = textViewPlus2;
        this.f27584f = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
