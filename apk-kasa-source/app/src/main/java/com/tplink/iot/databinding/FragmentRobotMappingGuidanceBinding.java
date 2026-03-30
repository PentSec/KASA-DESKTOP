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
public abstract class FragmentRobotMappingGuidanceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f34392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f34393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f34394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PointTextView f34395g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PointTextView f34396i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34397k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f34398o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f34399p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34400q;

    protected FragmentRobotMappingGuidanceBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, PointTextView pointTextView5, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34389a = button;
        this.f34390b = imageView;
        this.f34391c = imageView2;
        this.f34392d = pointTextView;
        this.f34393e = pointTextView2;
        this.f34394f = pointTextView3;
        this.f34395g = pointTextView4;
        this.f34396i = pointTextView5;
        this.f34397k = textView;
        this.f34398o = textView2;
        this.f34399p = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
