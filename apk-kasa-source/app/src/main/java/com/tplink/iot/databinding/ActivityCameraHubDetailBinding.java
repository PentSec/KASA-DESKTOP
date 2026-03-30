package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel;
import com.yinglan.scrolllayout.ScrollLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraHubDetailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f26041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f26042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LayoutCameraHubDetailBottomBinding f26043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LayoutCameraHubDetailContentBinding f26044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26047g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f26048i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f26049k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f26050o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f26051p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f26052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ScrollLayout f26054s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f26055v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f26056w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected CameraHubDetailViewModel f26057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26058y;

    protected ActivityCameraHubDetailBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, LayoutCameraHubDetailBottomBinding layoutCameraHubDetailBottomBinding, LayoutCameraHubDetailContentBinding layoutCameraHubDetailContentBinding, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ScrollLayout scrollLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f26041a = cardView;
        this.f26042b = cardView2;
        this.f26043c = layoutCameraHubDetailBottomBinding;
        this.f26044d = layoutCameraHubDetailContentBinding;
        this.f26045e = frameLayout;
        this.f26046f = frameLayout2;
        this.f26047g = frameLayout3;
        this.f26048i = imageView;
        this.f26049k = imageView2;
        this.f26050o = imageView3;
        this.f26051p = imageView4;
        this.f26052q = imageView5;
        this.f26053r = linearLayout;
        this.f26054s = scrollLayout;
        this.f26055v = textView;
        this.f26056w = textView2;
    }

    public abstract void d(@Nullable CameraHubDetailViewModel cameraHubDetailViewModel);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
