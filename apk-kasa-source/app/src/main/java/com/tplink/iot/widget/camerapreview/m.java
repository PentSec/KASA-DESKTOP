package com.tplink.iot.widget.camerapreview;

import android.content.Context;
import android.view.ViewGroup;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: DisplayView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H&J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/m;", "Lu4/b;", "Landroid/view/ViewGroup;", "getParentView", "Landroid/content/Context;", "getContextForView", "Lze0/q;", "", "vf", "x5", "getFirmwareIntent", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Ac", "Lcom/tplink/iot/widget/camerapreview/n;", "viewState", "Lpf0/j;", "M7", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface m extends u4.b {
    ze0.q<CameraPreviewInfo> Ac();

    void M7(DisplayViewState displayViewState);

    Context getContextForView();

    ze0.q<Boolean> getFirmwareIntent();

    ViewGroup getParentView();

    ze0.q<Boolean> vf();

    ze0.q<Boolean> x5();
}
