package com.tplink.libtpnetwork.robotnetwork.net.repo;

import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.ScheduleRuleParams;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotScheduleRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/params/ScheduleRuleParams;", "it", "Lze0/t;", "Lcom/tplink/iot/cloud/bean/thing/result/ThingRuleListResult;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/params/ScheduleRuleParams;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotScheduleRepository$getScheduleRulesFromThing$1 extends Lambda implements yf0.l<ScheduleRuleParams, ze0.t<? extends ThingRuleListResult<ScheduleRule>>> {
    final /* synthetic */ ScheduleRuleParams $params;
    final /* synthetic */ RobotScheduleRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotScheduleRepository$getScheduleRulesFromThing$1(RobotScheduleRepository robotScheduleRepository, ScheduleRuleParams scheduleRuleParams) {
        super(1);
        this.this$0 = robotScheduleRepository;
        this.$params = scheduleRuleParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThingRuleListResult b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ThingRuleListResult) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends ThingRuleListResult<ScheduleRule>> invoke(ScheduleRuleParams it) {
        kotlin.jvm.internal.j.h(it, "it");
        RobotScheduleRepository robotScheduleRepository = this.this$0;
        ze0.q<ThingRuleListResult<com.tplink.iot.cloud.bean.robot.ScheduleRule>> qVarG0 = robotScheduleRepository.f70843b.g0(((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) robotScheduleRepository).mThingContext).getThingUrl(), ((TPRobotDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getThingName(), this.$params.getStartIndex());
        final AnonymousClass1 anonymousClass1 = new yf0.l<ThingRuleListResult<com.tplink.iot.cloud.bean.robot.ScheduleRule>, ThingRuleListResult<ScheduleRule>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotScheduleRepository$getScheduleRulesFromThing$1.1
            @Override // yf0.l
            public final ThingRuleListResult<ScheduleRule> invoke(ThingRuleListResult<com.tplink.iot.cloud.bean.robot.ScheduleRule> it2) {
                ArrayList arrayList;
                kotlin.jvm.internal.j.h(it2, "it");
                List<com.tplink.iot.cloud.bean.robot.ScheduleRule> ruleList = it2.getRuleList();
                if (ruleList != null) {
                    List<com.tplink.iot.cloud.bean.robot.ScheduleRule> list = ruleList;
                    arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
                    for (com.tplink.iot.cloud.bean.robot.ScheduleRule cloudRule : list) {
                        ScheduleRule.Companion companion = ScheduleRule.INSTANCE;
                        kotlin.jvm.internal.j.g(cloudRule, "cloudRule");
                        arrayList.add(companion.createFromCloudModel(cloudRule));
                    }
                } else {
                    arrayList = null;
                }
                ThingRuleListResult<ScheduleRule> thingRuleListResult = new ThingRuleListResult<>();
                thingRuleListResult.setCurrentRuleId(it2.getCurrentRuleId());
                thingRuleListResult.setMaxCount(it2.getMaxCount());
                thingRuleListResult.setEnable(it2.isEnable());
                thingRuleListResult.setStartIndex(it2.getStartIndex());
                thingRuleListResult.setSum(it2.getSum());
                thingRuleListResult.setRuleList(arrayList);
                return thingRuleListResult;
            }
        };
        return qVarG0.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k5
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotScheduleRepository$getScheduleRulesFromThing$1.b(anonymousClass1, obj);
            }
        });
    }
}
