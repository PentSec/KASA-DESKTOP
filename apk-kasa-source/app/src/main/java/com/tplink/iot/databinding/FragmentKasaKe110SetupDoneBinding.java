package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaKe110SetupDoneBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f33036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f33037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33042g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f33043i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33044k;

    protected FragmentKasaKe110SetupDoneBinding(Object obj, View view, int i11, Button button, TextView textView, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, ImageView imageView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f33036a = button;
        this.f33037b = textView;
        this.f33038c = appSVGImageView;
        this.f33039d = appSVGImageView2;
        this.f33040e = imageView;
        this.f33041f = textViewPlus;
        this.f33042g = textViewPlus2;
        this.f33043i = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
