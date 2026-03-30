package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.CustomAlertViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.RippleLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCustomAlertBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f26237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f26239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f26241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f26242g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RippleLayout f26243i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f26244k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Toolbar f26245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected CustomAlertViewModel f26246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26247q;

    protected ActivityCustomAlertBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, DrawableEditText drawableEditText, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, RippleLayout rippleLayout, ImageView imageView3, Toolbar toolbar) {
        super(obj, view, i11);
        this.f26236a = textView;
        this.f26237b = textView2;
        this.f26238c = textView3;
        this.f26239d = drawableEditText;
        this.f26240e = constraintLayout;
        this.f26241f = imageView;
        this.f26242g = imageView2;
        this.f26243i = rippleLayout;
        this.f26244k = imageView3;
        this.f26245o = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable CustomAlertViewModel customAlertViewModel);
}
