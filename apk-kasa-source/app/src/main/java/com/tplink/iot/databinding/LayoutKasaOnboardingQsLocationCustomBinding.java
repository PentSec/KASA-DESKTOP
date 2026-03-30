package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaOnboardingQsLocationCustomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f37379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f37380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FlowTagLayout f37381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f37383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37384g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37385i;

    protected LayoutKasaOnboardingQsLocationCustomBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ButtonWithProgress buttonWithProgress, DrawableEditText drawableEditText, FlowTagLayout flowTagLayout, ImageView imageView, CircularProgressView circularProgressView, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f37378a = textViewPlus;
        this.f37379b = buttonWithProgress;
        this.f37380c = drawableEditText;
        this.f37381d = flowTagLayout;
        this.f37382e = imageView;
        this.f37383f = circularProgressView;
        this.f37384g = textViewPlus2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
