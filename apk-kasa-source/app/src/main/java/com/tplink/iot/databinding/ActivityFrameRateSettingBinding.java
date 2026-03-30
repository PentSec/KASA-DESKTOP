package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.FrameRateSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFrameRateSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f26897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected FrameRateSettingViewModel f26901f;

    protected ActivityFrameRateSettingBinding(Object obj, View view, int i11, View view2, ImageView imageView, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f26896a = view2;
        this.f26897b = imageView;
        this.f26898c = cameraLoadingView;
        this.f26899d = relativeLayout;
        this.f26900e = recyclerView;
    }

    public abstract void d(@Nullable FrameRateSettingViewModel frameRateSettingViewModel);
}
