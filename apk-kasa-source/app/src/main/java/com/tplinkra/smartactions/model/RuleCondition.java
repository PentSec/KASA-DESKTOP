package com.tplinkra.smartactions.model;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.smartactions.model.conditions.RuleConditionType;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RuleCondition {
    private List<Condition> steps;
    private RuleConditionType type;

    public static final class RuleConditionBuilder {
        private List<Condition> steps;
        private RuleConditionType type;

        public static RuleConditionBuilder aRuleCondition() {
            return new RuleConditionBuilder();
        }

        public RuleCondition build() {
            RuleCondition ruleCondition = new RuleCondition();
            ruleCondition.setType(this.type);
            ruleCondition.setSteps(this.steps);
            return ruleCondition;
        }

        public RuleConditionBuilder steps(List<Condition> list) {
            this.steps = list;
            return this;
        }

        public RuleConditionBuilder type(RuleConditionType ruleConditionType) {
            this.type = ruleConditionType;
            return this;
        }

        private RuleConditionBuilder() {
        }
    }

    public static RuleConditionBuilder builder() {
        return new RuleConditionBuilder();
    }

    public List<Condition> getSteps() {
        return this.steps;
    }

    public RuleConditionType getType() {
        return this.type;
    }

    public void setSteps(List<Condition> list) {
        this.steps = list;
    }

    public void setType(RuleConditionType ruleConditionType) {
        this.type = ruleConditionType;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RuleCondition m135clone() {
        return (RuleCondition) Utils.C(Utils.A0(this), RuleCondition.class);
    }
}
