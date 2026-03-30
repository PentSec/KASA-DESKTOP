package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvSetTemperatureRangeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f30373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30377g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30378i;

    protected ActivityTrvSetTemperatureRangeBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout, ToastTipBarView toastTipBarView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f30371a = imageView;
        this.f30372b = linearLayout;
        this.f30373c = toastTipBarView;
        this.f30374d = textView;
        this.f30375e = textView2;
        this.f30376f = textView3;
        this.f30377g = textView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
