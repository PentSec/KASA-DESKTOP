package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.widget.DiffuseViewV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutHubDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DiffuseViewV2 f37233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f37234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f37238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f37239g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37240i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f37241k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f37242o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f37243p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected HubDetailViewModel f37244q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37245r;

    protected LayoutHubDetailContentExtBinding(Object obj, View view, int i11, DiffuseViewV2 diffuseViewV2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LottieAnimationView lottieAnimationView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f37233a = diffuseViewV2;
        this.f37234b = frameLayout;
        this.f37235c = imageView;
        this.f37236d = imageView2;
        this.f37237e = imageView3;
        this.f37238f = imageView4;
        this.f37239g = lottieAnimationView;
        this.f37240i = linearLayout;
        this.f37241k = textView;
        this.f37242o = textView2;
        this.f37243p = textView3;
    }
}
