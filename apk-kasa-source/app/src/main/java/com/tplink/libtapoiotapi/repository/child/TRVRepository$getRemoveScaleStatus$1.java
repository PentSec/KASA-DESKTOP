package com.tplink.libtapoiotapi.repository.child;

import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.RemoveScaleStatusResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TRVRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/RemoveScaleStatusResult;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TRVRepository$getRemoveScaleStatus$1 extends Lambda implements yf0.l<Throwable, ze0.t<? extends RemoveScaleStatusResult>> {
    final /* synthetic */ TRVRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TRVRepository$getRemoveScaleStatus$1(TRVRepository tRVRepository) {
        super(1);
        this.this$0 = tRVRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoveScaleStatusResult b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (RemoveScaleStatusResult) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends RemoveScaleStatusResult> invoke(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this.this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        TRVRepository tRVRepository = this.this$0;
        ze0.q thingShadow = tRVRepository.getThingShadow(((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) tRVRepository).mThingContext).getThingUrl(), ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName());
        final TRVRepository tRVRepository2 = this.this$0;
        final yf0.l<ThingShadowResult, RemoveScaleStatusResult> lVar = new yf0.l<ThingShadowResult, RemoveScaleStatusResult>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getRemoveScaleStatus$1.1
            {
                super(1);
            }

            @Override // yf0.l
            public final RemoveScaleStatusResult invoke(ThingShadowResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return new RemoveScaleStatusResult(tRVRepository2.L8(it).contains(EnumTRVState.REMOVING_SCALE) ? 1 : 0);
            }
        };
        return thingShadow.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.qa
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository$getRemoveScaleStatus$1.b(lVar, obj);
            }
        });
    }
}
