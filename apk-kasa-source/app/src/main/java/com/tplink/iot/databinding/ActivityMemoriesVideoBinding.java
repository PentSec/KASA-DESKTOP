package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMemoriesVideoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f28276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final DialogMemoryBottomOperationBinding f28279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f28280g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected MemoriesViewModel f28281i;

    protected ActivityMemoriesVideoBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, ConstraintLayout constraintLayout, View view2, FrameLayout frameLayout, TextView textView, DialogMemoryBottomOperationBinding dialogMemoryBottomOperationBinding) {
        super(obj, view, i11);
        this.f28274a = cameraLoadingView;
        this.f28275b = constraintLayout;
        this.f28276c = view2;
        this.f28277d = frameLayout;
        this.f28278e = textView;
        this.f28279f = dialogMemoryBottomOperationBinding;
    }

    @NonNull
    public static ActivityMemoriesVideoBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityMemoriesVideoBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ActivityMemoriesVideoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_memories_video, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable MemoriesViewModel memoriesViewModel);

    public abstract void h(@Nullable f fVar);
}
