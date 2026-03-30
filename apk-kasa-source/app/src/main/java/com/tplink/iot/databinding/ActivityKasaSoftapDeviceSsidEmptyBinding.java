package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaSoftapDeviceSsidEmptyBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f27592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f27593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27596g;

    protected ActivityKasaSoftapDeviceSsidEmptyBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27590a = textViewPlus;
        this.f27591b = imageView;
        this.f27592c = imageView2;
        this.f27593d = imageView3;
        this.f27594e = linearLayout;
        this.f27595f = textViewPlus2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
