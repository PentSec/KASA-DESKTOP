package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDeviceRemoveBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PointTextView f32597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f32598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f32599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f32600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PointTextView f32601g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PointTextView f32602i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32603k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f32604o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32605p;

    protected FragmentDeviceRemoveBinding(Object obj, View view, int i11, Button button, ImageView imageView, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, PointTextView pointTextView5, PointTextView pointTextView6, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f32595a = button;
        this.f32596b = imageView;
        this.f32597c = pointTextView;
        this.f32598d = pointTextView2;
        this.f32599e = pointTextView3;
        this.f32600f = pointTextView4;
        this.f32601g = pointTextView5;
        this.f32602i = pointTextView6;
        this.f32603k = textView;
        this.f32604o = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
