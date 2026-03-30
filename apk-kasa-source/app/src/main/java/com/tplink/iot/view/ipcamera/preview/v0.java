package com.tplink.iot.view.ipcamera.preview;

import androidx.databinding.BindingAdapter;

/* JADX INFO: compiled from: KasaPreviewDisplayViewBindingAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class v0 {
    @BindingAdapter({"previewInfo"})
    public static void a(KasaPreviewDisplayView kasaPreviewDisplayView, CameraPreviewInfo cameraPreviewInfo) {
        kasaPreviewDisplayView.setPreviewInfo(cameraPreviewInfo);
    }
}
