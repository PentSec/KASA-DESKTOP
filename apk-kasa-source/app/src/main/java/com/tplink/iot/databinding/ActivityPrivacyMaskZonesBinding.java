package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.basic.RegionEditViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPrivacyMaskZonesBinding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final TextView B;

    @Nullable
    public final TextView H;

    @Nullable
    public final Toolbar I;

    @Bindable
    protected RegionEditViewModel L;

    @Bindable
    protected View.OnClickListener M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final View f28862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final View f28863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ImageView f28865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final ImageView f28867g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final View f28868i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final View f28869k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final ImageView f28870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28871p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final ImageView f28872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final RelativeLayout f28873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final ImageView f28874s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28875v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public final ImageView f28876w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final View f28877x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28878y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public final TextView f28879z;

    protected ActivityPrivacyMaskZonesBinding(Object obj, View view, int i11, View view2, View view3, View view4, FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, ImageView imageView2, View view5, View view6, ImageView imageView3, FrameLayout frameLayout3, ImageView imageView4, RelativeLayout relativeLayout, ImageView imageView5, CameraLoadingView cameraLoadingView, ImageView imageView6, View view7, FrameLayout frameLayout4, TextView textView, ImageView imageView7, TextView textView2, TextView textView3, Toolbar toolbar) {
        super(obj, view, i11);
        this.f28861a = view2;
        this.f28862b = view3;
        this.f28863c = view4;
        this.f28864d = frameLayout;
        this.f28865e = imageView;
        this.f28866f = frameLayout2;
        this.f28867g = imageView2;
        this.f28868i = view5;
        this.f28869k = view6;
        this.f28870o = imageView3;
        this.f28871p = frameLayout3;
        this.f28872q = imageView4;
        this.f28873r = relativeLayout;
        this.f28874s = imageView5;
        this.f28875v = cameraLoadingView;
        this.f28876w = imageView6;
        this.f28877x = view7;
        this.f28878y = frameLayout4;
        this.f28879z = textView;
        this.A = imageView7;
        this.B = textView2;
        this.H = textView3;
        this.I = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RegionEditViewModel regionEditViewModel);
}
