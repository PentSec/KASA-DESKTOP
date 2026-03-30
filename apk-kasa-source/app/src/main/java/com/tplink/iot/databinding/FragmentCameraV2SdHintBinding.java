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
public abstract class FragmentCameraV2SdHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f32255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f32256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f32257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PointTextView f32258g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Toolbar f32259i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32260k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f32261o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f32262p;

    protected FragmentCameraV2SdHintBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, Toolbar toolbar, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f32252a = button;
        this.f32253b = imageView;
        this.f32254c = linearLayout;
        this.f32255d = pointTextView;
        this.f32256e = pointTextView2;
        this.f32257f = pointTextView3;
        this.f32258g = pointTextView4;
        this.f32259i = toolbar;
        this.f32260k = textView;
        this.f32261o = textView2;
    }
}
