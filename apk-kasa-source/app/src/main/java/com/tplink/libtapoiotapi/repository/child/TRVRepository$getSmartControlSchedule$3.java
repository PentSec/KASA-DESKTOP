package com.tplink.libtapoiotapi.repository.child;

import com.tplink.iot.cloud.bean.thing.result.GetScheduleRulesRequestParams;
import com.tplink.iot.cloud.bean.thing.result.SmartControlSchedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TRVRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u001e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0003 \u0004*\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "it", "Lze0/t;", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlSchedule;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TRVRepository$getSmartControlSchedule$3 extends Lambda implements yf0.l<SmartControlScheduleInfo, ze0.t<? extends SmartControlSchedule>> {
    final /* synthetic */ TRVRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TRVRepository$getSmartControlSchedule$3(TRVRepository tRVRepository) {
        super(1);
        this.this$0 = tRVRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends SmartControlSchedule> invoke(final SmartControlScheduleInfo it) {
        kotlin.jvm.internal.j.h(it, "it");
        if (!kotlin.jvm.internal.j.c(it.getEnable(), Boolean.TRUE) || it.getMode() == null) {
            return ze0.q.h0(new SmartControlSchedule(it, null));
        }
        ze0.q<SmartControlScheduleRules> qVarI8 = this.this$0.i8(new GetScheduleRulesRequestParams(it.getMode(), 0));
        final TRVRepository tRVRepository = this.this$0;
        final yf0.l<SmartControlScheduleRules, ze0.t<? extends SmartControlSchedule>> lVar = new yf0.l<SmartControlScheduleRules, ze0.t<? extends SmartControlSchedule>>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlSchedule$3.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yf0.l
            public final ze0.t<? extends SmartControlSchedule> invoke(SmartControlScheduleRules rules) {
                kotlin.jvm.internal.j.h(rules, "rules");
                return ze0.q.h0(new SmartControlSchedule(it, (SmartControlScheduleRules) tRVRepository.mScheduleRulesLiveData.getValue()));
            }
        };
        return qVarI8.P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.va
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository$getSmartControlSchedule$3.b(lVar, obj);
            }
        });
    }
}
