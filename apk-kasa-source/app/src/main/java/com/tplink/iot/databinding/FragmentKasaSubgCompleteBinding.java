package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaSubgCompleteBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f33088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f33089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f33092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33093g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33094i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f33095k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33096o;

    protected FragmentKasaSubgCompleteBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ButtonWithProgress buttonWithProgress, ImageView imageView, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, CircularProgressView circularProgressView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextView textView) {
        super(obj, view, i11);
        this.f33087a = textViewPlus;
        this.f33088b = buttonWithProgress;
        this.f33089c = imageView;
        this.f33090d = appSVGImageView;
        this.f33091e = appSVGImageView2;
        this.f33092f = circularProgressView;
        this.f33093g = textViewPlus2;
        this.f33094i = textViewPlus3;
        this.f33095k = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
