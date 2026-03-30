package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLightStripUserGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f28072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f28074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f28075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f28076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f28077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PointTextView f28078g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PointTextView f28079i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28080k;

    protected ActivityLightStripUserGuideBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, PointTextView pointTextView5) {
        super(obj, view, i11);
        this.f28072a = button;
        this.f28073b = imageView;
        this.f28074c = imageView2;
        this.f28075d = pointTextView;
        this.f28076e = pointTextView2;
        this.f28077f = pointTextView3;
        this.f28078g = pointTextView4;
        this.f28079i = pointTextView5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
