package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraPreviewCloudVideoServerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f26113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f26116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26119g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26120i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26121k;

    protected ActivityCameraPreviewCloudVideoServerBinding(Object obj, View view, int i11, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f26113a = imageView;
        this.f26114b = constraintLayout;
        this.f26115c = textView;
        this.f26116d = textView2;
        this.f26117e = textView3;
        this.f26118f = textView4;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void e(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void f(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
