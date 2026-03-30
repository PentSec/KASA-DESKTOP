package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraWiredSetWirelessFailedBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f32399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f32400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f32401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32402g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f32403i;

    protected FragmentCameraWiredSetWirelessFailedBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout, PointTextView pointTextView, PointTextView pointTextView2, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f32396a = button;
        this.f32397b = imageView;
        this.f32398c = linearLayout;
        this.f32399d = pointTextView;
        this.f32400e = pointTextView2;
        this.f32401f = toolbar;
        this.f32402g = textView;
    }
}
