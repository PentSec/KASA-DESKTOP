package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.widget.camerapreview.PreviewDisplayView;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemCameraPreviewRatio43Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RoundImageView f36189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PreviewDisplayView f36190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected String f36191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected CameraPreviewInfo f36192d;

    protected ItemCameraPreviewRatio43Binding(Object obj, View view, int i11, RoundImageView roundImageView, PreviewDisplayView previewDisplayView) {
        super(obj, view, i11);
        this.f36189a = roundImageView;
        this.f36190b = previewDisplayView;
    }
}
