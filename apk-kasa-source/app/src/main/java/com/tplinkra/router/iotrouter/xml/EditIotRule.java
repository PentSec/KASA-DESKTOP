package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "edit_iot_rule")
public class EditIotRule {

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    @Element(name = "Rule", required = true)
    private Rule rule;

    @Element(name = "rule_id", required = true)
    private Integer ruleId;

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public Rule getRule() {
        return this.rule;
    }

    public Integer getRuleId() {
        return this.ruleId;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }

    public void setRule(Rule rule) {
        this.rule = rule;
    }

    public void setRuleId(Integer num) {
        this.ruleId = num;
    }
}
