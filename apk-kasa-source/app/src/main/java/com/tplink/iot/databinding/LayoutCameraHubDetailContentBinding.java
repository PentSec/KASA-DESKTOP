package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel;
import com.tplink.iot.widget.DiffuseViewV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraHubDetailContentBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DiffuseViewV2 f36894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f36895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f36898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f36899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f36900g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f36901i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f36902k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f36903o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f36904p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected CameraHubDetailViewModel f36905q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36906r;

    protected LayoutCameraHubDetailContentBinding(Object obj, View view, int i11, DiffuseViewV2 diffuseViewV2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f36894a = diffuseViewV2;
        this.f36895b = frameLayout;
        this.f36896c = imageView;
        this.f36897d = imageView2;
        this.f36898e = imageView3;
        this.f36899f = imageView4;
        this.f36900g = lottieAnimationView;
        this.f36901i = linearLayout;
        this.f36902k = textView;
        this.f36903o = textView2;
        this.f36904p = textView3;
    }

    public abstract void d(@Nullable CameraHubDetailViewModel cameraHubDetailViewModel);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
