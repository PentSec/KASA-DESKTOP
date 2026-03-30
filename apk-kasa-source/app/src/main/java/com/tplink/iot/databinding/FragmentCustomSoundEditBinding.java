package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.RippleLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCustomSoundEditBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RippleLayout f32524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f32526g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Toolbar f32527i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32528k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f32529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f32530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f32531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected QuickRespViewModel f32533s;

    protected FragmentCustomSoundEditBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, CameraLoadingView cameraLoadingView, ImageView imageView2, RippleLayout rippleLayout, DrawableEditText drawableEditText, ImageView imageView3, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f32520a = textView;
        this.f32521b = imageView;
        this.f32522c = cameraLoadingView;
        this.f32523d = imageView2;
        this.f32524e = rippleLayout;
        this.f32525f = drawableEditText;
        this.f32526g = imageView3;
        this.f32527i = toolbar;
        this.f32528k = textView2;
        this.f32529o = textView3;
        this.f32530p = textView4;
        this.f32531q = textView5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable QuickRespViewModel quickRespViewModel);
}
