package com.tplinkra.smartactions.model;

import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.notifications.model.ChannelSettings;
import com.tplinkra.smartactions.SmartActionsUtils;
import java.lang.reflect.Type;
import java.util.Date;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(RuleDeserializer.class)
public class Rule {
    private Long accountId;
    private String accountUid;
    private RuleAction action;
    private String alias;
    private RuleBehavior behavior;
    private RuleCondition condition;
    private Date createdOn;
    private String description;
    private Boolean enabled;
    private String icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73549id;
    private ChannelSettings notify;
    private RuleSchedule schedule;
    private String tag;
    private Date updatedOn;

    public static final class RuleBuilder {
        private Long accountId;
        private String accountUid;
        private RuleAction action;
        private String alias;
        private RuleBehavior behavior;
        private RuleCondition condition;
        private Date createdOn;
        private String description;
        private Boolean enabled;
        private String icon;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f73550id;
        private ChannelSettings notify;
        private RuleSchedule schedule;
        private String tag;
        private Date updatedOn;

        public static RuleBuilder aRule() {
            return new RuleBuilder();
        }

        public RuleBuilder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public RuleBuilder accountUid(String str) {
            this.accountUid = str;
            return this;
        }

        public RuleBuilder action(RuleAction ruleAction) {
            this.action = ruleAction;
            return this;
        }

        public RuleBuilder alias(String str) {
            this.alias = str;
            return this;
        }

        public RuleBuilder behavior(RuleBehavior ruleBehavior) {
            this.behavior = ruleBehavior;
            return this;
        }

        public Rule build() {
            Rule rule = new Rule();
            rule.setId(this.f73550id);
            rule.setAccountId(this.accountId);
            rule.setAccountUid(this.accountUid);
            rule.setAlias(this.alias);
            rule.setDescription(this.description);
            rule.setTag(this.tag);
            rule.setSchedule(this.schedule);
            rule.setCondition(this.condition);
            rule.setAction(this.action);
            rule.setBehavior(this.behavior);
            rule.setEnabled(this.enabled);
            rule.setNotify(this.notify);
            rule.setIcon(this.icon);
            rule.setCreatedOn(this.createdOn);
            rule.setUpdatedOn(this.updatedOn);
            return rule;
        }

        public RuleBuilder condition(RuleCondition ruleCondition) {
            this.condition = ruleCondition;
            return this;
        }

        public RuleBuilder createdOn(Date date) {
            this.createdOn = date;
            return this;
        }

        public RuleBuilder description(String str) {
            this.description = str;
            return this;
        }

        public RuleBuilder enabled(Boolean bool) {
            this.enabled = bool;
            return this;
        }

        public RuleBuilder icon(String str) {
            this.icon = str;
            return this;
        }

        public RuleBuilder id(String str) {
            this.f73550id = str;
            return this;
        }

        public RuleBuilder notify(ChannelSettings channelSettings) {
            this.notify = channelSettings;
            return this;
        }

        public RuleBuilder schedule(RuleSchedule ruleSchedule) {
            this.schedule = ruleSchedule;
            return this;
        }

        public RuleBuilder tag(String str) {
            this.tag = str;
            return this;
        }

        public RuleBuilder updatedOn(Date date) {
            this.updatedOn = date;
            return this;
        }

        private RuleBuilder() {
        }
    }

    public static final class RuleDeserializer implements g<Rule> {
        private static final SDKLogger logger = SDKLogger.v(RuleDeserializer.class);

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public Rule deserialize(h hVar, Type type, f fVar) {
            try {
                return SmartActionsUtils.f(hVar.f());
            } catch (Exception e11) {
                j jVarF = hVar.f();
                String strW = Utils.W(jVarF, "id");
                Long lV = Utils.V(jVarF, "accountId");
                logger.z("RuleDeserializationFailed: AccountId: " + lV + ", RuleId: " + strW);
                throw new GeneralException(e11);
            }
        }
    }

    public static RuleBuilder builder() {
        return new RuleBuilder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public String getAccountUid() {
        return this.accountUid;
    }

    public RuleAction getAction() {
        return this.action;
    }

    public String getAlias() {
        return this.alias;
    }

    public RuleBehavior getBehavior() {
        return this.behavior;
    }

    public RuleCondition getCondition() {
        return this.condition;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public String getDescription() {
        return this.description;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.f73549id;
    }

    public ChannelSettings getNotify() {
        return this.notify;
    }

    public RuleSchedule getSchedule() {
        return this.schedule;
    }

    public String getTag() {
        return this.tag;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setAccountUid(String str) {
        this.accountUid = str;
    }

    public void setAction(RuleAction ruleAction) {
        this.action = ruleAction;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setBehavior(RuleBehavior ruleBehavior) {
        this.behavior = ruleBehavior;
    }

    public void setCondition(RuleCondition ruleCondition) {
        this.condition = ruleCondition;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(String str) {
        this.f73549id = str;
    }

    public void setNotify(ChannelSettings channelSettings) {
        this.notify = channelSettings;
    }

    public void setSchedule(RuleSchedule ruleSchedule) {
        this.schedule = ruleSchedule;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
