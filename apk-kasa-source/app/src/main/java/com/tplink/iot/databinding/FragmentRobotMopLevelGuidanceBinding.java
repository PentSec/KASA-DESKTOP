package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotMopLevelGuidanceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f34407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f34408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f34409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f34410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PointTextView f34411g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PointTextView f34412i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34413k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34414o;

    protected FragmentRobotMopLevelGuidanceBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, TextView textView3) {
        super(obj, view, i11);
        this.f34405a = imageView;
        this.f34406b = imageView2;
        this.f34407c = textView;
        this.f34408d = textView2;
        this.f34409e = pointTextView;
        this.f34410f = pointTextView2;
        this.f34411g = pointTextView3;
        this.f34412i = pointTextView4;
        this.f34413k = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
