package com.tplink.iot.widget.camerapreview;

import androidx.databinding.BindingAdapter;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;

/* JADX INFO: compiled from: PreviewDisplayViewBindingAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class b0 {
    @BindingAdapter({"deviceIdMD5"})
    public static void a(PreviewDisplayView previewDisplayView, String str) {
        previewDisplayView.setDeviceIdMD5(str);
    }

    @BindingAdapter({"previewInfo"})
    public static void b(PreviewDisplayView previewDisplayView, CameraPreviewInfo cameraPreviewInfo) {
        previewDisplayView.setPreviewInfo(cameraPreviewInfo);
    }
}
