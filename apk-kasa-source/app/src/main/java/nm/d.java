package nm;

import com.tplinkra.smartactions.model.Action;
import com.tplinkra.smartactions.model.Rule;
import com.tplinkra.smartactions.model.RuleAction;
import com.tplinkra.smartactions.model.execution.Execution;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ScheduleSceneRuleSchema.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"Lnm/d;", "Lmm/a;", "", "executionTargetId", "Lcom/tplinkra/smartactions/model/RuleAction;", "c", "Lcom/tplinkra/smartactions/model/Rule;", "a", "Llm/a;", "ruleBuilder", "<init>", "(Llm/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends mm.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(lm.a ruleBuilder) {
        super(ruleBuilder);
        j.h(ruleBuilder, "ruleBuilder");
    }

    private final RuleAction c(String executionTargetId) {
        Action actionJ = lm.a.j(Execution.ExecutionBuilder.anExecution().type("scene").target(executionTargetId).build());
        j.g(actionJ, "createAction(execution)");
        RuleAction ruleActionQ = lm.a.q(actionJ);
        j.g(ruleActionQ, "createRuleAction(action)");
        return ruleActionQ;
    }

    @Override // mm.b
    public Rule a() {
        String strX = getRuleBuilder().x();
        j.g(strX, "ruleBuilder.executionTargetId");
        Rule ruleBuild = getRuleBuilder().m().action(c(strX)).schedule(getRuleBuilder().z()).build();
        j.g(ruleBuild, "ruleBuilder.createBaseRu…\n                .build()");
        return ruleBuild;
    }
}
