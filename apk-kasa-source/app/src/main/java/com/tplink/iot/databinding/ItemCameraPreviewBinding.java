package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.widget.camerapreview.PreviewDisplayView;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemCameraPreviewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RoundImageView f36180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PreviewDisplayView f36181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f36182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected String f36183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected CameraPreviewInfo f36184e;

    protected ItemCameraPreviewBinding(Object obj, View view, int i11, RoundImageView roundImageView, PreviewDisplayView previewDisplayView, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f36180a = roundImageView;
        this.f36181b = previewDisplayView;
        this.f36182c = frameLayout;
    }

    @Nullable
    public String d() {
        return this.f36183d;
    }

    public abstract void e(@Nullable String str);

    public abstract void f(@Nullable CameraPreviewInfo cameraPreviewInfo);
}
