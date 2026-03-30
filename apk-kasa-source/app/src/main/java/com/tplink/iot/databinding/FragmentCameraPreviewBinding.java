package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraPreviewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f31813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f31815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f31817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f31818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f31819g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f31820i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f31821k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f31822o;

    protected FragmentCameraPreviewBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, NestedScrollView nestedScrollView, RecyclerView recyclerView, PullToRefreshContainer pullToRefreshContainer, TextView textView2) {
        super(obj, view, i11);
        this.f31813a = textView;
        this.f31814b = imageView;
        this.f31815c = nestedScrollView;
        this.f31816d = recyclerView;
        this.f31817e = pullToRefreshContainer;
        this.f31818f = textView2;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void e(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void f(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void h(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
