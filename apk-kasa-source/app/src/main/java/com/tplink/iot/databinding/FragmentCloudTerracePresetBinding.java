package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCloudTerracePresetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f32439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected CloudTerracePresetViewModel f32440e;

    protected FragmentCloudTerracePresetBinding(Object obj, View view, int i11, RecyclerView recyclerView, CameraLoadingView cameraLoadingView, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f32436a = recyclerView;
        this.f32437b = cameraLoadingView;
        this.f32438c = imageView;
        this.f32439d = textView;
    }

    public abstract void d(@Nullable CloudTerracePresetViewModel cloudTerracePresetViewModel);
}
