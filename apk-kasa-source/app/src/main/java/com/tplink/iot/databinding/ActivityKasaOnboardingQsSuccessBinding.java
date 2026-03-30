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
public abstract class ActivityKasaOnboardingQsSuccessBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f27551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f27552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f27555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27556g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27557i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f27558k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27559o;

    protected ActivityKasaOnboardingQsSuccessBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ButtonWithProgress buttonWithProgress, ImageView imageView, AppSVGImageView appSVGImageView, AppSVGImageView appSVGImageView2, CircularProgressView circularProgressView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextView textView) {
        super(obj, view, i11);
        this.f27550a = textViewPlus;
        this.f27551b = buttonWithProgress;
        this.f27552c = imageView;
        this.f27553d = appSVGImageView;
        this.f27554e = appSVGImageView2;
        this.f27555f = circularProgressView;
        this.f27556g = textViewPlus2;
        this.f27557i = textViewPlus3;
        this.f27558k = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
