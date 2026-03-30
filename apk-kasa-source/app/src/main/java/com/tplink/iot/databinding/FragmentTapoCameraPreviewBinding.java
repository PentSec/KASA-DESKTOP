package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTapoCameraPreviewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ActivityCameraPreviewEmptyBinding f35682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f35683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ActivityCameraPreviewModePartBinding f35684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f35685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ActivityCameraPreviewCloudVideoServerBinding f35686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35687g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f35688i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f35689k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f35690o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f35691p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f35692q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f35693r;

    protected FragmentTapoCameraPreviewBinding(Object obj, View view, int i11, ImageView imageView, ActivityCameraPreviewEmptyBinding activityCameraPreviewEmptyBinding, ConstraintLayout constraintLayout, ActivityCameraPreviewModePartBinding activityCameraPreviewModePartBinding, TextView textView, ActivityCameraPreviewCloudVideoServerBinding activityCameraPreviewCloudVideoServerBinding, RecyclerView recyclerView, PullToRefreshContainer pullToRefreshContainer, NestedScrollView nestedScrollView) {
        super(obj, view, i11);
        this.f35681a = imageView;
        this.f35682b = activityCameraPreviewEmptyBinding;
        this.f35683c = constraintLayout;
        this.f35684d = activityCameraPreviewModePartBinding;
        this.f35685e = textView;
        this.f35686f = activityCameraPreviewCloudVideoServerBinding;
        this.f35687g = recyclerView;
        this.f35688i = pullToRefreshContainer;
        this.f35689k = nestedScrollView;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void e(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void f(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void h(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
