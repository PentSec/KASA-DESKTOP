package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaOnboardingQsLocationSelectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f37391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f37393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37396g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37397i;

    protected LayoutKasaOnboardingQsLocationSelectBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ButtonWithProgress buttonWithProgress, ImageView imageView, CircularProgressView circularProgressView, RecyclerView recyclerView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f37390a = textViewPlus;
        this.f37391b = buttonWithProgress;
        this.f37392c = imageView;
        this.f37393d = circularProgressView;
        this.f37394e = recyclerView;
        this.f37395f = textViewPlus2;
        this.f37396g = textViewPlus3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
