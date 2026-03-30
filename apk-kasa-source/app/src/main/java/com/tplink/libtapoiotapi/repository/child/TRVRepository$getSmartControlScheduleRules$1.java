package com.tplink.libtapoiotapi.repository.child;

import com.tplink.iot.cloud.bean.thing.result.GetScheduleRulesRequestParams;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TRVRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TRVRepository$getSmartControlScheduleRules$1 extends Lambda implements yf0.l<Throwable, ze0.t<? extends SmartControlScheduleRules>> {
    final /* synthetic */ GetScheduleRulesRequestParams $params;
    final /* synthetic */ TRVRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TRVRepository$getSmartControlScheduleRules$1(TRVRepository tRVRepository, GetScheduleRulesRequestParams getScheduleRulesRequestParams) {
        super(1);
        this.this$0 = tRVRepository;
        this.$params = getScheduleRulesRequestParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartControlScheduleRules b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (SmartControlScheduleRules) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends SmartControlScheduleRules> invoke(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this.this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        Integer start_index = this.$params.getStart_index();
        ze0.q<ThingRuleListResult<SmartControlScheduleRules>> qVarL0 = ((ThingBaseRepository) this.this$0).mThingCloudRepository.l0(((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingUrl(), ((ThingContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName(), start_index != null ? start_index.intValue() : 0, this.$params.getScheduleMode());
        final GetScheduleRulesRequestParams getScheduleRulesRequestParams = this.$params;
        final yf0.l<ThingRuleListResult<SmartControlScheduleRules>, SmartControlScheduleRules> lVar = new yf0.l<ThingRuleListResult<SmartControlScheduleRules>, SmartControlScheduleRules>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getSmartControlScheduleRules$1.1
            {
                super(1);
            }

            @Override // yf0.l
            public final SmartControlScheduleRules invoke(ThingRuleListResult<SmartControlScheduleRules> result) {
                Object next;
                kotlin.jvm.internal.j.h(result, "result");
                List<SmartControlScheduleRules> ruleList = result.getRuleList();
                kotlin.jvm.internal.j.g(ruleList, "result.ruleList");
                GetScheduleRulesRequestParams getScheduleRulesRequestParams2 = getScheduleRulesRequestParams;
                Iterator<T> it = ruleList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.j.c(((SmartControlScheduleRules) next).getScheduleMode(), getScheduleRulesRequestParams2.getScheduleMode())) {
                        break;
                    }
                }
                return (SmartControlScheduleRules) next;
            }
        };
        return qVarL0.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.za
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository$getSmartControlScheduleRules$1.b(lVar, obj);
            }
        });
    }
}
