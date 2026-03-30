package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.nameedittext.SetNameEditTextPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaOnboardingQsNicknameBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f37403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f37405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final SetNameEditTextPlus f37406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f37407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37408g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37409i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37410k;

    protected LayoutKasaOnboardingQsNicknameBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ButtonWithProgress buttonWithProgress, ImageView imageView, CircularProgressView circularProgressView, SetNameEditTextPlus setNameEditTextPlus, TextInputLayout textInputLayout, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f37402a = textViewPlus;
        this.f37403b = buttonWithProgress;
        this.f37404c = imageView;
        this.f37405d = circularProgressView;
        this.f37406e = setNameEditTextPlus;
        this.f37407f = textInputLayout;
        this.f37408g = textViewPlus2;
        this.f37409i = textViewPlus3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
