package nm;

import com.tplinkra.iot.devices.common.DeviceStateCondition;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.smartactions.model.Action;
import com.tplinkra.smartactions.model.Condition;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.RuleCondition;
import com.tplinkra.smartactions.model.behavior.ConcurrentExecutionBehavior;
import com.tplinkra.smartactions.model.conditions.EventCondition;
import com.tplinkra.smartactions.model.conditions.RuleConditionType;
import com.tplinkra.smartactions.model.conditions.TimeCondition;
import com.tplinkra.smartactions.model.execution.Execution;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MotionSensingRuleSchema.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J.\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0013\u001a\u00020\u0012H\u0016¨\u0006\u0018"}, d2 = {"Lnm/c;", "Lmm/a;", "", "eventConditionDeviceId", "executionTargetId", "", "eventConditionNames", "Lcom/tplinkra/smartactions/model/conditions/TimeCondition;", "timeCondition", "Lcom/tplinkra/smartactions/model/RuleCondition;", "d", "", "autoOffTime", "", "isAutoOffEnabled", "Lcom/tplinkra/smartactions/model/RuleAction;", "c", "(Ljava/lang/String;Ljava/lang/Long;Z)Lcom/tplinkra/smartactions/model/RuleAction;", "Lcom/tplinkra/smartactions/model/Rule;", "a", "Llm/a;", "ruleBuilder", "<init>", "(Llm/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends mm.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(lm.a ruleBuilder) {
        super(ruleBuilder);
        j.h(ruleBuilder, "ruleBuilder");
    }

    private final RuleAction c(String executionTargetId, Long autoOffTime, boolean isAutoOffEnabled) {
        ArrayList arrayList = new ArrayList();
        Execution executionU = lm.a.u(executionTargetId, true);
        j.g(executionU, "createTurnOnOffDeviceExe…(executionTargetId, true)");
        Action actionJ = lm.a.j(executionU);
        j.g(actionJ, "createAction(deviceExecution)");
        arrayList.add(actionJ);
        Action actionL = lm.a.l(executionTargetId, Long.valueOf(TimeUnit.MINUTES.toMillis(1L)), false);
        j.g(actionL, "createAutoOffAction(exec…),\n                false)");
        if (autoOffTime != null) {
            actionL = lm.a.l(executionTargetId, Long.valueOf(autoOffTime.longValue()), isAutoOffEnabled);
            j.g(actionL, "createAutoOffAction(exec…Id, it, isAutoOffEnabled)");
        }
        arrayList.add(actionL);
        RuleAction ruleActionR = lm.a.r(arrayList);
        j.g(ruleActionR, "createRuleAction(actionSteps)");
        return ruleActionR;
    }

    private final RuleCondition d(String eventConditionDeviceId, String executionTargetId, List<String> eventConditionNames, TimeCondition timeCondition) {
        EventCondition eventConditionN = lm.a.n(eventConditionDeviceId, eventConditionNames, timeCondition);
        j.g(eventConditionN, "createEventCondition(eve…tionNames, timeCondition)");
        DeviceStateCondition deviceStateConditionO = lm.a.o(executionTargetId, false);
        j.g(deviceStateConditionO, "createOnOffDeviceStateCo…executionTargetId, false)");
        RuleCondition ruleConditionBuild = RuleCondition.builder().type(RuleConditionType.all).steps(q.d(Condition.builder().event(eventConditionN).device(deviceStateConditionO).enabled(true).build())).build();
        j.g(ruleConditionBuild, "builder()\n              …\n                .build()");
        return ruleConditionBuild;
    }

    @Override // mm.b
    public Rule a() {
        List<String> listL = r.l(EventConstants.Device.NAME_MOTION_TRIGGERED, EventConstants.Device.NAME_SOUND_TRIGGERED);
        TimeCondition timeCondition = getRuleBuilder().A();
        if (timeCondition == null) {
            timeCondition = lm.a.h(null, null);
        }
        String strV = getRuleBuilder().v();
        j.g(strV, "ruleBuilder.eventConditionDeviceId");
        String strX = getRuleBuilder().x();
        j.g(strX, "ruleBuilder.executionTargetId");
        j.g(timeCondition, "timeCondition");
        RuleCondition ruleConditionD = d(strV, strX, listL, timeCondition);
        String strX2 = getRuleBuilder().x();
        j.g(strX2, "ruleBuilder.executionTargetId");
        Rule ruleBuild = getRuleBuilder().m().condition(ruleConditionD).action(c(strX2, getRuleBuilder().w(), getRuleBuilder().E())).behavior(lm.a.s(ConcurrentExecutionBehavior.SKIP)).build();
        j.g(ruleBuild, "ruleBuilder.createBaseRu…\n                .build()");
        return ruleBuild;
    }
}
