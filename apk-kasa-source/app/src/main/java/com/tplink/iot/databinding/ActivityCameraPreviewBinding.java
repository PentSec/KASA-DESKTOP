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
public abstract class ActivityCameraPreviewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f26098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ActivityCameraPreviewModePartBinding f26099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ActivityCameraPreviewCloudVideoServerBinding f26100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f26102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f26103g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26104i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26105k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26107p;

    protected ActivityCameraPreviewBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, ActivityCameraPreviewModePartBinding activityCameraPreviewModePartBinding, ActivityCameraPreviewCloudVideoServerBinding activityCameraPreviewCloudVideoServerBinding, RecyclerView recyclerView, PullToRefreshContainer pullToRefreshContainer, NestedScrollView nestedScrollView) {
        super(obj, view, i11);
        this.f26097a = textView;
        this.f26098b = imageView;
        this.f26099c = activityCameraPreviewModePartBinding;
        this.f26100d = activityCameraPreviewCloudVideoServerBinding;
        this.f26101e = recyclerView;
        this.f26102f = pullToRefreshContainer;
        this.f26103g = nestedScrollView;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void e(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void f(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void h(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
