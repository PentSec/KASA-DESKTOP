package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityGeofencingFuncIntroduceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f26944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f26945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26949g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26950i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f26951k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26952o;

    protected ActivityGeofencingFuncIntroduceBinding(Object obj, View view, int i11, View view2, View view3, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f26943a = view2;
        this.f26944b = view3;
        this.f26945c = imageView;
        this.f26946d = linearLayout;
        this.f26947e = textView;
        this.f26948f = textView2;
        this.f26949g = textView3;
        this.f26950i = textView4;
        this.f26951k = viewPager2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
