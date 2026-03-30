package com.tplink.iot.view.ipcamera.preview;

import androidx.core.widget.NestedScrollView;
import com.tplink.libbaseui.base.core.BaseFragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/CameraPreviewFragment$initView$2", "Landroidx/core/widget/NestedScrollView$OnScrollChangeListener;", "Landroidx/core/widget/NestedScrollView;", "v", "", "scrollX", "scrollY", "oldScrollX", "oldScrollY", "Lpf0/j;", "onScrollChange", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPreviewFragment$initView$2 implements NestedScrollView.OnScrollChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CameraPreviewFragment f52840a;

    CameraPreviewFragment$initView$2(CameraPreviewFragment cameraPreviewFragment) {
        this.f52840a = cameraPreviewFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(CameraPreviewFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.td();
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public void onScrollChange(NestedScrollView v11, int i11, int i12, int i13, int i14) {
        kotlin.jvm.internal.j.h(v11, "v");
        ((BaseFragment) this.f52840a).f64105a.removeCallbacksAndMessages(null);
        com.tplink.libbaseui.base.core.r rVar = ((BaseFragment) this.f52840a).f64105a;
        final CameraPreviewFragment cameraPreviewFragment = this.f52840a;
        rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.c0
            @Override // java.lang.Runnable
            public final void run() {
                CameraPreviewFragment$initView$2.b(cameraPreviewFragment);
            }
        }, this.f52840a.CHECK_DELAY);
    }
}
