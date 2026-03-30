package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentWifiSwitchInstallGuideCommonStubPageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f36092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f36094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f36095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36096g;

    protected FragmentWifiSwitchInstallGuideCommonStubPageBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, AppSVGImageView appSVGImageView, TextView textView, KasaLottieAnimationView kasaLottieAnimationView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f36090a = imageView;
        this.f36091b = imageView2;
        this.f36092c = appSVGImageView;
        this.f36093d = textView;
        this.f36094e = kasaLottieAnimationView;
        this.f36095f = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
