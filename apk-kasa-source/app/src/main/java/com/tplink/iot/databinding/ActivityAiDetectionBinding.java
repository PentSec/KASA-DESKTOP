package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAiDetectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f25433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected AIDetectionViewModel f25434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25435d;

    protected ActivityAiDetectionBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f25432a = cameraLoadingView;
        this.f25433b = recyclerView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AIDetectionViewModel aIDetectionViewModel);
}
