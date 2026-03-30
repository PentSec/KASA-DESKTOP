package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMemoriesImageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final SubsamplingScaleImageView f28258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SubsamplingScaleImageView f28259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f28260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final DialogMemoryBottomOperationBinding f28261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f28262g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected MemoriesViewModel f28263i;

    protected ActivityMemoriesImageBinding(Object obj, View view, int i11, ImageView imageView, CameraLoadingView cameraLoadingView, SubsamplingScaleImageView subsamplingScaleImageView, SubsamplingScaleImageView subsamplingScaleImageView2, View view2, DialogMemoryBottomOperationBinding dialogMemoryBottomOperationBinding) {
        super(obj, view, i11);
        this.f28256a = imageView;
        this.f28257b = cameraLoadingView;
        this.f28258c = subsamplingScaleImageView;
        this.f28259d = subsamplingScaleImageView2;
        this.f28260e = view2;
        this.f28261f = dialogMemoryBottomOperationBinding;
    }

    @NonNull
    public static ActivityMemoriesImageBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityMemoriesImageBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ActivityMemoriesImageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_memories_image, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable MemoriesViewModel memoriesViewModel);

    public abstract void h(@Nullable f fVar);
}
