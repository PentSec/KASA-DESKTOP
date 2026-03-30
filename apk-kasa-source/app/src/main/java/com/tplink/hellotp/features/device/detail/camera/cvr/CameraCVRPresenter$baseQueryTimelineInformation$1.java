package com.tplink.hellotp.features.device.detail.camera.cvr;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.camera.impl.EventTriggerType;
import java.util.Date;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import xb.CVREvent;

/* JADX INFO: compiled from: CameraCVRPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRPresenter$baseQueryTimelineInformation$1", "Lmo/a;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraCVRPresenter$baseQueryTimelineInformation$1 extends mo.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ CameraCVRPresenter f12930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Date f12931e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraCVRPresenter$baseQueryTimelineInformation$1(com.tplink.hellotp.util.b bVar, CameraCVRPresenter cameraCVRPresenter, Date date) {
        super(bVar);
        this.f12930d = cameraCVRPresenter;
        this.f12931e = date;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(CameraCVRPresenter this$0, s8.e it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        this$0.availableRecordingList.addAll(it.getCameraCVRInformation().a());
        this$0.availableRecordingList = this$0.P8(this$0.availableRecordingList);
        this$0.detectZoneList.addAll(it.getCameraCVRInformation().b());
        for (CVREvent cVREvent : this$0.detectZoneList) {
            EventTriggerType eventTriggerType = cVREvent.getEventTriggerType();
            if (eventTriggerType == null) {
                eventTriggerType = EventTriggerType.MOTION;
            }
            cVREvent.e(eventTriggerType);
        }
        this$0.detectZoneList = this$0.P8(this$0.detectZoneList);
        return new j0(this$0.availableRecordingList, this$0.detectZoneList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
    public void d(IOTResponse<?> iOTResponse) {
        super.d(iOTResponse);
        Object data = iOTResponse != null ? iOTResponse.getData() : null;
        final s8.e eVar = data instanceof s8.e ? (s8.e) data : null;
        if (eVar != null) {
            final CameraCVRPresenter cameraCVRPresenter = this.f12930d;
            final Date date = this.f12931e;
            p000do.b bVarC = p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.m0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return CameraCVRPresenter$baseQueryTimelineInformation$1.n(cameraCVRPresenter, eVar);
                }
            });
            final yf0.l<j0, pf0.j> lVar = new yf0.l<j0, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRPresenter$baseQueryTimelineInformation$1$onComplete$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(j0 j0Var) {
                    invoke2(j0Var);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(j0 it) {
                    if (cameraCVRPresenter.C8()) {
                        if (date != null) {
                            i0 i0Var = (i0) cameraCVRPresenter.B8();
                            if (i0Var != null) {
                                kotlin.jvm.internal.j.g(it, "it");
                                i0Var.k9(it, date);
                                return;
                            }
                            return;
                        }
                        i0 i0Var2 = (i0) cameraCVRPresenter.B8();
                        if (i0Var2 != null) {
                            kotlin.jvm.internal.j.g(it, "it");
                            i0Var2.wg(it);
                        }
                    }
                }
            };
            bVarC.f(new p000do.f() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.n0
                @Override // p000do.f
                public final void onSuccess(Object obj) {
                    CameraCVRPresenter$baseQueryTimelineInformation$1.o(lVar, obj);
                }
            });
        }
    }

    @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
    public void f(IOTResponse<?> iOTResponse) {
        super.f(iOTResponse);
        com.tplink.hellotp.util.r.b(CameraCVRPresenter.INSTANCE.a(), td0.c.k(iOTResponse));
    }

    @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
    public void g(IOTResponse<?> iOTResponse) {
        com.tplink.hellotp.util.r.b(CameraCVRPresenter.INSTANCE.a(), td0.c.j(iOTResponse));
    }
}
