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
public abstract class FragmentCameraV2SearchAfterSetupBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f32268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f32271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f32273f;

    protected FragmentCameraV2SearchAfterSetupBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, TPRippleBackground tPRippleBackground, TextView textView) {
        super(obj, view, i11);
        this.f32268a = imageView;
        this.f32269b = imageView2;
        this.f32270c = imageView3;
        this.f32271d = tPRippleBackground;
        this.f32272e = textView;
    }
}
