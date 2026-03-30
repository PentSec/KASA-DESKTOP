package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaOnboardingQsAvatarBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f37362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f37365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37366g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37367i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37368k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f37369o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37370p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37373s;

    protected LayoutKasaOnboardingQsAvatarBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, ButtonWithProgress buttonWithProgress, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, CircularProgressView circularProgressView, RecyclerView recyclerView, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4) {
        super(obj, view, i11);
        this.f37360a = textViewPlus;
        this.f37361b = textViewPlus2;
        this.f37362c = buttonWithProgress;
        this.f37363d = imageView;
        this.f37364e = imageView2;
        this.f37365f = imageView3;
        this.f37366g = constraintLayout;
        this.f37367i = linearLayout;
        this.f37368k = linearLayout2;
        this.f37369o = circularProgressView;
        this.f37370p = recyclerView;
        this.f37371q = textViewPlus3;
        this.f37372r = textViewPlus4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
