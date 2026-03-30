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
public abstract class FragmentRobotFirstCleanGuidanceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f34247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f34248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f34249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PointTextView f34250g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PointTextView f34251i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34252k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34253o;

    protected FragmentRobotFirstCleanGuidanceBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, PointTextView pointTextView5, TextView textView) {
        super(obj, view, i11);
        this.f34244a = button;
        this.f34245b = imageView;
        this.f34246c = imageView2;
        this.f34247d = pointTextView;
        this.f34248e = pointTextView2;
        this.f34249f = pointTextView3;
        this.f34250g = pointTextView4;
        this.f34251i = pointTextView5;
        this.f34252k = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
