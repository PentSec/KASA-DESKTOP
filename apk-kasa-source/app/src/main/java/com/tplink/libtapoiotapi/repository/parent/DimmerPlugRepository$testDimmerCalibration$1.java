package com.tplink.libtapoiotapi.repository.parent;

import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.TestDimmerCalibrationParams;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;
import com.tplinkra.smartactions.AbstractSmartActions;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DimmerPlugRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class DimmerPlugRepository$testDimmerCalibration$1 extends Lambda implements yf0.l<Throwable, ze0.t<? extends Boolean>> {
    final /* synthetic */ TestDimmerCalibrationParams $params;
    final /* synthetic */ DimmerPlugRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DimmerPlugRepository$testDimmerCalibration$1(DimmerPlugRepository dimmerPlugRepository, TestDimmerCalibrationParams testDimmerCalibrationParams) {
        super(1);
        this.this$0 = dimmerPlugRepository;
        this.$params = testDimmerCalibrationParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends Boolean> invoke(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this.this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.q(AbstractSmartActions.delay, Integer.valueOf(this.$params.getDelay()));
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(this.$params.getDuration()));
        ze0.q<ThingServiceExecResult> qVarM = ((ThingBaseRepository) this.this$0).mThingCloudRepository.M(((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingUrl(), ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName(), ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingGatewayUrlV2(), new ThingServiceParams(AbstractDimmableSmartSwitch.testDimmerCalibration, jVar));
        final AnonymousClass1 anonymousClass1 = new yf0.l<ThingServiceExecResult, Boolean>() { // from class: com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository$testDimmerCalibration$1.1
            @Override // yf0.l
            public final Boolean invoke(ThingServiceExecResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        return qVarM.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.z3
            @Override // df0.l
            public final Object apply(Object obj) {
                return DimmerPlugRepository$testDimmerCalibration$1.b(anonymousClass1, obj);
            }
        });
    }
}
