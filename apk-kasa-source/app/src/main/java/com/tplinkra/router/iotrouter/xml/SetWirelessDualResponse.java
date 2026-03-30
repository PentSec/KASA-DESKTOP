package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_wireless_dualResponse")
public class SetWirelessDualResponse {

    @Element(name = "set_wireless_dualResult", required = false)
    private String setWirelessDualResult;

    public String getSetWirelessDualResult() {
        return this.setWirelessDualResult;
    }

    public void setSetWirelessDualResult(String str) {
        this.setWirelessDualResult = str;
    }
}
