package com.tplink.iot.viewmodel.ipcamera.setting.video;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: VideoQualityViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lze0/t;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Boolean;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class VideoQualityViewModel$setResolution$1$4 extends Lambda implements yf0.l<Boolean, t<? extends Boolean>> {
    final /* synthetic */ VideoQualityViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VideoQualityViewModel$setResolution$1$4(VideoQualityViewModel videoQualityViewModel) {
        super(1);
        this.this$0 = videoQualityViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final t<? extends Boolean> invoke(Boolean it) {
        kotlin.jvm.internal.j.h(it, "it");
        if (this.this$0.originalHDRStatus == this.this$0.getVideoHdrSwitch().get()) {
            return q.h0(Boolean.TRUE);
        }
        q<Boolean> qVarN0 = this.this$0.liveVideoRepository.n0(this.this$0.getVideoHdrSwitch().get());
        final VideoQualityViewModel videoQualityViewModel = this.this$0;
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel$setResolution$1$4.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                videoQualityViewModel.getVideoHdrSwitch().set(!videoQualityViewModel.getVideoHdrSwitch().get());
            }
        };
        return qVarN0.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.video.o
            @Override // df0.g
            public final void accept(Object obj) {
                VideoQualityViewModel$setResolution$1$4.b(lVar, obj);
            }
        });
    }
}
