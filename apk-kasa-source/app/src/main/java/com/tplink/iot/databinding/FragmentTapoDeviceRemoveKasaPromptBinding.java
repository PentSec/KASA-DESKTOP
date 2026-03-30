package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTapoDeviceRemoveKasaPromptBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f35699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f35701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f35702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f35703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f35704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f35705g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f35706i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35707k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35708o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35712s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TitleBarView f35713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35714w;

    protected FragmentTapoDeviceRemoveKasaPromptBinding(Object obj, View view, int i11, ButtonWithProgress buttonWithProgress, TextViewPlus textViewPlus, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, CircularProgressView circularProgressView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, TextViewPlus textViewPlus5, TextViewPlus textViewPlus6, TextViewPlus textViewPlus7, TitleBarView titleBarView) {
        super(obj, view, i11);
        this.f35699a = buttonWithProgress;
        this.f35700b = textViewPlus;
        this.f35701c = appCompatImageView;
        this.f35702d = appCompatImageView2;
        this.f35703e = appCompatImageView3;
        this.f35704f = appCompatImageView4;
        this.f35705g = appCompatImageView5;
        this.f35706i = circularProgressView;
        this.f35707k = textViewPlus2;
        this.f35708o = textViewPlus3;
        this.f35709p = textViewPlus4;
        this.f35710q = textViewPlus5;
        this.f35711r = textViewPlus6;
        this.f35712s = textViewPlus7;
        this.f35713v = titleBarView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
