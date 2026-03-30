package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEditMaxPowerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f32723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32726g;

    protected FragmentEditMaxPowerBinding(Object obj, View view, int i11, Button button, DrawableEditText drawableEditText, ImageView imageView, TextInputLayout textInputLayout, TextView textView, TextView textView2, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f32720a = button;
        this.f32721b = drawableEditText;
        this.f32722c = imageView;
        this.f32723d = textInputLayout;
        this.f32724e = textView;
        this.f32725f = textView2;
        this.f32726g = frameLayout;
    }
}
