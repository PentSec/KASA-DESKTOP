package com.tplink.iot.widget.camerapreview;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PreviewDisplayView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Long;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PreviewDisplayView$onActivityResume$disposable$1 extends Lambda implements yf0.l<Long, pf0.j> {
    final /* synthetic */ PreviewDisplayView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreviewDisplayView$onActivityResume$disposable$1(PreviewDisplayView previewDisplayView) {
        super(1);
        this.this$0 = previewDisplayView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(PreviewDisplayView this$0, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.previewCoverLiveData.setValue(vv.d.a(cVar.j()));
        this$0.previewCoverVisibilityLiveData.setValue(Boolean.TRUE);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
        invoke2(l11);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Long l11) {
        String deviceIdMD5 = this.this$0.getDeviceIdMD5();
        if (deviceIdMD5 != null) {
            final PreviewDisplayView previewDisplayView = this.this$0;
            z70.o.p(deviceIdMD5, new h80.b() { // from class: com.tplink.iot.widget.camerapreview.a0
                @Override // h80.b
                public final void a(Object obj) {
                    PreviewDisplayView$onActivityResume$disposable$1.b(previewDisplayView, (com.tplink.libtpmediaother.database.model.c) obj);
                }
            });
        }
        this.this$0.liveTagLiveData.setValue(Boolean.valueOf(r10.d.H0().c("LIVE_ICON_VISIBLE", false)));
        this.this$0.speedTagLiveData.setValue(Boolean.valueOf(r10.d.H0().c("SPEED_ICON_VISIBLE", false)));
    }
}
