package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "delete_iot_ruleResponse")
public class DeleteIotRuleResponse {

    @Element(name = "delete_iot_ruleResult", required = false)
    private String deleteIotRuleResult;

    public String getDeleteIotRuleResult() {
        return this.deleteIotRuleResult;
    }

    public void setDeleteIotRuleResult(String str) {
        this.deleteIotRuleResult = str;
    }
}
