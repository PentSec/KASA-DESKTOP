package com.tplink.iot.view.ipcamera.preview;

import com.tplink.iot.view.ipcamera.preview.display.PreviewDisplayAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TapoCameraPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Long;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TapoCameraPreviewFragment$updatePreview$1 extends Lambda implements yf0.l<Long, pf0.j> {
    final /* synthetic */ TapoCameraPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TapoCameraPreviewFragment$updatePreview$1(TapoCameraPreviewFragment tapoCameraPreviewFragment) {
        super(1);
        this.this$0 = tapoCameraPreviewFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(CameraPreviewInfo previewInfo, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(previewInfo, "$previewInfo");
        previewInfo.m(cVar.j());
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
        invoke2(l11);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Long l11) {
        for (final CameraPreviewInfo cameraPreviewInfo : this.this$0.previewDeviceListData) {
            z70.o.p(cameraPreviewInfo.getDeviceIdMD5(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.u1
                @Override // h80.b
                public final void a(Object obj) {
                    TapoCameraPreviewFragment$updatePreview$1.b(cameraPreviewInfo, (com.tplink.libtpmediaother.database.model.c) obj);
                }
            });
        }
        PreviewDisplayAdapter previewDisplayAdapter = this.this$0.recyclerViewAdapter;
        if (previewDisplayAdapter == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
            previewDisplayAdapter = null;
        }
        previewDisplayAdapter.s();
    }
}
