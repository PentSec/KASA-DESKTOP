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
public abstract class FragmentKasaTrvSetupDoneBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f33368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f33369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33374g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f33375i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33376k;

    protected FragmentKasaTrvSetupDoneBinding(Object obj, View view, int i11, Button button, TextView textView, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, ImageView imageView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f33368a = button;
        this.f33369b = textView;
        this.f33370c = appSVGImageView;
        this.f33371d = appSVGImageView2;
        this.f33372e = imageView;
        this.f33373f = textViewPlus;
        this.f33374g = textViewPlus2;
        this.f33375i = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
