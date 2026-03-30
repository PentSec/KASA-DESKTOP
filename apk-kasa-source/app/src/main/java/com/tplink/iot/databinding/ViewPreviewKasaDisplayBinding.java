package com.tplink.iot.databinding;

import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplink.iot.widget.camerapreview.DisplayViewState;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ViewPreviewKasaDisplayBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RoundImageView f38761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f38763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f38764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f38765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f38766g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CameraSnapshotBlurImageView f38767i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LiveStreamComponentView f38768k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextureView f38769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f38770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f38771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final View f38772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final View f38773s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f38774v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<DisplayViewState> f38775w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected Boolean f38776x;

    protected ViewPreviewKasaDisplayBinding(Object obj, View view, int i11, LinearLayout linearLayout, RoundImageView roundImageView, ImageView imageView, TextView textView, TextView textView2, FrameLayout frameLayout, ImageView imageView2, CameraSnapshotBlurImageView cameraSnapshotBlurImageView, LiveStreamComponentView liveStreamComponentView, TextureView textureView, TextView textView3, TextView textView4, View view2, View view3, ImageView imageView3) {
        super(obj, view, i11);
        this.f38760a = linearLayout;
        this.f38761b = roundImageView;
        this.f38762c = imageView;
        this.f38763d = textView;
        this.f38764e = textView2;
        this.f38765f = frameLayout;
        this.f38766g = imageView2;
        this.f38767i = cameraSnapshotBlurImageView;
        this.f38768k = liveStreamComponentView;
        this.f38769o = textureView;
        this.f38770p = textView3;
        this.f38771q = textView4;
        this.f38772r = view2;
        this.f38773s = view3;
        this.f38774v = imageView3;
    }

    public abstract void d(@Nullable Boolean bool);

    public abstract void e(@Nullable MutableLiveData<DisplayViewState> mutableLiveData);
}
