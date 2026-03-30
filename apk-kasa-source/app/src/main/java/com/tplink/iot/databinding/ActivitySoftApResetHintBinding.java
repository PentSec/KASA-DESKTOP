package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySoftApResetHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f29842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f29843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29844c;

    protected ActivitySoftApResetHintBinding(Object obj, View view, int i11, ImageView imageView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f29842a = imageView;
        this.f29843b = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
