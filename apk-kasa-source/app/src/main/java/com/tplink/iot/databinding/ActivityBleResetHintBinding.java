package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBleResetHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f25985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f25986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25987c;

    protected ActivityBleResetHintBinding(Object obj, View view, int i11, ImageView imageView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f25985a = imageView;
        this.f25986b = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
