package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEnergyExportAllDataBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f32798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32800g;

    protected FragmentEnergyExportAllDataBinding(Object obj, View view, int i11, TextView textView, DrawableEditText drawableEditText, ImageView imageView, LinearLayout linearLayout, NestedScrollView nestedScrollView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f32794a = textView;
        this.f32795b = drawableEditText;
        this.f32796c = imageView;
        this.f32797d = linearLayout;
        this.f32798e = nestedScrollView;
        this.f32799f = textView2;
        this.f32800g = textView3;
    }
}
