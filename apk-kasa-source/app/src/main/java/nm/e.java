package nm;

import com.tplinkra.smartactions.model.Rule;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: UnknownRuleSchema.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnm/e;", "Lmm/a;", "Lcom/tplinkra/smartactions/model/Rule;", "a", "Llm/a;", "ruleBuilder", "<init>", "(Llm/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends mm.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(lm.a ruleBuilder) {
        super(ruleBuilder);
        j.h(ruleBuilder, "ruleBuilder");
    }

    @Override // mm.b
    public Rule a() {
        Rule ruleBuild = getRuleBuilder().m().build();
        j.g(ruleBuild, "ruleBuilder.createBaseRuleBuilder().build()");
        return ruleBuild;
    }
}
