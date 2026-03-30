package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemKasaCameraPreviewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RoundImageView f36390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final KasaPreviewDisplayView f36391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected CameraPreviewInfo f36392c;

    protected ItemKasaCameraPreviewBinding(Object obj, View view, int i11, RoundImageView roundImageView, KasaPreviewDisplayView kasaPreviewDisplayView) {
        super(obj, view, i11);
        this.f36390a = roundImageView;
        this.f36391b = kasaPreviewDisplayView;
    }

    public abstract void d(@Nullable CameraPreviewInfo cameraPreviewInfo);
}
