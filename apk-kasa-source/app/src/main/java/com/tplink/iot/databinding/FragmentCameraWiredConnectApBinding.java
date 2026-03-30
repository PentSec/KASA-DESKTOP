package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraWiredConnectApBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f32366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f32369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f32371f;

    protected FragmentCameraWiredConnectApBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, TPRippleBackground tPRippleBackground, TextView textView) {
        super(obj, view, i11);
        this.f32366a = imageView;
        this.f32367b = imageView2;
        this.f32368c = imageView3;
        this.f32369d = tPRippleBackground;
        this.f32370e = textView;
    }
}
