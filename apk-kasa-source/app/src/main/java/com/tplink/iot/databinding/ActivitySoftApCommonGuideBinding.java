package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySoftApCommonGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f29814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f29815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f29817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f29818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f29819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f29820g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f29821i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f29822k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f29823o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29824p;

    protected ActivitySoftApCommonGuideBinding(Object obj, View view, int i11, KasaLottieAnimationView kasaLottieAnimationView, TPRefreshableButton2 tPRefreshableButton2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f29814a = kasaLottieAnimationView;
        this.f29815b = tPRefreshableButton2;
        this.f29816c = frameLayout;
        this.f29817d = imageView;
        this.f29818e = imageView2;
        this.f29819f = lottieAnimationView;
        this.f29820g = textView;
        this.f29821i = textView2;
        this.f29822k = textView3;
        this.f29823o = textView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
