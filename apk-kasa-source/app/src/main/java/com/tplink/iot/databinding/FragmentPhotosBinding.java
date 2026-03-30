package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoryDownloadViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPhotosBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f33720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CollapsingToolbarLayout f33722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f33724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f33725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33726g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final DialogMemoryBottomOperationBinding f33727i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final DialogMemoryBottomDownloadOperationBinding f33728k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f33729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected MemoriesViewModel f33730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected MemoryDownloadViewModel f33731q;

    protected FragmentPhotosBinding(Object obj, View view, int i11, View view2, RelativeLayout relativeLayout, CollapsingToolbarLayout collapsingToolbarLayout, RecyclerView recyclerView, CameraLoadingView cameraLoadingView, ImageView imageView, LinearLayout linearLayout, DialogMemoryBottomOperationBinding dialogMemoryBottomOperationBinding, DialogMemoryBottomDownloadOperationBinding dialogMemoryBottomDownloadOperationBinding) {
        super(obj, view, i11);
        this.f33720a = view2;
        this.f33721b = relativeLayout;
        this.f33722c = collapsingToolbarLayout;
        this.f33723d = recyclerView;
        this.f33724e = cameraLoadingView;
        this.f33725f = imageView;
        this.f33726g = linearLayout;
        this.f33727i = dialogMemoryBottomOperationBinding;
        this.f33728k = dialogMemoryBottomDownloadOperationBinding;
    }

    public abstract void d(@Nullable MemoryDownloadViewModel memoryDownloadViewModel);

    public abstract void e(@Nullable MemoriesViewModel memoriesViewModel);

    public abstract void f(@Nullable f fVar);
}
