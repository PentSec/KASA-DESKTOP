package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraLedStillOffBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f35076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f35077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected f f35078d;

    protected FragmentSubCameraLedStillOffBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35075a = imageView;
        this.f35076b = textView;
        this.f35077c = textView2;
    }
}
