package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraPreviewModePartBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f26136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f26137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26140g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26141i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f26142k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26144p;

    protected ActivityCameraPreviewModePartBinding(Object obj, View view, int i11, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f26134a = linearLayout;
        this.f26135b = linearLayout2;
        this.f26136c = imageView;
        this.f26137d = imageView2;
        this.f26138e = textView;
        this.f26139f = textView2;
        this.f26140g = textView3;
        this.f26141i = textView4;
        this.f26142k = textView5;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void e(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
